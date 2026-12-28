/**
 * Copyright since 2026 Mifos Initiative
 *
 * <p>This Source Code Form is subject to the terms of the Mozilla Public License, v. 2.0. If a copy
 * of the MPL was not distributed with this file, You can obtain one at http://mozilla.org/MPL/2.0/.
 */
package org.apache.fineract.infrastructure.report;

/**
 * A client name in each language of web-app that needs more than basic Latin letters, for the tests
 * that read names back out of a PDF. English and Swahili are left out because they do not. The
 * names are Unicode escapes so the source stays ASCII.
 */
public enum ClientNameSample {
    SPANISH("\u00cd\u00f1igo", "Mu\u00f1oz"),
    FRENCH("Zo\u00eb", "Lef\u00e8vre"),
    GERMAN("J\u00f6rg", "Wei\u00df"),
    ITALIAN("Niccol\u00f2", "Cant\u00f9"),
    PORTUGUESE("Jo\u00e3o", "Falc\u00e3o"),
    CZECH("Ji\u0159\u00ed", "Dvo\u0159\u00e1k"),
    LITHUANIAN("R\u016bta", "\u017dukait\u0117"),
    LATVIAN("J\u0101nis", "B\u0113rzi\u0146\u0161"),
    AZERBAIJANI("\u018fli", "\u015e\u0131xl\u0131"),
    KOREAN("\ubbfc\uc900", "\uae40"),
    NEPALI("\u0938\u0940\u0924\u093e", "\u0925\u093e\u092a\u093e");

    private final String firstName;
    private final String lastName;

    ClientNameSample(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String firstName() {
        return firstName;
    }

    public String lastName() {
        return lastName;
    }

    public String fullName() {
        return firstName + " " + lastName;
    }
}
