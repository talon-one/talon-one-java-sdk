package one.talon.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import one.talon.JSON;
import org.junit.jupiter.api.Test;

/**
 * The fields shared by every effect must be readable on {@link Effect} itself, without checking
 * which effect type it is, while the effect-specific props stay typed.
 *
 * Maintained in talon-service, see sdks/generator/codegen/java.
 */
public class EffectSharedFieldsTest {

    private static final String STATE =
            "{\n" +
            "\"createdCoupons\": [],\n" +
            "\"createdReferrals\": [],\n" +
            "\"effects\": [\n" +
            "  {\n" +
            "    \"campaignId\": 244,\n" +
            "    \"rulesetId\": 73,\n" +
            "    \"ruleIndex\": 2,\n" +
            "    \"ruleName\": \"Give 20% discount\",\n" +
            "    \"conditionIndex\": 786,\n" +
            "    \"effectType\": \"setDiscount\",\n" +
            "    \"triggeredByCoupon\": 4928,\n" +
            "    \"props\": {\n" +
            "      \"name\": \"20% off\",\n" +
            "      \"value\": 12.5,\n" +
            "      \"scope\": \"cartItems\"\n" +
            "    }\n" +
            "  },\n" +
            "  {\n" +
            "    \"campaignId\": 245,\n" +
            "    \"rulesetId\": 74,\n" +
            "    \"ruleIndex\": 0,\n" +
            "    \"ruleName\": \"Reject expired coupons\",\n" +
            "    \"effectType\": \"rejectCoupon\",\n" +
            "    \"props\": {\n" +
            "      \"value\": \"SUMMER20\",\n" +
            "      \"rejectionReason\": \"CouponExpired\"\n" +
            "    }\n" +
            "  }\n" +
            "]\n" +
            "}\n";

    private static final String OTHER_TYPES = ("{'createdCoupons':[],'createdReferrals':[],'effects':[" +
            "{'campaignId':246,'rulesetId':75,'ruleIndex':1,'ruleName':'Custom effect','effectType':'customEffect'," +
            "'props':{'effectId':12,'name':'my_effect','payload':{'key':'value'}}}," +
            "{'campaignId':247,'rulesetId':76,'ruleIndex':3,'ruleName':'Roll back coupon','effectType':'rollbackCoupon'," +
            "'props':{'value':'SUMMER20'}}]}").replace('\'', '"');

    private static List<Effect> readSampleEffects() {
        List<Effect> all = new ArrayList<>(readEffects());
        all.addAll(JSON.getGson().fromJson(OTHER_TYPES, IntegrationStateV2.class).getEffects());
        return all;
    }

    private static List<Effect> readEffects() {
        // The same path as the response of updateCustomerSessionV2
        return JSON.getGson().fromJson(STATE, IntegrationStateV2.class).getEffects();
    }

    @Test
    public void sharedFieldsAreReadableWithoutKnowingTheEffectType() {
        List<Effect> effects = readEffects();
        assertEquals(2, effects.size());

        // Typed locals: the getters must return the declared types, not just equal values
        Effect discount = effects.get(0);
        Long campaignId = discount.getCampaignId();
        Long rulesetId = discount.getRulesetId();
        Long ruleIndex = discount.getRuleIndex();
        Long conditionIndex = discount.getConditionIndex();
        String ruleName = discount.getRuleName();
        String effectType = discount.getEffectType();
        Long triggeredByCoupon = discount.getTriggeredByCoupon();
        assertEquals(Long.valueOf(244), campaignId);
        assertEquals(Long.valueOf(73), rulesetId);
        assertEquals(Long.valueOf(2), ruleIndex);
        assertEquals(Long.valueOf(786), conditionIndex);
        assertEquals("Give 20% discount", ruleName);
        assertEquals("setDiscount", effectType);
        assertEquals(Long.valueOf(4928), triggeredByCoupon);

        Effect rejected = effects.get(1);
        Long rejectedCampaignId = rejected.getCampaignId();
        String rejectedEffectType = rejected.getEffectType();
        assertEquals(Long.valueOf(245), rejectedCampaignId);
        assertEquals(Long.valueOf(74), rejected.getRulesetId());
        assertEquals(Long.valueOf(0), rejected.getRuleIndex());
        assertEquals("Reject expired coupons", rejected.getRuleName());
        assertEquals("rejectCoupon", rejectedEffectType);
        assertNull(rejected.getConditionIndex());
        assertNull(rejected.getTriggeredByCoupon());
    }

