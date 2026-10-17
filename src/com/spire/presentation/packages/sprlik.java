package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class sprlik {
   private final sprbhk spr_u201D_;
   private final List<sprlmk> spr_u2031_;

   public List<sprlmk> spr_u2327__u2440_/* $VF was: spr⌧⑀ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 5 << 1;
      int l1 = (3 ^ 5) << 4 ^ 1;
      int i2 = 5 << 4 ^ 2 << 2 ^ 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   

   public sprbhk spr_u2500__u2444_/* $VF was: spr─⑄ */() {
      return this.spr_u201D_;
   }

   


   public sprlik(java.io.InputStream arg0, com.spire.presentation.packages.sprrk arg1, com.spire.presentation.packages.sprux arg2) throws java.io.IOException {
      com.spire.presentation.packages.sprqik recoveredValue0 = com.spire.presentation.packages.sprqik.spr_u2339__u2444_((java.lang.Object)(arg0));
      this((com.spire.presentation.packages.sprqik)(recoveredValue0), (com.spire.presentation.packages.sprrk)(arg1), (com.spire.presentation.packages.sprux)(arg2));
      return;
   }

   private sprlik(com.spire.presentation.packages.sprqik arg0, com.spire.presentation.packages.sprrk arg1, com.spire.presentation.packages.sprux arg2) throws java.io.IOException {
      super();
      com.spire.presentation.packages.sprenk recoveredValue0 = com.spire.presentation.packages.sprenk.spr_u2109__u2440_((java.lang.Object)(arg0), (com.spire.presentation.packages.sprrk)(arg1), (com.spire.presentation.packages.sprux)(arg2));
      com.spire.presentation.packages.sprenk recoveredValue1 = recoveredValue0;
      if (!(recoveredValue0 != null)) {
         java.io.IOException recoveredValue5 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprcoa.spr_u2156__u201C_((java.lang.String)(("2\u0012\\\u001b\u0015\u000f\u000f\t\\\u001f\u0010\u0012\u001eQ\\\u0014\u000f]\b\u0015\u0019]\u000f\u0012\t\u000f\u001f\u0018\\\u0007\u0019\u000f\u0013]\u0010\u0018\u0012\u001a\b\u0015C"))))));
         throw recoveredValue5;
      }
      boolean recoveredValue6 = ((java.lang.Object)(recoveredValue1) instanceof com.spire.presentation.packages.sprbhk);
      if (!((recoveredValue6 ? 1 : 0) != 0)) {
         java.io.IOException recoveredValue10 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprxbc.spr_u2156__u201C_((java.lang.String)(("+'\u001f=\u0019n\u000f\"\u0002,M'\u001en\u0003!\u0019n&+\u0014\f\u00026Mi+'\u001f=\u0019n/\"\u0002,J`"))))));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.sprbhk recoveredValue11 = (com.spire.presentation.packages.sprbhk)((java.lang.Object)(recoveredValue1));
      com.spire.presentation.packages.sprbhk recoveredValue12 = recoveredValue11;
      java.util.ArrayList recoveredValue14 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue15 = recoveredValue14;
      com.spire.presentation.packages.sprenk recoveredValue16 = com.spire.presentation.packages.sprenk.spr_u2109__u2440_((java.lang.Object)(arg0), (com.spire.presentation.packages.sprrk)(arg1), (com.spire.presentation.packages.sprux)(arg2));
      com.spire.presentation.packages.sprenk recoveredValue17 = recoveredValue16;
      com.spire.presentation.packages.sprenk recoveredValue18 = (com.spire.presentation.packages.sprenk)(recoveredValue17);
      com.spire.presentation.packages.sprenk recoveredValue19 = (com.spire.presentation.packages.sprenk)(recoveredValue16);
      looprecoveredValue20: while (true) {
         if (recoveredValue19 == null) {
            this.spr_u201D_ = recoveredValue12;
            java.util.List recoveredValue21 = java.util.Collections.unmodifiableList((java.util.List)(recoveredValue15));
            this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.sprlmk>)(recoveredValue21);
            return;
         } else {
            com.spire.presentation.packages.sprvok recoveredValue22 = ((com.spire.presentation.packages.sprenk)(recoveredValue18)).spr_u2583_();
            com.spire.presentation.packages.sprvok recoveredValue23 = com.spire.presentation.packages.sprvok.spr_u2020_;
            if (!(((java.lang.Object)(recoveredValue22)) != ((java.lang.Object)(recoveredValue23)))) {
               java.io.IOException recoveredValue27 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprcoa.spr_u2156__u201C_((java.lang.String)((")\u0013\u0019\u0005\f\u0018\u001f\t\u0019\u0019\\\u000e\u0019\u001e\u0013\u0013\u0018][;\u0015\u000f\u000f\t>\u0011\u0013\u001f[Q\\\t\u0014\u0018\u000e\u0018\\\u000e\u0014\u0012\t\u0011\u0018]\u0013\u0013\u0010\u0004\\\u001f\u0019]\u0013\u0013\u0019]:\u0014\u000e\u000e\b?\u0010\u0012\u001e]\u001d\t\\\t\u0014\u0018\\\u000e\b\u001c\u000e\t\\\u0012\u001a]\b\u0015\u0019]\u001a\u0014\u0010\u0018R"))))));
               throw recoveredValue27;
            }
            com.spire.presentation.packages.sprlmk recoveredValue28 = (com.spire.presentation.packages.sprlmk)((java.lang.Object)(recoveredValue18));
            boolean recoveredValue29 = ((java.util.ArrayList)(recoveredValue15)).add((java.lang.Object)(recoveredValue28));
            com.spire.presentation.packages.sprenk recoveredValue30 = com.spire.presentation.packages.sprenk.spr_u2109__u2440_((java.lang.Object)(arg0), (com.spire.presentation.packages.sprrk)(arg1), (com.spire.presentation.packages.sprux)(arg2));
            com.spire.presentation.packages.sprenk recoveredValue31 = recoveredValue30;
            com.spire.presentation.packages.sprenk recoveredValue32 = (com.spire.presentation.packages.sprenk)(recoveredValue31);
            com.spire.presentation.packages.sprenk recoveredValue33 = (com.spire.presentation.packages.sprenk)(recoveredValue31);
            recoveredValue18 = recoveredValue32;
            recoveredValue19 = recoveredValue33;
            continue looprecoveredValue20;
         }
      }
   }

   public sprlik(byte[] arg0, com.spire.presentation.packages.sprrk arg1, com.spire.presentation.packages.sprux arg2) throws java.io.IOException {
      com.spire.presentation.packages.sprqik recoveredValue0 = com.spire.presentation.packages.sprqik.spr_u2339__u2444_((java.lang.Object)(arg0));
      this((com.spire.presentation.packages.sprqik)(recoveredValue0), (com.spire.presentation.packages.sprrk)(arg1), (com.spire.presentation.packages.sprux)(arg2));
      return;
   }
}
