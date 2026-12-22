package y3;

import androidx.compose.ui.autofill.AutofillType;
import java.util.HashMap;
import kotlin.collections.c1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f47834a = c1.hashMapOf(kotlin.m.to(AutofillType.EmailAddress, "emailAddress"), kotlin.m.to(AutofillType.Username, "username"), kotlin.m.to(AutofillType.Password, "password"), kotlin.m.to(AutofillType.NewUsername, "newUsername"), kotlin.m.to(AutofillType.NewPassword, "newPassword"), kotlin.m.to(AutofillType.PostalAddress, "postalAddress"), kotlin.m.to(AutofillType.PostalCode, "postalCode"), kotlin.m.to(AutofillType.CreditCardNumber, "creditCardNumber"), kotlin.m.to(AutofillType.CreditCardSecurityCode, "creditCardSecurityCode"), kotlin.m.to(AutofillType.CreditCardExpirationDate, "creditCardExpirationDate"), kotlin.m.to(AutofillType.CreditCardExpirationMonth, "creditCardExpirationMonth"), kotlin.m.to(AutofillType.CreditCardExpirationYear, "creditCardExpirationYear"), kotlin.m.to(AutofillType.CreditCardExpirationDay, "creditCardExpirationDay"), kotlin.m.to(AutofillType.AddressCountry, "addressCountry"), kotlin.m.to(AutofillType.AddressRegion, "addressRegion"), kotlin.m.to(AutofillType.AddressLocality, "addressLocality"), kotlin.m.to(AutofillType.AddressStreet, "streetAddress"), kotlin.m.to(AutofillType.AddressAuxiliaryDetails, "extendedAddress"), kotlin.m.to(AutofillType.PostalCodeExtended, "extendedPostalCode"), kotlin.m.to(AutofillType.PersonFullName, "personName"), kotlin.m.to(AutofillType.PersonFirstName, "personGivenName"), kotlin.m.to(AutofillType.PersonLastName, "personFamilyName"), kotlin.m.to(AutofillType.PersonMiddleName, "personMiddleName"), kotlin.m.to(AutofillType.PersonMiddleInitial, "personMiddleInitial"), kotlin.m.to(AutofillType.PersonNamePrefix, "personNamePrefix"), kotlin.m.to(AutofillType.PersonNameSuffix, "personNameSuffix"), kotlin.m.to(AutofillType.PhoneNumber, "phoneNumber"), kotlin.m.to(AutofillType.PhoneNumberDevice, "phoneNumberDevice"), kotlin.m.to(AutofillType.PhoneCountryCode, "phoneCountryCode"), kotlin.m.to(AutofillType.PhoneNumberNational, "phoneNational"), kotlin.m.to(AutofillType.Gender, "gender"), kotlin.m.to(AutofillType.BirthDateFull, "birthDateFull"), kotlin.m.to(AutofillType.BirthDateDay, "birthDateDay"), kotlin.m.to(AutofillType.BirthDateMonth, "birthDateMonth"), kotlin.m.to(AutofillType.BirthDateYear, "birthDateYear"), kotlin.m.to(AutofillType.SmsOtpCode, "smsOTPCode"));

    @NotNull
    public static final String getAndroidType(@NotNull AutofillType autofillType) {
        String str = (String) f47834a.get(autofillType);
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("Unsupported autofill type");
    }

    public static /* synthetic */ void getAndroidType$annotations(AutofillType autofillType) {
    }
}
