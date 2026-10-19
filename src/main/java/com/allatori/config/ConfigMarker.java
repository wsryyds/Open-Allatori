package com.allatori.config;


import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.analysis.verifier.VerificationMarkerBase;

public class ConfigMarker extends VerificationMarkerBase {
    public ConfigMarker() {
    }

    public ConfigMarker(String text) {
        super(text);
    }
}
