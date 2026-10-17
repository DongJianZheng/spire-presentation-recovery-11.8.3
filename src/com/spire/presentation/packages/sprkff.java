package com.spire.presentation.packages;

import java.util.Vector;

public class sprkff {
   private byte[] spr_u2022_;
   private Vector spr_u00AE_;
   private int spr_u00A9_;
   private boolean spr_u2019_;
   private int spr_u00B6_;
   private Vector spr_u201C_;
   private byte[] spr_u2018_;
   private boolean spr_u2020_;
   private boolean spr_u2026_;
   private sprgf spr_u203C_;
   private int spr_u201D_;
   private byte[] spr_u2031_;

   public void spr_u2523__u203B_/* $VF was: spr┣※ */(byte[] abyte) {
      if (!this.spr_u2026_) {
         this.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      }

      this.spr_u2031_ = abyte;
      this.spr_u201D_ = this.spr_u00A9_;
      this.spr_u2020_ = true;
   }

   public sprkff(Vector vector, int i, sprgf sprgf) {
      this.spr_u00AE_ = vector;
      this.spr_u00A9_ = i;
      this.spr_u2031_ = null;
      this.spr_u2026_ = false;
      this.spr_u2020_ = false;
      this.spr_u2019_ = false;
      this.spr_u203C_ = sprgf;
      byte[] abyte1 = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag1 = true;
      this.spr_u2018_ = abyte1;
      byte[] abyte = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      this.spr_u2022_ = abyte;
   }

