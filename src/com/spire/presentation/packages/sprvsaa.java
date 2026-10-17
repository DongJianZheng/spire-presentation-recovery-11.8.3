package com.spire.presentation.packages;

public class sprvsaa implements sprkla {
   private sprwvn spr_u2031_ ;

   public sprwvn spr_u244A__u25A4_/* $VF was: spr⑊▤ */() {
      return this.spr_u2031_;
   }

   

   

   @Override
   public byte[] spr_u244A__u2122_/* $VF was: spr⑊™ */() throws Exception {
      int i = 0;
      byte[] abyte;
      if (this.spr_u2031_.size() > 0) {
         int j;
         int j4 = j = 0;
         i += 12;

         while (j4 < this.spr_u2031_.size()) {
            i += 32;
            i += 16;
            j4 = ((sprawaa)this.spr_u2031_.get(j)).spr_u2547__u232E_/* $VF was: spr╇⌮ */().length();
            i += 4;
            int a = j4 + 1;
            i += a * 2;
            if ((a & 1) != 0) {
               i += 2;
            }

            j4 = ++j;
         }

         j = 0;
         byte[] abyte1 = new byte[i];
         int k4 = 1;
         abyte = abyte1;
         sprtxaa.spr_u2031__u25A4_/* $VF was: spr‱▤ */(abyte, j, spresaa.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */());
         int k1 = j + 4;
         sprtxaa.spr_u2031__u25A4_/* $VF was: spr‱▤ */(abyte1, j + 2, 0);
         j = k1 + 4;
         sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, k1, i - 8);
         k4 = this.spr_u2031_.size();
         int l1 = j + 4;
         sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte1, j, k4 * 6);

