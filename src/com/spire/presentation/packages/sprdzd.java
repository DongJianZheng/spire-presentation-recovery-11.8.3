package com.spire.presentation.packages;

public class sprdzd extends sprwsd {
   public sprdzd(sprkne sprkne, spraeb spraeb) {
      super(sprkne, spraeb);
   }

   public sprdzd(byte[] abyte, spraeb spraeb) {
      this(new sprkne(abyte, null, null), spraeb);
   }
}