   public int[] spr_u244A__u2042_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00B6_;
      int recoveredValue1 = (6 + recoveredValue0);
      int[] recoveredValue2 = new int[recoveredValue1];
      int[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00A9_;
      recoveredValue3[0] = recoveredValue4;
      int recoveredValue5 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00B6_;
      recoveredValue3[1] = recoveredValue5;
      int recoveredValue6 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201D_;
      recoveredValue3[2] = recoveredValue6;
      boolean recoveredValue7 = ((com.spire.presentation.packages.sprkff)(this)).spr_u2020_;
      if ((recoveredValue7 ? 1 : 0) == 0) {
         recoveredValue3[3] = 0;
         boolean recoveredValue8 = ((com.spire.presentation.packages.sprkff)(this)).spr_u2026_;
         if ((recoveredValue8 ? 1 : 0) == 0) {
            recoveredValue3[4] = 0;
            boolean recoveredValue9 = ((com.spire.presentation.packages.sprkff)(this)).spr_u2019_;
            if ((recoveredValue9 ? 1 : 0) == 0) {
               recoveredValue3[5] = 0;
               int recoveredValue10 = 0;
               int recoveredValue11 = (int)(recoveredValue10);
               int recoveredValue12 = (int)(0);
               looprecoveredValue13: while (true) {
                  int recoveredValue14 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00B6_;
                  if (recoveredValue12 >= recoveredValue14) {
                     return (int[])(recoveredValue3);
                  } else {
                     int recoveredValue15 = (6 + recoveredValue11);
                     java.util.Vector recoveredValue16 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201C_;
                     java.lang.Object recoveredValue17 = ((java.util.Vector)(recoveredValue16)).elementAt((int)(recoveredValue11));
                     java.lang.Integer recoveredValue18 = (java.lang.Integer)((java.lang.Object)(recoveredValue17));
                     int recoveredValue19 = ((java.lang.Integer)(recoveredValue18)).intValue();
                     int recoveredValue20 = recoveredValue11 + (1);
                     recoveredValue3[recoveredValue15] = recoveredValue19;
                     int recoveredValue21 = (int)(recoveredValue20);
                     int recoveredValue22 = (int)(recoveredValue20);
                     recoveredValue11 = recoveredValue21;
                     recoveredValue12 = recoveredValue22;
                     continue looprecoveredValue13;
                  }
               }
            } else {
               recoveredValue3[5] = 1;
               int recoveredValue23 = 0;
               int recoveredValue24 = (int)(recoveredValue23);
               int recoveredValue25 = (int)(0);
               looprecoveredValue26: while (true) {
                  int recoveredValue27 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00B6_;
                  if (recoveredValue25 >= recoveredValue27) {
                     return (int[])(recoveredValue3);
                  } else {
                     int recoveredValue28 = (6 + recoveredValue24);
                     java.util.Vector recoveredValue29 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201C_;
                     java.lang.Object recoveredValue30 = ((java.util.Vector)(recoveredValue29)).elementAt((int)(recoveredValue24));
                     java.lang.Integer recoveredValue31 = (java.lang.Integer)((java.lang.Object)(recoveredValue30));
                     int recoveredValue32 = ((java.lang.Integer)(recoveredValue31)).intValue();
                     int recoveredValue33 = recoveredValue24 + (1);
                     recoveredValue3[recoveredValue28] = recoveredValue32;
                     int recoveredValue34 = (int)(recoveredValue33);
                     int recoveredValue35 = (int)(recoveredValue33);
                     recoveredValue24 = recoveredValue34;
                     recoveredValue25 = recoveredValue35;
                     continue looprecoveredValue26;
                  }
               }
            }
         } else {
            recoveredValue3[4] = 1;
            boolean recoveredValue36 = ((com.spire.presentation.packages.sprkff)(this)).spr_u2019_;
            if ((recoveredValue36 ? 1 : 0) == 0) {
               recoveredValue3[5] = 0;
               int recoveredValue37 = 0;
               int recoveredValue38 = (int)(recoveredValue37);
               int recoveredValue39 = (int)(0);
               looprecoveredValue40: while (true) {
                  int recoveredValue41 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00B6_;
                  if (recoveredValue39 >= recoveredValue41) {
                     return (int[])(recoveredValue3);
                  } else {
                     int recoveredValue42 = (6 + recoveredValue38);
                     java.util.Vector recoveredValue43 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201C_;
                     java.lang.Object recoveredValue44 = ((java.util.Vector)(recoveredValue43)).elementAt((int)(recoveredValue38));
                     java.lang.Integer recoveredValue45 = (java.lang.Integer)((java.lang.Object)(recoveredValue44));
                     int recoveredValue46 = ((java.lang.Integer)(recoveredValue45)).intValue();
                     int recoveredValue47 = recoveredValue38 + (1);
                     recoveredValue3[recoveredValue42] = recoveredValue46;
                     int recoveredValue48 = (int)(recoveredValue47);
                     int recoveredValue49 = (int)(recoveredValue47);
                     recoveredValue38 = recoveredValue48;
                     recoveredValue39 = recoveredValue49;
                     continue looprecoveredValue40;
                  }
               }
            } else {
               recoveredValue3[5] = 1;
               int recoveredValue50 = 0;
               int recoveredValue51 = (int)(recoveredValue50);
               int recoveredValue52 = (int)(0);
               looprecoveredValue53: while (true) {
                  int recoveredValue54 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00B6_;
                  if (recoveredValue52 >= recoveredValue54) {
                     return (int[])(recoveredValue3);
                  } else {
                     int recoveredValue55 = (6 + recoveredValue51);
                     java.util.Vector recoveredValue56 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201C_;
                     java.lang.Object recoveredValue57 = ((java.util.Vector)(recoveredValue56)).elementAt((int)(recoveredValue51));
                     java.lang.Integer recoveredValue58 = (java.lang.Integer)((java.lang.Object)(recoveredValue57));
                     int recoveredValue59 = ((java.lang.Integer)(recoveredValue58)).intValue();
                     int recoveredValue60 = recoveredValue51 + (1);
                     recoveredValue3[recoveredValue55] = recoveredValue59;
                     int recoveredValue61 = (int)(recoveredValue60);
                     int recoveredValue62 = (int)(recoveredValue60);
                     recoveredValue51 = recoveredValue61;
                     recoveredValue52 = recoveredValue62;
                     continue looprecoveredValue53;
                  }
               }
            }
         }
      } else {
         recoveredValue3[3] = 1;
         boolean recoveredValue63 = ((com.spire.presentation.packages.sprkff)(this)).spr_u2026_;
         if ((recoveredValue63 ? 1 : 0) == 0) {
            recoveredValue3[4] = 0;
            boolean recoveredValue64 = ((com.spire.presentation.packages.sprkff)(this)).spr_u2019_;
            if ((recoveredValue64 ? 1 : 0) == 0) {
               recoveredValue3[5] = 0;
               int recoveredValue65 = 0;
               int recoveredValue66 = (int)(recoveredValue65);
               int recoveredValue67 = (int)(0);
               looprecoveredValue68: while (true) {
                  int recoveredValue69 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00B6_;
                  if (recoveredValue67 >= recoveredValue69) {
                     return (int[])(recoveredValue3);
                  } else {
                     int recoveredValue70 = (6 + recoveredValue66);
                     java.util.Vector recoveredValue71 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201C_;
                     java.lang.Object recoveredValue72 = ((java.util.Vector)(recoveredValue71)).elementAt((int)(recoveredValue66));
                     java.lang.Integer recoveredValue73 = (java.lang.Integer)((java.lang.Object)(recoveredValue72));
                     int recoveredValue74 = ((java.lang.Integer)(recoveredValue73)).intValue();
                     int recoveredValue75 = recoveredValue66 + (1);
                     recoveredValue3[recoveredValue70] = recoveredValue74;
                     int recoveredValue76 = (int)(recoveredValue75);
                     int recoveredValue77 = (int)(recoveredValue75);
                     recoveredValue66 = recoveredValue76;
                     recoveredValue67 = recoveredValue77;
                     continue looprecoveredValue68;
                  }
               }
            } else {
               recoveredValue3[5] = 1;
               int recoveredValue78 = 0;
               int recoveredValue79 = (int)(recoveredValue78);
               int recoveredValue80 = (int)(0);
               looprecoveredValue81: while (true) {
                  int recoveredValue82 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00B6_;
                  if (recoveredValue80 >= recoveredValue82) {
                     return (int[])(recoveredValue3);
                  } else {
                     int recoveredValue83 = (6 + recoveredValue79);
                     java.util.Vector recoveredValue84 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201C_;
                     java.lang.Object recoveredValue85 = ((java.util.Vector)(recoveredValue84)).elementAt((int)(recoveredValue79));
                     java.lang.Integer recoveredValue86 = (java.lang.Integer)((java.lang.Object)(recoveredValue85));
                     int recoveredValue87 = ((java.lang.Integer)(recoveredValue86)).intValue();
                     int recoveredValue88 = recoveredValue79 + (1);
                     recoveredValue3[recoveredValue83] = recoveredValue87;
                     int recoveredValue89 = (int)(recoveredValue88);
                     int recoveredValue90 = (int)(recoveredValue88);
                     recoveredValue79 = recoveredValue89;
                     recoveredValue80 = recoveredValue90;
                     continue looprecoveredValue81;
                  }
               }
            }
         } else {
            recoveredValue3[4] = 1;
            boolean recoveredValue91 = ((com.spire.presentation.packages.sprkff)(this)).spr_u2019_;
            if ((recoveredValue91 ? 1 : 0) == 0) {
               recoveredValue3[5] = 0;
               int recoveredValue92 = 0;
               int recoveredValue93 = (int)(recoveredValue92);
               int recoveredValue94 = (int)(0);
               looprecoveredValue95: while (true) {
                  int recoveredValue96 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00B6_;
                  if (recoveredValue94 >= recoveredValue96) {
                     return (int[])(recoveredValue3);
                  } else {
                     int recoveredValue97 = (6 + recoveredValue93);
                     java.util.Vector recoveredValue98 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201C_;
                     java.lang.Object recoveredValue99 = ((java.util.Vector)(recoveredValue98)).elementAt((int)(recoveredValue93));
                     java.lang.Integer recoveredValue100 = (java.lang.Integer)((java.lang.Object)(recoveredValue99));
                     int recoveredValue101 = ((java.lang.Integer)(recoveredValue100)).intValue();
                     int recoveredValue102 = recoveredValue93 + (1);
                     recoveredValue3[recoveredValue97] = recoveredValue101;
                     int recoveredValue103 = (int)(recoveredValue102);
                     int recoveredValue104 = (int)(recoveredValue102);
                     recoveredValue93 = recoveredValue103;
                     recoveredValue94 = recoveredValue104;
                     continue looprecoveredValue95;
                  }
               }
            } else {
               recoveredValue3[5] = 1;
               int recoveredValue105 = 0;
               int recoveredValue106 = (int)(recoveredValue105);
               int recoveredValue107 = (int)(0);
               looprecoveredValue108: while (true) {
                  int recoveredValue109 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00B6_;
                  if (recoveredValue107 >= recoveredValue109) {
                     return (int[])(recoveredValue3);
                  } else {
                     int recoveredValue110 = (6 + recoveredValue106);
                     java.util.Vector recoveredValue111 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201C_;
                     java.lang.Object recoveredValue112 = ((java.util.Vector)(recoveredValue111)).elementAt((int)(recoveredValue106));
                     java.lang.Integer recoveredValue113 = (java.lang.Integer)((java.lang.Object)(recoveredValue112));
                     int recoveredValue114 = ((java.lang.Integer)(recoveredValue113)).intValue();
                     int recoveredValue115 = recoveredValue106 + (1);
                     recoveredValue3[recoveredValue110] = recoveredValue114;
                     int recoveredValue116 = (int)(recoveredValue115);
                     int recoveredValue117 = (int)(recoveredValue115);
                     recoveredValue106 = recoveredValue116;
                     recoveredValue107 = recoveredValue117;
                     continue looprecoveredValue108;
                  }
               }
            }
         }
      }
   }

