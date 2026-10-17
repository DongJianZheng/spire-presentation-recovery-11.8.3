package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.PublicKey;

public interface sprsb extends spryb, PublicKey {
   BigInteger getY();
}
