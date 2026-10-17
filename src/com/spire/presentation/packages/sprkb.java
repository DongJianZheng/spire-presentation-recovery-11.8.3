package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.PrivateKey;

public interface sprkb extends spryb, PrivateKey {
   BigInteger getX();
}