    @Test
    public void effectSpecificPropsStayTyped() {
        List<Effect> effects = readEffects();

        SetDiscountEffectProps discount = effects.get(0).getEffectSetDiscount().getProps();
        assertEquals("20% off", discount.getName());
        assertEquals(12.5f, discount.getValue().floatValue(), 0.0001f);
        assertEquals("cartItems", discount.getScope());

        RejectCouponEffectProps rejected = effects.get(1).getEffectRejectCoupon().getProps();
        assertEquals("SUMMER20", rejected.getValue());
        assertEquals("CouponExpired", String.valueOf(rejected.getRejectionReason()));
    }

    @Test
    public void sharedFieldsAreReadableWhenTheEffectIsBuiltInCode() {
        EffectSetDiscount discount = readEffects().get(0).getEffectSetDiscount();

        Effect effect = new Effect(discount);

        assertEquals(Long.valueOf(244), effect.getCampaignId());
        assertEquals("Give 20% discount", effect.getRuleName());
        assertEquals("setDiscount", effect.getEffectType());
        assertEquals(Long.valueOf(786), effect.getConditionIndex());
    }

    @Test
    public void sharedFieldsFollowChangesMadeOnTheTypedEffect() {
        EffectSetDiscount discount = readEffects().get(0).getEffectSetDiscount();
        Effect effect = new Effect(discount);
        assertEquals(Long.valueOf(244), effect.getCampaignId());

        discount.setCampaignId(5L);
        discount.setRuleName("Renamed");

        assertEquals(Long.valueOf(5), effect.getCampaignId());
        assertEquals("Renamed", effect.getRuleName());
    }

    // ---- Regression guards: behaviour that must survive any refactor of the shared getters ----

    @Test
    public void getEffectEntityStillExposesTheSharedFields() {
        EffectEntity shared = readEffects().get(0).getEffectEntity();

        assertNotNull(shared);
        assertEquals(Long.valueOf(244), shared.getCampaignId());
        assertEquals("Give 20% discount", shared.getRuleName());
        assertEquals(Long.valueOf(786), shared.getConditionIndex());
    }

    @Test
    public void sharedFieldsAreReadableForEveryEffectTypeInTheSample() {
        List<Effect> effects = readSampleEffects();
        assertEquals(4, effects.size());

        long[] campaignIds = {244, 245, 246, 247};
        String[] effectTypes = {"setDiscount", "rejectCoupon", "customEffect", "rollbackCoupon"};
        String[] ruleNames = {"Give 20% discount", "Reject expired coupons", "Custom effect", "Roll back coupon"};
        for (int i = 0; i < effects.size(); i++) {
            Effect effect = effects.get(i);
            // effectType is an enum on every variant but a plain String on Effect
            String effectType = effect.getEffectType();
            assertEquals(Long.valueOf(campaignIds[i]), effect.getCampaignId(), effectTypes[i]);
            assertEquals(ruleNames[i], effect.getRuleName(), effectTypes[i]);
            assertEquals(effectTypes[i], effectType, effectTypes[i]);
        }
    }

    @Test
    public void anEffectWithoutAnActualInstanceReturnsNullInsteadOfThrowing() {
        Effect empty = new Effect();

        assertNull(empty.getEffectEntity());
        assertNull(empty.getCampaignId());
        assertNull(empty.getRuleName());
        assertNull(empty.getEffectType());
    }

    @Test
    public void sharedFieldsAreReadableFromAnIncompleteTypedEffect() {
        // Built in code, most required fields are still missing: reading must not throw
        EffectSetDiscount partial = new EffectSetDiscount();
        partial.setCampaignId(7L);
        partial.setRuleName("partial");

        Effect effect = new Effect(partial);

        assertEquals(Long.valueOf(7), effect.getCampaignId());
        assertEquals("partial", effect.getRuleName());
        assertNull(effect.getRulesetId());
        assertNull(effect.getEffectType());
    }

