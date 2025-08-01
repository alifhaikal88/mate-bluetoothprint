/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.location.Location
 *  java.lang.Deprecated
 *  java.lang.Object
 *  java.lang.String
 */
package com.adcolony.sdk;

import android.location.Location;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.e1;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.z0;

@Deprecated
public class AdColonyUserMetadata {
    public static final String USER_EDUCATION_ASSOCIATES_DEGREE = "associates_degree";
    public static final String USER_EDUCATION_BACHELORS_DEGREE = "bachelors_degree";
    public static final String USER_EDUCATION_GRADE_SCHOOL = "grade_school";
    public static final String USER_EDUCATION_GRADUATE_DEGREE = "graduate_degree";
    public static final String USER_EDUCATION_HIGH_SCHOOL_DIPLOMA = "high_school_diploma";
    public static final String USER_EDUCATION_SOME_COLLEGE = "some_college";
    public static final String USER_EDUCATION_SOME_HIGH_SCHOOL = "some_high_school";
    public static final String USER_FEMALE = "female";
    public static final String USER_MALE = "male";
    public static final String USER_MARRIED = "married";
    public static final String USER_SINGLE = "single";
    e1 a = c0.a();
    f1 b = c0.b();
    Location c;

    public AdColonyUserMetadata addUserInterest(String string) {
        if (z0.e(string)) {
            c0.a(this.a, string);
            c0.a(this.b, "adc_interests", this.a);
        }
        return this;
    }

    public AdColonyUserMetadata clearUserInterests() {
        e1 e12;
        this.a = e12 = c0.a();
        c0.a(this.b, "adc_interests", e12);
        return this;
    }

    public Object getMetadata(String string) {
        return c0.g(this.b, string);
    }

    public int getUserAge() {
        return c0.d(this.b, "adc_age");
    }

    public int getUserAnnualHouseholdIncome() {
        return c0.d(this.b, "adc_household_income");
    }

    public String getUserEducation() {
        return c0.h(this.b, "adc_education");
    }

    public String getUserGender() {
        return c0.h(this.b, "adc_gender");
    }

    public String[] getUserInterests() {
        return this.a.d();
    }

    public Location getUserLocation() {
        return this.c;
    }

    public String getUserMaritalStatus() {
        return c0.h(this.b, "adc_marital_status");
    }

    public String getUserZipCode() {
        return c0.h(this.b, "adc_zip");
    }

    public AdColonyUserMetadata setMetadata(String string, double d2) {
        if (z0.e(string)) {
            c0.a(this.b, string, d2);
        }
        return this;
    }

    public AdColonyUserMetadata setMetadata(String string, String string2) {
        if (z0.e(string2) && z0.e(string)) {
            c0.a(this.b, string, string2);
        }
        return this;
    }

    public AdColonyUserMetadata setMetadata(String string, boolean bl) {
        if (z0.e(string)) {
            c0.b(this.b, string, bl);
        }
        return this;
    }

    public AdColonyUserMetadata setUserAge(int n2) {
        this.setMetadata("adc_age", n2);
        return this;
    }

    public AdColonyUserMetadata setUserAnnualHouseholdIncome(int n2) {
        this.setMetadata("adc_household_income", n2);
        return this;
    }

    public AdColonyUserMetadata setUserEducation(String string) {
        if (z0.e(string)) {
            this.setMetadata("adc_education", string);
        }
        return this;
    }

    public AdColonyUserMetadata setUserGender(String string) {
        if (z0.e(string)) {
            this.setMetadata("adc_gender", string);
        }
        return this;
    }

    public AdColonyUserMetadata setUserLocation(Location location) {
        this.c = location;
        this.setMetadata("adc_longitude", location.getLongitude());
        this.setMetadata("adc_latitude", location.getLatitude());
        this.setMetadata("adc_speed", location.getSpeed());
        this.setMetadata("adc_altitude", location.getAltitude());
        this.setMetadata("adc_time", location.getTime());
        this.setMetadata("adc_accuracy", location.getAccuracy());
        return this;
    }

    public AdColonyUserMetadata setUserMaritalStatus(String string) {
        if (z0.e(string)) {
            this.setMetadata("adc_marital_status", string);
        }
        return this;
    }

    public AdColonyUserMetadata setUserZipCode(String string) {
        if (z0.e(string)) {
            this.setMetadata("adc_zip", string);
        }
        return this;
    }
}

