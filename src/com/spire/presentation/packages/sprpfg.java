package com.spire.presentation.packages;

public class sprpfg {
   private final int spr_u203C_;
   private final int spr_u201D_;
   private final sprfpg[] spr_u2031_;

   public sprpfg(sprvpg sprvpg) {
      this.spr_u201D_ = sprvpg.spr_u2593__u2247_/* $VF was: spr▓≇ */();
      this.spr_u203C_ = sprvpg.spr_u253A__u2247_/* $VF was: spr┺≇ */();
      sprfpg[] asprfpg1 = new sprfpg[this.spr_u201D_];
      boolean flag = true;
      this.spr_u2031_ = asprfpg1;

      int i;
      for (int k = i = 0; k < this.spr_u201D_; k = i) {
         sprfpg[] asprfpg = this.spr_u2031_;
         int j = i;
         sprfpg sprfpg = new sprfpg(sprvpg);
         i++;
         asprfpg[j] = sprfpg;
      }
   }

   public void spr_u2553__u2328_/* $VF was: spr╓⌨ */(spraog spraog, sprfpg sprfpg) {
      int i;
      for (int j = i = 0; j < this.spr_u201D_; j = i) {
         spraog.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i).spr_u2541__u2247_/* $VF was: spr╁≇ */(this.spr_u2031_[i++], sprfpg);
      }
   }

   public void spr_u251D__u2328_/* $VF was: spr┝⌨ */(byte[] abyte) {
      int i;
      int j;
      for (int l = i = 0; l < this.spr_u201D_; l = ++i) {
         for (int k = j = 0; k < this.spr_u203C_; k = j) {
            this.spr_u2031_[i].spr_u215A__u2247_/* $VF was: spr⅚≇ */(j).spr_u2521__u2328_/* $VF was: spr┡⌨ */(abyte, (short)((i << 8) + j++));
         }
      }
   }

   public java.lang.String spr_u21C6__u2030_(java.lang.String arg0) {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
      java.lang.String recoveredValue2 = "<\u0014\f";
      java.lang.String recoveredValue3 = com.spire.presentation.packages.sprtiha.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
      java.lang.StringBuilder recoveredValue4 = ((java.lang.StringBuilder)(recoveredValue1)).append((java.lang.String)(recoveredValue3));
      java.lang.String recoveredValue5 = this.spr_u2543__u2247_();
      java.lang.StringBuilder recoveredValue6 = ((java.lang.StringBuilder)(recoveredValue4)).append((java.lang.String)(recoveredValue5));
      java.lang.String recoveredValue7 = ((java.lang.StringBuilder)(recoveredValue6)).toString();
      java.lang.String recoveredValue8 = ((java.lang.String)(arg0)).concat((java.lang.String)(recoveredValue7));
      return (java.lang.String)(recoveredValue8);
   }

   private java.lang.String spr_u2543__u2247_() {
      java.lang.String recoveredValue0 = "[";
      java.lang.String recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      java.lang.String recoveredValue3 = (java.lang.String)(recoveredValue1);
      int recoveredValue4 = (int)(recoveredValue2);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = ((com.spire.presentation.packages.sprpfg)(this)).spr_u201D_;
         if (recoveredValue5 >= recoveredValue7) {
            java.lang.StringBuilder recoveredValue9 = new java.lang.StringBuilder();
            java.lang.StringBuilder recoveredValue10 = ((java.lang.StringBuilder)(recoveredValue9)).insert((int)(0), (java.lang.String)(recoveredValue3));
            java.lang.String recoveredValue11 = "\to";
            java.lang.String recoveredValue12 = com.spire.presentation.packages.sprbtm.spr_u2156__u201C_((java.lang.String)(recoveredValue11));
            java.lang.StringBuilder recoveredValue13 = ((java.lang.StringBuilder)(recoveredValue10)).append((java.lang.String)(recoveredValue12));
            java.lang.String recoveredValue14 = ((java.lang.StringBuilder)(recoveredValue13)).toString();
            java.lang.String recoveredValue15 = recoveredValue14;
            return (java.lang.String)(recoveredValue14);
         } else {
            java.lang.StringBuilder recoveredValue17 = new java.lang.StringBuilder();
            java.lang.StringBuilder recoveredValue18 = ((java.lang.StringBuilder)(recoveredValue17)).insert((int)(0), (java.lang.String)(recoveredValue3));
            java.lang.String recoveredValue19 = "*!\u00111\u0017t(5\u0011&\f,E";
            java.lang.String recoveredValue20 = com.spire.presentation.packages.sprbtm.spr_u2156__u201C_((java.lang.String)(recoveredValue19));
            java.lang.StringBuilder recoveredValue21 = ((java.lang.StringBuilder)(recoveredValue18)).append((java.lang.String)(recoveredValue20));
            java.lang.StringBuilder recoveredValue22 = ((java.lang.StringBuilder)(recoveredValue21)).append((int)(recoveredValue4));
            java.lang.String recoveredValue23 = "\u0014]";
            java.lang.String recoveredValue24 = com.spire.presentation.packages.sprtiha.spr_u2156__u201C_((java.lang.String)(recoveredValue23));
            java.lang.StringBuilder recoveredValue25 = ((java.lang.StringBuilder)(recoveredValue22)).append((java.lang.String)(recoveredValue24));
            java.lang.String recoveredValue26 = ((java.lang.StringBuilder)(recoveredValue25)).toString();
            java.lang.String recoveredValue27 = recoveredValue26;
            java.lang.StringBuilder recoveredValue29 = new java.lang.StringBuilder();
            java.lang.StringBuilder recoveredValue30 = ((java.lang.StringBuilder)(recoveredValue29)).insert((int)(0), (java.lang.String)(recoveredValue27));
            com.spire.presentation.packages.sprfpg[] recoveredValue31 = ((com.spire.presentation.packages.sprpfg)(this)).spr_u2031_;
            com.spire.presentation.packages.sprfpg recoveredValue32 = recoveredValue31[recoveredValue4];
            java.lang.String recoveredValue33 = ((com.spire.presentation.packages.sprfpg)(recoveredValue32)).toString();
            java.lang.StringBuilder recoveredValue34 = ((java.lang.StringBuilder)(recoveredValue30)).append((java.lang.String)(recoveredValue33));
            java.lang.String recoveredValue35 = ((java.lang.StringBuilder)(recoveredValue34)).toString();
            java.lang.String recoveredValue36 = recoveredValue35;
            int recoveredValue37 = ((com.spire.presentation.packages.sprpfg)(this)).spr_u201D_;
            int recoveredValue38 = (recoveredValue37 - 1);
            if (recoveredValue4 != recoveredValue38) {
               java.lang.StringBuilder recoveredValue40 = new java.lang.StringBuilder();
               java.lang.StringBuilder recoveredValue41 = ((java.lang.StringBuilder)(recoveredValue40)).insert((int)(0), (java.lang.String)(recoveredValue36));
               java.lang.String recoveredValue42 = "[\u0018\f";
               java.lang.String recoveredValue43 = com.spire.presentation.packages.sprtiha.spr_u2156__u201C_((java.lang.String)(recoveredValue42));
               java.lang.StringBuilder recoveredValue44 = ((java.lang.StringBuilder)(recoveredValue41)).append((java.lang.String)(recoveredValue43));
               java.lang.String recoveredValue45 = ((java.lang.StringBuilder)(recoveredValue44)).toString();
               java.lang.String recoveredValue46 = recoveredValue45;
               int recoveredValue47 = recoveredValue4 + (1);
               java.lang.String recoveredValue48 = (java.lang.String)(recoveredValue46);
               int recoveredValue49 = (int)(recoveredValue47);
               int recoveredValue50 = (int)(recoveredValue47);
               recoveredValue3 = recoveredValue48;
               recoveredValue4 = recoveredValue49;
               recoveredValue5 = recoveredValue50;
               continue looprecoveredValue6;
            } else {
               java.lang.StringBuilder recoveredValue52 = new java.lang.StringBuilder();
               java.lang.StringBuilder recoveredValue53 = ((java.lang.StringBuilder)(recoveredValue52)).insert((int)(0), (java.lang.String)(recoveredValue36));
               java.lang.String recoveredValue54 = "\to";
               java.lang.String recoveredValue55 = com.spire.presentation.packages.sprbtm.spr_u2156__u201C_((java.lang.String)(recoveredValue54));
               java.lang.StringBuilder recoveredValue56 = ((java.lang.StringBuilder)(recoveredValue53)).append((java.lang.String)(recoveredValue55));
               java.lang.String recoveredValue57 = ((java.lang.StringBuilder)(recoveredValue56)).toString();
               java.lang.String recoveredValue58 = recoveredValue57;
               int recoveredValue59 = recoveredValue4 + (1);
               java.lang.String recoveredValue60 = (java.lang.String)(recoveredValue58);
               int recoveredValue61 = (int)(recoveredValue59);
               int recoveredValue62 = (int)(recoveredValue59);
               recoveredValue3 = recoveredValue60;
               recoveredValue4 = recoveredValue61;
               recoveredValue5 = recoveredValue62;
               continue looprecoveredValue6;
            }
         }
      }
   }
}