   public void spr_u2582__u222E_/* $VF was: spr▂∮ */(spraze spraze) {
      spraze.spr_u250A__u203B_/* $VF was: spr┊※ */(this.spr_u2018_);
   }

   public sprkff(sprgf sprgf, byte[][] abyte, int[] aint) {
      this.spr_u203C_ = sprgf;
      this.spr_u00A9_ = aint[0];
      this.spr_u00B6_ = aint[1];
      this.spr_u201D_ = aint[2];
      int[] aint1;
      if (aint[3] == 1) {
         aint1 = aint;
         this.spr_u2020_ = true;
      } else {
         this.spr_u2020_ = false;
         aint1 = aint;
      }

      if (aint1[4] == 1) {
         aint1 = aint;
         this.spr_u2026_ = true;
      } else {
         this.spr_u2026_ = false;
         aint1 = aint;
      }

      sprkff sprkff;
      if (aint1[5] == 1) {
         sprkff = this;
         this.spr_u2019_ = true;
      } else {
         sprkff = this;
         this.spr_u2019_ = false;
      }

      sprkff.spr_u201C_ = new Vector();

      int i;
      for (int j = i = 0; j < this.spr_u00B6_; j = i) {
         int i1 = 6 + i;
         i++;
         this.spr_u201C_.addElement(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(aint[i1]));
      }

      this.spr_u2031_ = abyte[0];
      this.spr_u2022_ = abyte[1];
      this.spr_u2018_ = abyte[2];
      this.spr_u00AE_ = new Vector();

      for (int k = i = 0; k < this.spr_u00B6_; k = i) {
         int l = 3 + i;
         i++;
         this.spr_u00AE_.addElement(abyte[l]);
      }
   }

