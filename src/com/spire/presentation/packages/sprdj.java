package com.spire.presentation.packages;

import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;

public interface sprdj extends sprhh, DHPublicKey {
   @Override
   BigInteger getY();
}
