package com.spire.presentation.packages;

import java.math.BigInteger;
import javax.crypto.interfaces.DHPrivateKey;

public interface sprbo extends sprhh, DHPrivateKey {
   @Override
   BigInteger getX();
}
