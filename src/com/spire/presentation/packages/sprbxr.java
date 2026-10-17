package com.spire.presentation.packages;

public final class sprbxr implements sprkq {
   private sprvrx<sprjds> spr_u2031_ ;

   public void spr_u2518__u2545_/* $VF was: spr┘╅ */(sprjds sprjds) throws Exception {
      if (null == sprjds) {
         throw new NullPointerException(sprvzs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c4\n\u0006\u001c:\u0018"));
      }

      int i = 32;
      if (this.spr_u2031_.size() == i) {
         throw new Exception(sprhsy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\rjBh\u0003k\u001b%\u0016d\u0000%\u0011q\ru\u0011"));
      }

      this.spr_u2031_.add(sprjds.spr_u233E__u2544_/* $VF was: spr⌾╄ */());
   }

   public sprjds[] spr_u2583__u2544_/* $VF was: spr▃╄ */() {
      int a;
      sprjds[] asprjds1 = new sprjds[a = this.spr_u2031_.toArray().length];
      boolean flag = true;
      sprjds[] asprjds = asprjds1;

      int ax;
      for (int k = ax = 0; k < a; k = ax) {
         Object[] aobject = this.spr_u2031_.toArray();
         int l = ax;
         sprjds sprjds = (sprjds)aobject[ax];
         ax++;
         asprjds[l] = sprjds;
      }

      return asprjds;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      try {
         return this.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   public com.spire.presentation.packages.sprbxr spr_u233E__u2544_() throws java.lang.Exception {
      com.spire.presentation.packages.sprbxr recoveredValue1 = new com.spire.presentation.packages.sprbxr((com.spire.presentation.packages.sprbxr)(this));
      return (com.spire.presentation.packages.sprbxr)(recoveredValue1);
   }


   private sprbxr(com.spire.presentation.packages.sprbxr arg0) throws java.lang.Exception {
      super();
      com.spire.presentation.packages.sprvrx recoveredValue1 = new com.spire.presentation.packages.sprvrx();
      this.spr_u2031_ = (com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprjds>)(recoveredValue1);
      com.spire.presentation.packages.sprvrx recoveredValue2 = ((com.spire.presentation.packages.sprbxr)(arg0)).spr_u2031_;
      java.util.Iterator recoveredValue3 = ((java.lang.Iterable)(recoveredValue2)).iterator();
      java.util.Iterator recoveredValue4 = recoveredValue3;
      java.util.Iterator recoveredValue5 = (java.util.Iterator)(recoveredValue3);
      looprecoveredValue6: while (true) {
         boolean recoveredValue7 = ((java.util.Iterator)(recoveredValue5)).hasNext();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue8 = ((java.util.Iterator)(recoveredValue4)).next();
            com.spire.presentation.packages.sprjds recoveredValue9 = (com.spire.presentation.packages.sprjds)((java.lang.Object)(recoveredValue8));
            com.spire.presentation.packages.sprjds recoveredValue10 = recoveredValue9;
            ((com.spire.presentation.packages.sprbxr)(this)).spr_u2518__u2545_((com.spire.presentation.packages.sprjds)(recoveredValue10));
            java.util.Iterator recoveredValue11 = (java.util.Iterator)(recoveredValue4);
            recoveredValue5 = recoveredValue11;
            continue looprecoveredValue6;
         }
      }
   }
}
