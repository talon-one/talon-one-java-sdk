package one.talon.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.List;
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
}