    @Test
    public void sharedFieldsFollowTheActualInstanceWhenItIsReplaced() {
        List<Effect> effects = readEffects();
        Effect effect = new Effect(effects.get(0).getEffectSetDiscount());
        assertEquals(Long.valueOf(244), effect.getCampaignId());

        effect.setActualInstance(effects.get(1).getEffectRejectCoupon());

        assertEquals(Long.valueOf(245), effect.getCampaignId());
        assertEquals("rejectCoupon", effect.getEffectType());
    }

    @Test
    public void theWrapperStillSerializesToTheWireFormat() {
        JsonObject state = JsonParser.parseString(STATE).getAsJsonObject();
        List<Effect> effects = readEffects();

        for (int i = 0; i < effects.size(); i++) {
            Effect effect = effects.get(i);
            effect.getCampaignId(); // reading the shared fields must not leak into the output
            JsonObject expected = state.getAsJsonArray("effects").get(i).getAsJsonObject();
            JsonObject actual = JSON.getGson().toJsonTree(effect).getAsJsonObject();

            assertEquals(expected.keySet(), actual.keySet());
            assertEquals(expected.get("campaignId"), actual.get("campaignId"));
        }
    }

    @Test
    public void readingTheSharedFieldsDoesNotChangeEqualsHashCodeOrToString() {
        Effect read = readEffects().get(0);
        Effect untouched = readEffects().get(0);

        read.getCampaignId();
        read.getEffectEntity();

        assertEquals(untouched, read);
        assertEquals(untouched.hashCode(), read.hashCode());
        assertEquals(untouched.toString(), read.toString());
    }

    @Test
    public void typedGetterOfAnotherEffectTypeStillThrowsClassCastException() {
        Effect discount = readEffects().get(0);

        assertThrows(ClassCastException.class, discount::getEffectRejectCoupon);
    }

    @Test
    public void anUnknownEffectTypeIsStillRejected() {
        String unknown = "{'campaignId':1,'rulesetId':2,'ruleIndex':0,'ruleName':'future'," +
                "'effectType':'doesNotExist','props':{}}".replace('\'', '"');

        assertThrows(JsonSyntaxException.class, () -> JSON.getGson().fromJson(unknown, Effect.class));
    }

    @Test
    public void everyEffectTypeExposesTheSharedFields() throws Exception {
        assertFalse(Effect.schemas.isEmpty());

        // One instance of every typed effect the wrapper can hold, found through the wrapper itself
        for (Map.Entry<String, Class<?>> entry : Effect.schemas.entrySet()) {
            Class<?> typedEffect = entry.getValue();
            Object variant = typedEffect.getDeclaredConstructor().newInstance();
            typedEffect.getMethod("setCampaignId", Long.class).invoke(variant, 31L);
            typedEffect.getMethod("setRuleName", String.class).invoke(variant, "rule of " + entry.getKey());

            Effect effect = new Effect(variant);

            assertEquals(Long.valueOf(31), effect.getCampaignId(), entry.getKey());
            assertEquals("rule of " + entry.getKey(), effect.getRuleName(), entry.getKey());
        }
    }

    @Test
    public void getEffectEntityIsASnapshotOfTheTypedEffect() {
        EffectSetDiscount discount = readEffects().get(0).getEffectSetDiscount();
        Effect effect = new Effect(discount);
        EffectEntity snapshot = effect.getEffectEntity();

        // changing the snapshot does not change the typed effect
        snapshot.setCampaignId(9L);
        assertEquals(Long.valueOf(244), discount.getCampaignId());
        assertEquals(Long.valueOf(244), effect.getCampaignId());

        // the snapshot is not live, a new call is
        discount.setCampaignId(5L);
        assertEquals(Long.valueOf(9), snapshot.getCampaignId());
        assertEquals(Long.valueOf(5), effect.getEffectEntity().getCampaignId());
    }
}