   @Override
   public String toString() {
      String s = sprrzk.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\u0018\u0017\u000f\u001a\u000b\u0001\u0002RJRJHJ");

      int i;
      for (int k = i = 0; k < 6 + this.spr_u00B6_; k = i) {
         StringBuilder stringbuilder = new StringBuilder().insert(0, s).append(this.spr_u244A__u2042_/* $VF was: spr⑊⁂ */()[i]);
         i++;
         s = stringbuilder.append(" ").toString();
      }

      for (int j = i = 0; j < 3 + this.spr_u00B6_; j = ++i) {
         if (this.spr_u2013__u203B_/* $VF was: spr–※ */()[i] != null) {
            s = new StringBuilder()
               .insert(0, s)
               .append(new String(sprfqe.spr_u251C__u201D_/* $VF was: spr├” */(this.spr_u2013__u203B_/* $VF was: spr–※ */()[i])))
               .append(" ")
               .toString();
         } else {
            s = new StringBuilder().insert(0, s).append(sprvoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\"6;z")).toString();
         }
      }

      return new StringBuilder().insert(0, s).append("  ").append(this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()).toString();
   }

   public void spr_u2551__u222D_(com.spire.presentation.packages.spraze arg0, byte[] arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprkff)(this)).spr_u2020_;
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         java.io.PrintStream recoveredValue1 = java.lang.System.err;
         java.lang.String recoveredValue2 = "<\u0005R\u0007\u001d\u0018\u0017J\u0007\u001a\u0016\u000b\u0006\u000fR\u001a\u001d\u0019\u0001\u0003\u0010\u0006\u0017J\u0014\u0005\u0000J\u0006\u0018\u0017\u000f\u001a\u000b\u0001\u0002R\u0003\u001c\u0019\u0006\u000b\u001c\t\u0017K";
         java.lang.String recoveredValue3 = com.spire.presentation.packages.sprrzk.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
         ((java.io.PrintStream)(recoveredValue1)).println((java.lang.String)(recoveredValue3));
         return;
      }
      boolean recoveredValue4 = ((com.spire.presentation.packages.sprkff)(this)).spr_u2026_;
      if (!((recoveredValue4 ? 1 : 0) != 0)) {
         java.io.PrintStream recoveredValue5 = java.lang.System.err;
         java.lang.String recoveredValue6 = "\u000e%?226)?z>4$.644?w48.w393#366> 2>w82<8(2z\"*3;#?";
         java.lang.String recoveredValue7 = com.spire.presentation.packages.sprvoo.spr_u2156__u201C_((java.lang.String)(recoveredValue6));
         ((java.io.PrintStream)(recoveredValue5)).println((java.lang.String)(recoveredValue7));
         return;
      }
      com.spire.presentation.packages.sprgf recoveredValue8 = ((com.spire.presentation.packages.sprkff)(this)).spr_u203C_;
      int recoveredValue9 = ((com.spire.presentation.packages.sprgf)(recoveredValue8)).spr_u2522__uFEFF__u2014_();
      byte[] recoveredValue10 = new byte[recoveredValue9];
      byte[] recoveredValue11 = recoveredValue10;
      int recoveredValue12 = -1;
      byte[] recoveredValue13 = ((com.spire.presentation.packages.sprkff)(this)).spr_u2022_;
      byte[] recoveredValue14 = ((com.spire.presentation.packages.spraze)(arg0)).spr_u250A__u203B_((byte[])(recoveredValue13));
      byte[] recoveredValue15 = ((com.spire.presentation.packages.sprkff)(this)).spr_u2031_;
      if (recoveredValue15 != null) {
         byte[] recoveredValue16 = arg1;
         int recoveredValue17 = 0;
         byte[] recoveredValue18 = (byte[])(recoveredValue16);
         int recoveredValue19 = (int)(recoveredValue17);
         com.spire.presentation.packages.sprkff recoveredValue20 = (com.spire.presentation.packages.sprkff)(this);
         looprecoveredValue21: while (true) {
            int recoveredValue22 = ((com.spire.presentation.packages.sprkff)(recoveredValue20)).spr_u00B6_;
            if (recoveredValue22 <= 0) {
               java.util.Vector recoveredValue23 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00AE_;
               ((java.util.Vector)(recoveredValue23)).addElement((java.lang.Object)(recoveredValue18));
               java.util.Vector recoveredValue24 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201C_;
               java.lang.Integer recoveredValue25 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(recoveredValue19));
               ((java.util.Vector)(recoveredValue24)).addElement((java.lang.Object)(recoveredValue25));
               int recoveredValue26 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00B6_;
               int recoveredValue27 = (recoveredValue26 + 1);
               ((com.spire.presentation.packages.sprkff)(this)).spr_u00B6_ = recoveredValue27;
               java.util.Vector recoveredValue28 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201C_;
               java.lang.Object recoveredValue29 = ((java.util.Vector)(recoveredValue28)).lastElement();
               java.lang.Integer recoveredValue30 = (java.lang.Integer)((java.lang.Object)(recoveredValue29));
               int recoveredValue31 = ((java.lang.Integer)(recoveredValue30)).intValue();
               int recoveredValue32 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201D_;
               if (recoveredValue31 != recoveredValue32) {
                  int recoveredValue33 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201D_;
                  int recoveredValue34 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00A9_;
                  if (recoveredValue33 != recoveredValue34) {
                     return;
                  } else {
                     ((com.spire.presentation.packages.sprkff)(this)).spr_u2020_ = ((1 & 1) != 0);
                     return;
                  }
               } else {
                  com.spire.presentation.packages.sprgf recoveredValue35 = ((com.spire.presentation.packages.sprkff)(this)).spr_u203C_;
                  int recoveredValue36 = ((com.spire.presentation.packages.sprgf)(recoveredValue35)).spr_u2522__uFEFF__u2014_();
                  int recoveredValue37 = (recoveredValue36 << 1);
                  byte[] recoveredValue38 = new byte[recoveredValue37];
                  byte[] recoveredValue39 = recoveredValue38;
                  byte[] recoveredValue40 = ((com.spire.presentation.packages.sprkff)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprgf recoveredValue41 = ((com.spire.presentation.packages.sprkff)(this)).spr_u203C_;
                  int recoveredValue42 = ((com.spire.presentation.packages.sprgf)(recoveredValue41)).spr_u2522__uFEFF__u2014_();
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue40), (int)(0), (java.lang.Object)(recoveredValue39), (int)(0), (int)(recoveredValue42));
                  java.util.Vector recoveredValue43 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00AE_;
                  java.lang.Object recoveredValue44 = ((java.util.Vector)(recoveredValue43)).lastElement();
                  com.spire.presentation.packages.sprgf recoveredValue45 = ((com.spire.presentation.packages.sprkff)(this)).spr_u203C_;
                  int recoveredValue46 = ((com.spire.presentation.packages.sprgf)(recoveredValue45)).spr_u2522__uFEFF__u2014_();
                  com.spire.presentation.packages.sprgf recoveredValue47 = ((com.spire.presentation.packages.sprkff)(this)).spr_u203C_;
                  int recoveredValue48 = ((com.spire.presentation.packages.sprgf)(recoveredValue47)).spr_u2522__uFEFF__u2014_();
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue44), (int)(0), (java.lang.Object)(recoveredValue39), (int)(recoveredValue46), (int)(recoveredValue48));
                  java.util.Vector recoveredValue49 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00AE_;
                  java.util.Vector recoveredValue50 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00AE_;
                  int recoveredValue51 = ((java.util.Vector)(recoveredValue50)).size();
                  int recoveredValue52 = (recoveredValue51 - 1);
                  ((java.util.Vector)(recoveredValue49)).removeElementAt((int)(recoveredValue52));
                  java.util.Vector recoveredValue53 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201C_;
                  java.util.Vector recoveredValue54 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201C_;
                  int recoveredValue55 = ((java.util.Vector)(recoveredValue54)).size();
                  int recoveredValue56 = (recoveredValue55 - 1);
                  ((java.util.Vector)(recoveredValue53)).removeElementAt((int)(recoveredValue56));
                  com.spire.presentation.packages.sprgf recoveredValue57 = ((com.spire.presentation.packages.sprkff)(this)).spr_u203C_;
                  int recoveredValue58 = recoveredValue39.length;
                  ((com.spire.presentation.packages.sprgf)(recoveredValue57)).spr_u2449_((byte[])(recoveredValue39), (int)(0), (int)(recoveredValue58));
                  com.spire.presentation.packages.sprgf recoveredValue59 = ((com.spire.presentation.packages.sprkff)(this)).spr_u203C_;
                  int recoveredValue60 = ((com.spire.presentation.packages.sprgf)(recoveredValue59)).spr_u2522__uFEFF__u2014_();
                  byte[] recoveredValue61 = new byte[recoveredValue60];
                  ((com.spire.presentation.packages.sprkff)(this)).spr_u2031_ = recoveredValue61;
                  com.spire.presentation.packages.sprgf recoveredValue62 = ((com.spire.presentation.packages.sprkff)(this)).spr_u203C_;
                  byte[] recoveredValue63 = ((com.spire.presentation.packages.sprkff)(this)).spr_u2031_;
                  int recoveredValue64 = ((com.spire.presentation.packages.sprgf)(recoveredValue62)).spr_u257E_((byte[])(recoveredValue63), (int)(0));
                  int recoveredValue65 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201D_;
                  int recoveredValue66 = (recoveredValue65 + 1);
                  ((com.spire.presentation.packages.sprkff)(this)).spr_u201D_ = recoveredValue66;
                  ((com.spire.presentation.packages.sprkff)(this)).spr_u00B6_ = 0;
                  int recoveredValue67 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201D_;
                  int recoveredValue68 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00A9_;
                  if (recoveredValue67 != recoveredValue68) {
                     return;
                  } else {
                     ((com.spire.presentation.packages.sprkff)(this)).spr_u2020_ = ((1 & 1) != 0);
                     return;
                  }
               }
            } else {
               java.util.Vector recoveredValue69 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201C_;
               java.lang.Object recoveredValue70 = ((java.util.Vector)(recoveredValue69)).lastElement();
               java.lang.Integer recoveredValue71 = (java.lang.Integer)((java.lang.Object)(recoveredValue70));
               int recoveredValue72 = ((java.lang.Integer)(recoveredValue71)).intValue();
               if (recoveredValue19 != recoveredValue72) {
                  java.util.Vector recoveredValue73 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00AE_;
                  ((java.util.Vector)(recoveredValue73)).addElement((java.lang.Object)(recoveredValue18));
                  java.util.Vector recoveredValue74 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201C_;
                  java.lang.Integer recoveredValue75 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(recoveredValue19));
                  ((java.util.Vector)(recoveredValue74)).addElement((java.lang.Object)(recoveredValue75));
                  int recoveredValue76 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00B6_;
                  int recoveredValue77 = (recoveredValue76 + 1);
                  ((com.spire.presentation.packages.sprkff)(this)).spr_u00B6_ = recoveredValue77;
                  java.util.Vector recoveredValue78 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201C_;
                  java.lang.Object recoveredValue79 = ((java.util.Vector)(recoveredValue78)).lastElement();
                  java.lang.Integer recoveredValue80 = (java.lang.Integer)((java.lang.Object)(recoveredValue79));
                  int recoveredValue81 = ((java.lang.Integer)(recoveredValue80)).intValue();
                  int recoveredValue82 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201D_;
                  if (recoveredValue81 != recoveredValue82) {
                     int recoveredValue83 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201D_;
                     int recoveredValue84 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00A9_;
                     if (recoveredValue83 != recoveredValue84) {
                        return;
                     } else {
                        ((com.spire.presentation.packages.sprkff)(this)).spr_u2020_ = ((1 & 1) != 0);
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprgf recoveredValue85 = ((com.spire.presentation.packages.sprkff)(this)).spr_u203C_;
                     int recoveredValue86 = ((com.spire.presentation.packages.sprgf)(recoveredValue85)).spr_u2522__uFEFF__u2014_();
                     int recoveredValue87 = (recoveredValue86 << 1);
                     byte[] recoveredValue88 = new byte[recoveredValue87];
                     byte[] recoveredValue89 = recoveredValue88;
                     byte[] recoveredValue90 = ((com.spire.presentation.packages.sprkff)(this)).spr_u2031_;
                     com.spire.presentation.packages.sprgf recoveredValue91 = ((com.spire.presentation.packages.sprkff)(this)).spr_u203C_;
                     int recoveredValue92 = ((com.spire.presentation.packages.sprgf)(recoveredValue91)).spr_u2522__uFEFF__u2014_();
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue90), (int)(0), (java.lang.Object)(recoveredValue89), (int)(0), (int)(recoveredValue92));
                     java.util.Vector recoveredValue93 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00AE_;
                     java.lang.Object recoveredValue94 = ((java.util.Vector)(recoveredValue93)).lastElement();
                     com.spire.presentation.packages.sprgf recoveredValue95 = ((com.spire.presentation.packages.sprkff)(this)).spr_u203C_;
                     int recoveredValue96 = ((com.spire.presentation.packages.sprgf)(recoveredValue95)).spr_u2522__uFEFF__u2014_();
                     com.spire.presentation.packages.sprgf recoveredValue97 = ((com.spire.presentation.packages.sprkff)(this)).spr_u203C_;
                     int recoveredValue98 = ((com.spire.presentation.packages.sprgf)(recoveredValue97)).spr_u2522__uFEFF__u2014_();
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue94), (int)(0), (java.lang.Object)(recoveredValue89), (int)(recoveredValue96), (int)(recoveredValue98));
                     java.util.Vector recoveredValue99 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00AE_;
                     java.util.Vector recoveredValue100 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00AE_;
                     int recoveredValue101 = ((java.util.Vector)(recoveredValue100)).size();
                     int recoveredValue102 = (recoveredValue101 - 1);
                     ((java.util.Vector)(recoveredValue99)).removeElementAt((int)(recoveredValue102));
                     java.util.Vector recoveredValue103 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201C_;
                     java.util.Vector recoveredValue104 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201C_;
                     int recoveredValue105 = ((java.util.Vector)(recoveredValue104)).size();
                     int recoveredValue106 = (recoveredValue105 - 1);
                     ((java.util.Vector)(recoveredValue103)).removeElementAt((int)(recoveredValue106));
                     com.spire.presentation.packages.sprgf recoveredValue107 = ((com.spire.presentation.packages.sprkff)(this)).spr_u203C_;
                     int recoveredValue108 = recoveredValue89.length;
                     ((com.spire.presentation.packages.sprgf)(recoveredValue107)).spr_u2449_((byte[])(recoveredValue89), (int)(0), (int)(recoveredValue108));
                     com.spire.presentation.packages.sprgf recoveredValue109 = ((com.spire.presentation.packages.sprkff)(this)).spr_u203C_;
                     int recoveredValue110 = ((com.spire.presentation.packages.sprgf)(recoveredValue109)).spr_u2522__uFEFF__u2014_();
                     byte[] recoveredValue111 = new byte[recoveredValue110];
                     ((com.spire.presentation.packages.sprkff)(this)).spr_u2031_ = recoveredValue111;
                     com.spire.presentation.packages.sprgf recoveredValue112 = ((com.spire.presentation.packages.sprkff)(this)).spr_u203C_;
                     byte[] recoveredValue113 = ((com.spire.presentation.packages.sprkff)(this)).spr_u2031_;
                     int recoveredValue114 = ((com.spire.presentation.packages.sprgf)(recoveredValue112)).spr_u257E_((byte[])(recoveredValue113), (int)(0));
                     int recoveredValue115 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201D_;
                     int recoveredValue116 = (recoveredValue115 + 1);
                     ((com.spire.presentation.packages.sprkff)(this)).spr_u201D_ = recoveredValue116;
                     ((com.spire.presentation.packages.sprkff)(this)).spr_u00B6_ = 0;
                     int recoveredValue117 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201D_;
                     int recoveredValue118 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00A9_;
                     if (recoveredValue117 != recoveredValue118) {
                        return;
                     } else {
                        ((com.spire.presentation.packages.sprkff)(this)).spr_u2020_ = ((1 & 1) != 0);
                        return;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprgf recoveredValue119 = ((com.spire.presentation.packages.sprkff)(this)).spr_u203C_;
                  int recoveredValue120 = ((com.spire.presentation.packages.sprgf)(recoveredValue119)).spr_u2522__uFEFF__u2014_();
                  int recoveredValue121 = (recoveredValue120 << 1);
                  byte[] recoveredValue122 = new byte[recoveredValue121];
                  byte[] recoveredValue123 = recoveredValue122;
                  java.util.Vector recoveredValue124 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00AE_;
                  java.lang.Object recoveredValue125 = ((java.util.Vector)(recoveredValue124)).lastElement();
                  com.spire.presentation.packages.sprgf recoveredValue126 = ((com.spire.presentation.packages.sprkff)(this)).spr_u203C_;
                  int recoveredValue127 = ((com.spire.presentation.packages.sprgf)(recoveredValue126)).spr_u2522__uFEFF__u2014_();
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue125), (int)(0), (java.lang.Object)(recoveredValue123), (int)(0), (int)(recoveredValue127));
                  java.util.Vector recoveredValue128 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00AE_;
                  java.util.Vector recoveredValue129 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00AE_;
                  int recoveredValue130 = ((java.util.Vector)(recoveredValue129)).size();
                  int recoveredValue131 = (recoveredValue130 - 1);
                  ((java.util.Vector)(recoveredValue128)).removeElementAt((int)(recoveredValue131));
                  java.util.Vector recoveredValue132 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201C_;
                  java.util.Vector recoveredValue133 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201C_;
                  int recoveredValue134 = ((java.util.Vector)(recoveredValue133)).size();
                  int recoveredValue135 = (recoveredValue134 - 1);
                  ((java.util.Vector)(recoveredValue132)).removeElementAt((int)(recoveredValue135));
                  com.spire.presentation.packages.sprgf recoveredValue136 = ((com.spire.presentation.packages.sprkff)(this)).spr_u203C_;
                  int recoveredValue137 = ((com.spire.presentation.packages.sprgf)(recoveredValue136)).spr_u2522__uFEFF__u2014_();
                  com.spire.presentation.packages.sprgf recoveredValue138 = ((com.spire.presentation.packages.sprkff)(this)).spr_u203C_;
                  int recoveredValue139 = ((com.spire.presentation.packages.sprgf)(recoveredValue138)).spr_u2522__uFEFF__u2014_();
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue18), (int)(0), (java.lang.Object)(recoveredValue123), (int)(recoveredValue137), (int)(recoveredValue139));
                  com.spire.presentation.packages.sprgf recoveredValue140 = ((com.spire.presentation.packages.sprkff)(this)).spr_u203C_;
                  int recoveredValue141 = recoveredValue123.length;
                  ((com.spire.presentation.packages.sprgf)(recoveredValue140)).spr_u2449_((byte[])(recoveredValue123), (int)(0), (int)(recoveredValue141));
                  com.spire.presentation.packages.sprgf recoveredValue142 = ((com.spire.presentation.packages.sprkff)(this)).spr_u203C_;
                  int recoveredValue143 = ((com.spire.presentation.packages.sprgf)(recoveredValue142)).spr_u2522__uFEFF__u2014_();
                  byte[] recoveredValue144 = new byte[recoveredValue143];
                  byte[] recoveredValue145 = recoveredValue144;
                  com.spire.presentation.packages.sprgf recoveredValue146 = ((com.spire.presentation.packages.sprkff)(this)).spr_u203C_;
                  int recoveredValue147 = recoveredValue19 + (1);
                  int recoveredValue148 = ((com.spire.presentation.packages.sprgf)(recoveredValue146)).spr_u257E_((byte[])(recoveredValue145), (int)(0));
                  int recoveredValue149 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00B6_;
                  int recoveredValue150 = (recoveredValue149 - 1);
                  ((com.spire.presentation.packages.sprkff)(this)).spr_u00B6_ = recoveredValue150;
                  byte[] recoveredValue151 = (byte[])(recoveredValue145);
                  int recoveredValue152 = (int)(recoveredValue147);
                  com.spire.presentation.packages.sprkff recoveredValue153 = (com.spire.presentation.packages.sprkff)(this);
                  recoveredValue18 = recoveredValue151;
                  recoveredValue19 = recoveredValue152;
                  recoveredValue20 = recoveredValue153;
                  continue looprecoveredValue21;
               }
            }
         }
      } else {
         ((com.spire.presentation.packages.sprkff)(this)).spr_u2031_ = arg1;
         ((com.spire.presentation.packages.sprkff)(this)).spr_u201D_ = 0;
         int recoveredValue154 = ((com.spire.presentation.packages.sprkff)(this)).spr_u201D_;
         int recoveredValue155 = ((com.spire.presentation.packages.sprkff)(this)).spr_u00A9_;
         if (recoveredValue154 != recoveredValue155) {
            return;
         } else {
            ((com.spire.presentation.packages.sprkff)(this)).spr_u2020_ = ((1 & 1) != 0);
            return;
         }
      }
   }

   public void spr_u250A__u2018_/* $VF was: spr┊‘ */() {
      if (!this.spr_u2019_) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprrzk.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u0017\u000f\u0016J"))
               .append(this.spr_u00A9_)
               .append(sprvoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("w48.w393#366> 2>"))
               .toString()
         );
      }

      this.spr_u201C_ = new Vector();
      this.spr_u00B6_ = 0;
      this.spr_u2031_ = null;
      this.spr_u201D_ = -1;
      this.spr_u2026_ = true;
      System.arraycopy(this.spr_u2018_, 0, this.spr_u2022_, 0, this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */());
   }

   public int spr_u2525__u2042_/* $VF was: spr┥⁂ */() {
      if (this.spr_u2031_ == null) {
         return this.spr_u00A9_;
      } else {
         return this.spr_u00B6_ == 0 ? this.spr_u201D_ : Math.min(this.spr_u201D_, (Integer)this.spr_u201C_.lastElement());
      }
   }

   public byte[] spr_u2536__u2042_/* $VF was: spr┶⁂ */() {
      return this.spr_u2022_;
   }

   public Vector spr_u2545__u203B_/* $VF was: spr╅※ */() {
      return this.spr_u00AE_;
   }

   public boolean spr_u222F__u203B_/* $VF was: spr∯※ */() {
      return this.spr_u2026_;
   }

   public byte[] spr_u215C__u2042_/* $VF was: spr⅜⁂ */() {
      return this.spr_u2031_;
   }

   public void spr_u2553__u203B_/* $VF was: spr╓※ */(byte[] abyte) {
      System.arraycopy(abyte, 0, this.spr_u2018_, 0, this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */());
      this.spr_u2019_ = true;
   }

   public void spr_u2122__u203B_/* $VF was: spr™※ */() {
      this.spr_u2020_ = this.spr_u2026_ = false;
      this.spr_u2031_ = null;
      this.spr_u00B6_ = 0;
      this.spr_u201D_ = -1;
   }

   public int spr_u215A__u2042_/* $VF was: spr⅚⁂ */() {
      return this.spr_u2031_ == null ? this.spr_u00A9_ : this.spr_u201D_;
   }

   public boolean spr_u2500__u203B_/* $VF was: spr─※ */() {
      return this.spr_u2020_;
   }

   public byte[][] spr_u2013__u203B_/* $VF was: spr–※ */() {
      byte[][] abyte = new byte[3 + this.spr_u00B6_][this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      int j = 0;
      abyte[0] = this.spr_u2031_;
      abyte[1] = this.spr_u2022_;
      abyte[2] = this.spr_u2018_;

      for (int i = 0; j < this.spr_u00B6_; j = i) {
         int k = 3 + i;
         byte[] abyte1 = (byte[])this.spr_u00AE_.elementAt(i);
         i++;
         abyte[k] = abyte1;
      }

      return abyte;
   }
}
