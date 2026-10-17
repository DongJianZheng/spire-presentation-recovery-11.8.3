package com.spire.presentation.packages;

public final class sprioia {
   private String spr_u201C_;
   private sprdyia[] spr_u2018_;
   private int spr_u2020_;
   private String spr_u2026_;
   private boolean spr_u203C_;
   private String spr_u201D_;
   public sprdvia spr_u2031_;

   @Override
   public int hashCode() {
      return this.spr_u201C_.hashCode();
   }

   @Override
   public String toString() {
      return this.spr_u201C_;
   }

   public String spr_u250E__u215D_/* $VF was: spr┎⅝ */() {
      return this.spr_u2026_;
   }

   public sprioia(String s) {
      this.spr_u201C_ = s;
      this.spr_u251E__u2512_/* $VF was: spr┞┒ */(s);
   }

   @Override
   public boolean equals(Object object) {
      sprioia sprioia;
      return (sprioia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprioia.class)) == null
         ? false
         : sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u201C_, sprioia.spr_u201C_);
   }

   public boolean spr_u252A__u2247__uFEFF__u2014_/* $VF was: spr┪≇﻿— */() {
      return this.spr_u203C_;
   }

   public void spr_u232D__u2247__uFEFF__u2014_/* $VF was: spr⌭≇﻿— */(sprdyia[] asprdyia) {
      this.spr_u2018_ = asprdyia;
   }

   public String spr_u233C__u224B_/* $VF was: spr⌼≋ */() {
      return this.spr_u201D_;
   }

   public sprdyia[] spr_u21C6__u2328__uFEFF__u2014_/* $VF was: spr⇆⌨﻿— */() {
      return this.spr_u2018_;
   }

   public int spr_u253E__u2023__uFEFF__u2014_/* $VF was: spr┾‣﻿— */() {
      return spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2020_, 8);
   }

   public static void spr_u2447__u2247__uFEFF__u2014_/* $VF was: spr⑇≇﻿— */(String s) {
      if (s == null) {
         throw new sprkyja(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("y5e\u0017~\"j.t"));
      }

      if (!sprraia.spr_u2521__u21C6__uFEFF__u2014_/* $VF was: spr┡⇆﻿— */(s, sprgzda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0015\u0017\u0011YNL"))
         && !sprraia.spr_u2521__u21C6__uFEFF__u2014_/* $VF was: spr┡⇆﻿— */(s, sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("/x3|46h#"))) {
         throw new sprquha(
            sprgzda.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ".\r\r\u001aAD\t\u0017\u0015\u0013FC\u0000\r\u0005CF\u000b\u0015\u0017\u0011\u0010FC\u0012\u0000\t\u0006\f\u0006\u0012C\u0000\u0011\u0004C\u0012\u0016\u0011\u0013\u000e\u0011\u0015\u0006\u0005M"
            )
         );
      }

      int i = s.length();
      int j;
      if ((j = sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s, ':') + 3) >= i) {
         throw new sprquha(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tcgd(\u007f3,4|\"o.j.i#\""));
      }

      int k = sprraia.spr_u252B__u21C6__uFEFF__u2014_/* $VF was: spr┫⇆﻿— */(s, ':', j, i - j);
      if (j == k) {
         throw new sprquha(sprgzda.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\fA\u000b\u000e\u0010\u0015C\u0012\u0013\u0004\u0000\b\u0005\b\u0006\u0005M"));
      }

      if (k > 0) {
         int l;
         if ((l = sprraia.spr_u252B__u21C6__uFEFF__u2014_/* $VF was: spr┫⇆﻿— */(s, '/', k, i - k)) == -1) {
            throw new sprquha(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tcg|&x/,4|\"o.j.i#\""));
         }

         try {
            int i1;
            if ((i1 = sprmija.spr_u251E__u2512_/* $VF was: spr┞┒ */(sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, k + 1, l - k - 1))) <= 0 || i1 >= 65536) {
               throw new sprcqq();
            }
         } catch (RuntimeException runtimeexception) {
            throw new sprquha(sprgzda.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\u000f\u0015\u0000\u000f\b\u0007A\u0013\u000e\u0011\u0015M"));
         }
      } else if (sprraia.spr_u252B__u21C6__uFEFF__u2014_/* $VF was: spr┫⇆﻿— */(s, '/', j, i - j) == -1) {
         throw new sprquha(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tcg|&x/,4|\"o.j.i#\""));
      }

      if (s.charAt(s.length() - 1) != '/') {
         throw new sprquha(
            sprgzda.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u000b\u0004C\u0011\u0011\u0004\u0005\b\u001bA\u000e\u0014\u0010\u0015C\u0004\r\u0005C\u0016\n\u0015\u000bADND")
         );
      }
   }

   private void spr_u251E__u2512_(java.lang.String arg0) {
      int recoveredValue0 = 80;
      java.lang.String recoveredValue1 = "/x3|46h#";
      java.lang.String recoveredValue2 = com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)(recoveredValue1));
      boolean recoveredValue3 = com.spire.presentation.packages.sprraia.spr_u2521__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (java.lang.String)(recoveredValue2));
      if ((recoveredValue3 ? 1 : 0) == 0) {
         int recoveredValue4 = ((java.lang.String)(arg0)).length();
         int recoveredValue5 = recoveredValue4;
         int recoveredValue6 = com.spire.presentation.packages.sprraia.spr_u2522__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (char)((char)(58)));
         int recoveredValue7 = (recoveredValue6 + 3);
         int recoveredValue8 = recoveredValue7;
         if (!(recoveredValue7 < recoveredValue5)) {
            com.spire.presentation.packages.sprquha recoveredValue12 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprgzda.spr_u2156__u201C_((java.lang.String)(("/\fA\u000b\u000e\u0010\u0015C\u0012\u0013\u0004\u0000\b\u0005\b\u0006\u0005M"))))));
            throw recoveredValue12;
         }
         int recoveredValue13 = (recoveredValue5 - recoveredValue8);
         int recoveredValue14 = com.spire.presentation.packages.sprraia.spr_u252B__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (char)((char)(58)), (int)(recoveredValue8), (int)(recoveredValue13));
         int recoveredValue15 = recoveredValue14;
         if (recoveredValue14 <= 0) {
            int recoveredValue16 = (recoveredValue5 - recoveredValue8);
            int recoveredValue17 = com.spire.presentation.packages.sprraia.spr_u252B__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (char)((char)(47)), (int)(recoveredValue8), (int)(recoveredValue16));
            int recoveredValue18 = recoveredValue17;
            int recoveredValue19 = (recoveredValue18 - recoveredValue8);
            java.lang.String recoveredValue20 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue8), (int)(recoveredValue19));
            ((com.spire.presentation.packages.sprioia)(this)).spr_u2026_ = recoveredValue20;
            ((com.spire.presentation.packages.sprioia)(this)).spr_u2020_ = recoveredValue0;
            java.lang.String recoveredValue21 = com.spire.presentation.packages.sprraia.spr_u2545__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue18));
            ((com.spire.presentation.packages.sprioia)(this)).spr_u201D_ = recoveredValue21;
            java.lang.String recoveredValue22 = ((com.spire.presentation.packages.sprioia)(this)).spr_u201D_;
            int recoveredValue23 = ((java.lang.String)(recoveredValue22)).length();
            if (recoveredValue23 == 1) {
               return;
            } else {
               java.lang.String recoveredValue24 = ((com.spire.presentation.packages.sprioia)(this)).spr_u201D_;
               java.lang.String recoveredValue25 = ((com.spire.presentation.packages.sprioia)(this)).spr_u201D_;
               int recoveredValue26 = ((java.lang.String)(recoveredValue25)).length();
               int recoveredValue27 = (recoveredValue26 - 1);
               java.lang.String recoveredValue28 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue24), (int)(0), (int)(recoveredValue27));
               ((com.spire.presentation.packages.sprioia)(this)).spr_u201D_ = recoveredValue28;
               return;
            }
         } else {
            int recoveredValue29 = (recoveredValue15 - recoveredValue8);
            java.lang.String recoveredValue30 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue8), (int)(recoveredValue29));
            ((com.spire.presentation.packages.sprioia)(this)).spr_u2026_ = recoveredValue30;
            int recoveredValue31 = (recoveredValue5 - recoveredValue15);
            int recoveredValue32 = com.spire.presentation.packages.sprraia.spr_u252B__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (char)((char)(47)), (int)(recoveredValue15), (int)(recoveredValue31));
            int recoveredValue33 = recoveredValue32;
            int recoveredValue34 = (recoveredValue15 + 1);
            int recoveredValue35 = (recoveredValue33 - recoveredValue15);
            int recoveredValue36 = (recoveredValue35 - 1);
            java.lang.String recoveredValue37 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue34), (int)(recoveredValue36));
            int recoveredValue38 = com.spire.presentation.packages.sprmija.spr_u251E__u2512_((java.lang.String)(recoveredValue37));
            java.lang.Integer recoveredValue39 = java.lang.Integer.valueOf((int)(recoveredValue38));
            int recoveredValue40 = com.spire.presentation.packages.spresca.spr_u3181__u2157_((java.lang.Object)(recoveredValue39), (int)(9));
            ((com.spire.presentation.packages.sprioia)(this)).spr_u2020_ = recoveredValue40;
            java.lang.String recoveredValue41 = com.spire.presentation.packages.sprraia.spr_u2545__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue33));
            ((com.spire.presentation.packages.sprioia)(this)).spr_u201D_ = recoveredValue41;
            java.lang.String recoveredValue42 = ((com.spire.presentation.packages.sprioia)(this)).spr_u201D_;
            int recoveredValue43 = ((java.lang.String)(recoveredValue42)).length();
            if (recoveredValue43 == 1) {
               return;
            } else {
               java.lang.String recoveredValue44 = ((com.spire.presentation.packages.sprioia)(this)).spr_u201D_;
               java.lang.String recoveredValue45 = ((com.spire.presentation.packages.sprioia)(this)).spr_u201D_;
               int recoveredValue46 = ((java.lang.String)(recoveredValue45)).length();
               int recoveredValue47 = (recoveredValue46 - 1);
               java.lang.String recoveredValue48 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue44), (int)(0), (int)(recoveredValue47));
               ((com.spire.presentation.packages.sprioia)(this)).spr_u201D_ = recoveredValue48;
               return;
            }
         }
      } else {
         int recoveredValue49 = 443;
         ((com.spire.presentation.packages.sprioia)(this)).spr_u203C_ = ((1 & 1) != 0);
         int recoveredValue50 = ((java.lang.String)(arg0)).length();
         int recoveredValue51 = recoveredValue50;
         int recoveredValue52 = com.spire.presentation.packages.sprraia.spr_u2522__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (char)((char)(58)));
         int recoveredValue53 = (recoveredValue52 + 3);
         int recoveredValue54 = recoveredValue53;
         if (!(recoveredValue53 < recoveredValue51)) {
            com.spire.presentation.packages.sprquha recoveredValue58 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprgzda.spr_u2156__u201C_((java.lang.String)(("/\fA\u000b\u000e\u0010\u0015C\u0012\u0013\u0004\u0000\b\u0005\b\u0006\u0005M"))))));
            throw recoveredValue58;
         }
         int recoveredValue59 = (recoveredValue51 - recoveredValue54);
         int recoveredValue60 = com.spire.presentation.packages.sprraia.spr_u252B__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (char)((char)(58)), (int)(recoveredValue54), (int)(recoveredValue59));
         int recoveredValue61 = recoveredValue60;
         if (recoveredValue60 <= 0) {
            int recoveredValue62 = (recoveredValue51 - recoveredValue54);
            int recoveredValue63 = com.spire.presentation.packages.sprraia.spr_u252B__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (char)((char)(47)), (int)(recoveredValue54), (int)(recoveredValue62));
            int recoveredValue64 = recoveredValue63;
            int recoveredValue65 = (recoveredValue64 - recoveredValue54);
            java.lang.String recoveredValue66 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue54), (int)(recoveredValue65));
            ((com.spire.presentation.packages.sprioia)(this)).spr_u2026_ = recoveredValue66;
            ((com.spire.presentation.packages.sprioia)(this)).spr_u2020_ = recoveredValue49;
            java.lang.String recoveredValue67 = com.spire.presentation.packages.sprraia.spr_u2545__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue64));
            ((com.spire.presentation.packages.sprioia)(this)).spr_u201D_ = recoveredValue67;
            java.lang.String recoveredValue68 = ((com.spire.presentation.packages.sprioia)(this)).spr_u201D_;
            int recoveredValue69 = ((java.lang.String)(recoveredValue68)).length();
            if (recoveredValue69 == 1) {
               return;
            } else {
               java.lang.String recoveredValue70 = ((com.spire.presentation.packages.sprioia)(this)).spr_u201D_;
               java.lang.String recoveredValue71 = ((com.spire.presentation.packages.sprioia)(this)).spr_u201D_;
               int recoveredValue72 = ((java.lang.String)(recoveredValue71)).length();
               int recoveredValue73 = (recoveredValue72 - 1);
               java.lang.String recoveredValue74 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue70), (int)(0), (int)(recoveredValue73));
               ((com.spire.presentation.packages.sprioia)(this)).spr_u201D_ = recoveredValue74;
               return;
            }
         } else {
            int recoveredValue75 = (recoveredValue61 - recoveredValue54);
            java.lang.String recoveredValue76 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue54), (int)(recoveredValue75));
            ((com.spire.presentation.packages.sprioia)(this)).spr_u2026_ = recoveredValue76;
            int recoveredValue77 = (recoveredValue51 - recoveredValue61);
            int recoveredValue78 = com.spire.presentation.packages.sprraia.spr_u252B__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (char)((char)(47)), (int)(recoveredValue61), (int)(recoveredValue77));
            int recoveredValue79 = recoveredValue78;
            int recoveredValue80 = (recoveredValue61 + 1);
            int recoveredValue81 = (recoveredValue79 - recoveredValue61);
            int recoveredValue82 = (recoveredValue81 - 1);
            java.lang.String recoveredValue83 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue80), (int)(recoveredValue82));
            int recoveredValue84 = com.spire.presentation.packages.sprmija.spr_u251E__u2512_((java.lang.String)(recoveredValue83));
            java.lang.Integer recoveredValue85 = java.lang.Integer.valueOf((int)(recoveredValue84));
            int recoveredValue86 = com.spire.presentation.packages.spresca.spr_u3181__u2157_((java.lang.Object)(recoveredValue85), (int)(9));
            ((com.spire.presentation.packages.sprioia)(this)).spr_u2020_ = recoveredValue86;
            java.lang.String recoveredValue87 = com.spire.presentation.packages.sprraia.spr_u2545__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue79));
            ((com.spire.presentation.packages.sprioia)(this)).spr_u201D_ = recoveredValue87;
            java.lang.String recoveredValue88 = ((com.spire.presentation.packages.sprioia)(this)).spr_u201D_;
            int recoveredValue89 = ((java.lang.String)(recoveredValue88)).length();
            if (recoveredValue89 == 1) {
               return;
            } else {
               java.lang.String recoveredValue90 = ((com.spire.presentation.packages.sprioia)(this)).spr_u201D_;
               java.lang.String recoveredValue91 = ((com.spire.presentation.packages.sprioia)(this)).spr_u201D_;
               int recoveredValue92 = ((java.lang.String)(recoveredValue91)).length();
               int recoveredValue93 = (recoveredValue92 - 1);
               java.lang.String recoveredValue94 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue90), (int)(0), (int)(recoveredValue93));
               ((com.spire.presentation.packages.sprioia)(this)).spr_u201D_ = recoveredValue94;
               return;
            }
         }
      }
   }
}