         int k3;
         for (int i4 = k3 = 0; i4 < this.spr_u2031_.size(); i4 = ++k3) {
            j = l1 + 4;
            sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, l1, 3);
            int i2 = j + 4;
            sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, j, 7);
            j = i2 + 4;
            sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i2, 3);
            int j2 = j + 4;
            sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, j, 6);
            j = j2 + 4;
            sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, j2, 3);
            int k2 = j + 4;
            sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, j, 0);
            j = k2 + 4;
            sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, k2, 3);
            sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, j, 7);
            Object object = this.spr_u2031_.get(k3);
            j += 4;
            if (((sprawaa)object).spr_u2583_/* $VF was: spr▃ */() == sprevaa.spr_u2031_) {
               int l2 = j + 4;
               sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, j, 31);
               j = l2 + 4;
               sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, l2, 1);
               int i3 = j + 4;
               sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, j, 0);
               sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i3, 31);
               object = this.spr_u2031_.get(k3);
               j = i3 + 4;
               int l = ((sprawaa)object).spr_u2547__u232E_/* $VF was: spr╇⌮ */().length() + 1;
               sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, j, l);
               sprfkha sprfkha = new sprfkha();
               j += 4;
               sprfkha.spr_u322B__u20E1__u215B_/* $VF was: spr㈫⃡⅛ */(((sprawaa)this.spr_u2031_.get(k3)).spr_u2547__u232E_/* $VF was: spr╇⌮ */(), 0, l - 1, abyte, j);
               l1 = j + l * 2;
               if ((l & 1) != 0) {
                  l1 += 2;
               }
            } else {
               sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, j, 31);
               j += 4;
               String s1 = ((sprawaa)this.spr_u2031_.get(k3)).spr_u2547__u232E_/* $VF was: spr╇⌮ */();
               String s = "";
               if (s1.indexOf(35) >= 0) {
                  int a;
                  s = s1.substring((a = s1.indexOf(35)) + 1);
                  s1 = s1.substring(0, 0 + a);
               }

               int l3 = s1.length() + 1;
               sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, j, l3);
               sprfkha sprfkhax = new sprfkha();
               j += 4;
               sprfkha sprfkhax__local163_24 = sprfkhax;
               sprfkhax__local163_24.spr_u322B__u20E1__u215B_/* $VF was: spr㈫⃡⅛ */(s1, 0, l3 - 1, abyte, j);
               j += l3 * 2;
               if ((l3 & 1) != 0) {
                  j += 2;
               }

               int j3 = j + 4;
               sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, j, 31);
               if (s.length() > 0) {
                  int ax = s.length() + 1;
                  sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, j3, ax);
                  j = j3 + 4;
                  sprfkhax__local163_24.spr_u322B__u20E1__u215B_/* $VF was: spr㈫⃡⅛ */(s, 0, ax - 1, abyte, j);
                  l1 = j + ax * 2;
                  if ((ax & 1) != 0) {
                     l1 += 2;
                  }
               } else {
                  j = j3 + 4;
                  sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, j3, 1);
                  l1 = j + 4;
                  sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, j, 0);
               }
            }
         }
      } else {
         sprpdja sprpdja = new sprpdja();
         sprtxaa.spr_u2122__u25A4_/* $VF was: spr™▤ */(sprpdja, spresaa.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */());
         sprtxaa.spr_u2122__u25A4_/* $VF was: spr™▤ */(sprpdja, 4);
         sprtxaa.spr_u2122__u25A4_/* $VF was: spr™▤ */(sprpdja, 0);
         abyte = sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      }

      return abyte;
   }


   public sprvsaa() {
      super();
      com.spire.presentation.packages.sprwvn recoveredValue1 = new com.spire.presentation.packages.sprwvn();
      this.spr_u2031_ = recoveredValue1;
      return;
   }

   public sprvsaa(com.spire.presentation.packages.sprbzaa arg0) throws java.lang.Exception {
      super();
      com.spire.presentation.packages.sprwvn recoveredValue1 = new com.spire.presentation.packages.sprwvn();
      this.spr_u2031_ = recoveredValue1;
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprbzaa)(arg0)).spr_u244A__u2122_();
      byte[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 4;
      int recoveredValue5 = recoveredValue4 + (4);
      int recoveredValue6 = com.spire.presentation.packages.sprtxaa.spr_u251C__u25A5_((byte[])(recoveredValue3), (int)(recoveredValue4));
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = recoveredValue5 + (4);
      int recoveredValue9 = com.spire.presentation.packages.sprtxaa.spr_u251C__u25A5_((byte[])(recoveredValue3), (int)(recoveredValue5));
      int recoveredValue10 = recoveredValue9;
      int recoveredValue11 = (int)(recoveredValue8);
      int recoveredValue12 = (int)(recoveredValue10);
      int recoveredValue13 = (int)(recoveredValue10);
      looprecoveredValue14: while (true) {
         if (recoveredValue13 <= 0) {
            return;
         } else {
            int recoveredValue15 = recoveredValue11 + (36);
            int recoveredValue16 = recoveredValue15 + (4);
            int recoveredValue17 = com.spire.presentation.packages.sprtxaa.spr_u251C__u25A5_((byte[])(recoveredValue3), (int)(recoveredValue15));
            int recoveredValue18 = recoveredValue17;
            int recoveredValue89;
            com.spire.presentation.packages.sprevaa recoveredValue90;
            java.lang.String recoveredValue91;
            int recoveredValue92;
            com.spire.presentation.packages.sprfkha recoveredValue93;
            joinrecoveredValue19: {
      if (recoveredValue18 != 1) {
               com.spire.presentation.packages.sprevaa recoveredValue20 = com.spire.presentation.packages.sprevaa.spr_u2020_;
               com.spire.presentation.packages.sprevaa recoveredValue21 = recoveredValue20;
               com.spire.presentation.packages.sprfkha recoveredValue23 = new com.spire.presentation.packages.sprfkha();
               com.spire.presentation.packages.sprfkha recoveredValue24 = recoveredValue23;
               int recoveredValue25 = (recoveredValue18 - 1);
               int recoveredValue26 = (recoveredValue25 * 2);
               java.lang.String recoveredValue27 = ((com.spire.presentation.packages.sprfkha)(recoveredValue23)).spr_u252C__u215B_((byte[])(recoveredValue3), (int)(recoveredValue16), (int)(recoveredValue26));
               java.lang.String recoveredValue28 = recoveredValue27;
               int recoveredValue29 = (recoveredValue18 * 2);
               int recoveredValue30 = (recoveredValue16 + recoveredValue29);
               int recoveredValue31 = recoveredValue30;
               int recoveredValue32 = (recoveredValue18 & 1);
               int recoveredValue37;
               joinrecoveredValue33: {
         if (recoveredValue32 == 0) {
                  recoveredValue37 = (int)(recoveredValue31);
                  break joinrecoveredValue33;
               } else {
                  int recoveredValue35 = recoveredValue31 + (2);
                  recoveredValue37 = (int)(recoveredValue35);
                  break joinrecoveredValue33;
               }
               }
               int recoveredValue38 = recoveredValue37 + (4);
               int recoveredValue39 = recoveredValue38 + (4);
               int recoveredValue40 = com.spire.presentation.packages.sprtxaa.spr_u251C__u25A5_((byte[])(recoveredValue3), (int)(recoveredValue38));
               int recoveredValue41 = recoveredValue40;
               if (recoveredValue41 <= 1) {
                  int recoveredValue42 = recoveredValue39 + (4);
                  recoveredValue89 = (int)(recoveredValue42);
      recoveredValue90 = (com.spire.presentation.packages.sprevaa)(recoveredValue21);
      recoveredValue91 = (java.lang.String)(recoveredValue28);
      recoveredValue92 = (int)(recoveredValue18);
      recoveredValue93 = (com.spire.presentation.packages.sprfkha)(recoveredValue24);
                  break joinrecoveredValue19;
               } else {
                  int recoveredValue44 = (recoveredValue41 - 1);
                  int recoveredValue45 = (recoveredValue44 * 2);
                  java.lang.String recoveredValue46 = ((com.spire.presentation.packages.sprfkha)(recoveredValue24)).spr_u252C__u215B_((byte[])(recoveredValue3), (int)(recoveredValue39), (int)(recoveredValue45));
                  java.lang.String recoveredValue47 = recoveredValue46;
                  int recoveredValue48 = (recoveredValue41 * 2);
                  int recoveredValue49 = (recoveredValue39 + recoveredValue48);
                  int recoveredValue50 = recoveredValue49;
                  int recoveredValue51 = (recoveredValue41 & 1);
                  int recoveredValue56;
                  joinrecoveredValue52: {
            if (recoveredValue51 == 0) {
                     recoveredValue56 = (int)(recoveredValue50);
                     break joinrecoveredValue52;
                  } else {
                     int recoveredValue54 = recoveredValue50 + (2);
                     recoveredValue56 = (int)(recoveredValue54);
                     break joinrecoveredValue52;
                  }
                  }
                  java.lang.StringBuilder recoveredValue58 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue59 = ((java.lang.StringBuilder)(recoveredValue58)).insert((int)(0), (java.lang.String)(recoveredValue28));
                  java.lang.String recoveredValue60 = "#";
                  java.lang.StringBuilder recoveredValue61 = ((java.lang.StringBuilder)(recoveredValue59)).append((java.lang.String)(recoveredValue60));
                  java.lang.StringBuilder recoveredValue62 = ((java.lang.StringBuilder)(recoveredValue61)).append((java.lang.String)(recoveredValue47));
                  java.lang.String recoveredValue63 = ((java.lang.StringBuilder)(recoveredValue62)).toString();
                  java.lang.String recoveredValue64 = recoveredValue63;
                  recoveredValue89 = (int)(recoveredValue56);
      recoveredValue90 = (com.spire.presentation.packages.sprevaa)(recoveredValue21);
      recoveredValue91 = (java.lang.String)(recoveredValue64);
      recoveredValue92 = (int)(recoveredValue18);
      recoveredValue93 = (com.spire.presentation.packages.sprfkha)(recoveredValue24);
                  break joinrecoveredValue19;
               }
            } else {
               int recoveredValue66 = recoveredValue16 + (8);
               com.spire.presentation.packages.sprevaa recoveredValue67 = com.spire.presentation.packages.sprevaa.spr_u2031_;
               com.spire.presentation.packages.sprevaa recoveredValue68 = recoveredValue67;
               int recoveredValue69 = com.spire.presentation.packages.sprtxaa.spr_u251C__u25A5_((byte[])(recoveredValue3), (int)(recoveredValue66));
               int recoveredValue70 = recoveredValue69;
               com.spire.presentation.packages.sprfkha recoveredValue72 = new com.spire.presentation.packages.sprfkha();
               int recoveredValue73 = recoveredValue66 + (4);
               com.spire.presentation.packages.sprfkha recoveredValue74 = recoveredValue72;
               int recoveredValue75 = (recoveredValue70 - 1);
               int recoveredValue76 = (recoveredValue75 * 2);
               java.lang.String recoveredValue77 = ((com.spire.presentation.packages.sprfkha)(recoveredValue72)).spr_u252C__u215B_((byte[])(recoveredValue3), (int)(recoveredValue73), (int)(recoveredValue76));
               java.lang.String recoveredValue78 = recoveredValue77;
               int recoveredValue79 = (recoveredValue70 * 2);
               int recoveredValue80 = (recoveredValue73 + recoveredValue79);
               int recoveredValue81 = recoveredValue80;
               int recoveredValue82 = (recoveredValue70 & 1);
               int recoveredValue87;
               joinrecoveredValue83: {
         if (recoveredValue82 == 0) {
                  recoveredValue87 = (int)(recoveredValue81);
                  break joinrecoveredValue83;
               } else {
                  int recoveredValue85 = recoveredValue81 + (2);
                  recoveredValue87 = (int)(recoveredValue85);
                  break joinrecoveredValue83;
               }
               }
               recoveredValue89 = (int)(recoveredValue87);
      recoveredValue90 = (com.spire.presentation.packages.sprevaa)(recoveredValue68);
      recoveredValue91 = (java.lang.String)(recoveredValue78);
      recoveredValue92 = (int)(recoveredValue70);
      recoveredValue93 = (com.spire.presentation.packages.sprfkha)(recoveredValue74);
               break joinrecoveredValue19;
            }
            }
            com.spire.presentation.packages.sprwvn recoveredValue94 = ((com.spire.presentation.packages.sprvsaa)(this)).spr_u2031_;
            int recoveredValue96;
            com.spire.presentation.packages.sprawaa recoveredValue97 = new com.spire.presentation.packages.sprawaa((switch (0) { default -> {
               recoveredValue96 = recoveredValue12 + (-6);
               yield (com.spire.presentation.packages.sprevaa)(recoveredValue90);
            } }), (java.lang.String)(recoveredValue91));
            int recoveredValue98 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue94), (java.lang.Object)(recoveredValue97));
            int recoveredValue99 = (int)(recoveredValue89);
            int recoveredValue100 = (int)(recoveredValue96);
            int recoveredValue101 = (int)(recoveredValue96);
            recoveredValue11 = recoveredValue99;
            recoveredValue12 = recoveredValue100;
            recoveredValue13 = recoveredValue101;
            continue looprecoveredValue14;
         }
      }
   }
}
