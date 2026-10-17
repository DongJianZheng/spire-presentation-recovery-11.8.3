package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprcye;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprfdl;
import com.spire.presentation.packages.sprlrk;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprvv;
import com.spire.presentation.packages.sprwjl;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprxxda;
import com.spire.presentation.packages.sprybl;
public class sprlvk implements sprvv {
   private int spr_u00AE_;
   private int spr_u00A9_;
   private final int spr_u2019_;
   private int spr_u00B6_;
   private int[] spr_u201C_;
   private int spr_u2018_;
   private final int spr_u2020_ = 8;
   private byte[] spr_u2026_;
   private byte[] spr_u203C_;
   private int[] spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public void spr_u25A8__uFEFF__u2014_(boolean arg0, com.spire.presentation.packages.sprbj arg1) {
      boolean recoveredValue0 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprtpk);
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         java.lang.IllegalArgumentException recoveredValue11 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprcye.spr_u2156__u201C_((java.lang.String)(("5\u001b*\u00140\u001c8U,\u0014.\u00141\u0010(\u0010.U,\u0014/\u00069\u0011|\u00013U\u0015&\u001d4\u001fU5\u001b5\u0001|X|"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg1)).getClass()))).getName())))))).toString())));
         throw recoveredValue11;
      }
      com.spire.presentation.packages.sprtpk recoveredValue12 = (com.spire.presentation.packages.sprtpk)((java.lang.Object)(arg1));
      byte[] recoveredValue13 = ((com.spire.presentation.packages.sprtpk)(recoveredValue12)).spr_u2447_();
      byte[] recoveredValue14 = recoveredValue13;
      this.spr_u2501__u2022_((byte[])(recoveredValue14));
      java.lang.String recoveredValue16;
      int recoveredValue17;
      int recoveredValue23;
      com.spire.presentation.packages.spriil recoveredValue24;
      com.spire.presentation.packages.sprfdl recoveredValue25 = new com.spire.presentation.packages.sprfdl((switch (0) { default -> {
         recoveredValue16 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u2589_();
         recoveredValue17 = recoveredValue14.length;
         joinrecoveredValue18: {
if (recoveredValue17 >= 32) {
         recoveredValue23 = (int)(256);
         break joinrecoveredValue18;
      } else {
         int recoveredValue20 = recoveredValue14.length;
         int recoveredValue21 = (recoveredValue20 * 8);
         recoveredValue23 = (int)(recoveredValue21);
         break joinrecoveredValue18;
      }
      }
         recoveredValue24 = com.spire.presentation.packages.sprlrk.spr_u251C__u2446_((boolean)(arg0));
         yield (java.lang.String)(recoveredValue16);
      } }), (int)(recoveredValue23), (java.lang.Object)(arg1), (com.spire.presentation.packages.spriil)(recoveredValue24));
      com.spire.presentation.packages.sprybl.spr_u322C__u20DD__u246B_((com.spire.presentation.packages.sprxq)(recoveredValue25));
      return;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2501__u2022_/* $VF was: spr━• */(this.spr_u2026_);
   }

   @Override
   public byte spr_u2536_/* $VF was: spr┶ */(byte i) {
      if (this.spr_u2018_ == 0) {
         this.spr_u2156__uFE3B_/* $VF was: spr⅖︻ */();
         this.spr_u203C_ = sprpxe.spr_u258B__u201D_/* $VF was: spr▋” */(this.spr_u201D_);
      }

      byte b0 = (byte)(this.spr_u203C_[this.spr_u2018_] ^ i);
      this.spr_u2018_ = this.spr_u2018_ + 1 & 1023;
      return b0;
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      if (!this.spr_u2031_) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, this.spr_u2589_/* $VF was: spr▉ */())
               .append(sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("A:\u000e A=\u000f=\u0015=\u00008\b'\u00040"))
               .toString()
         );
      }

      if (i + j > abyte.length) {
         throw new sprddl(sprcye.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c2\u0005)\u0001|\u0017)\u0013:\u0010.U(\u001a3U/\u001d3\u0007("));
      }

      if (k + j > abyte1.length) {
         throw new sprwjl(sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u0014 \u0011!\u0015t\u0003!\u00072\u0004&A \u000e;A'\t;\u0013 "));
      }

      int l;
      for (int i1 = l = 0; i1 < j; i1 = l) {
         if (this.spr_u2018_ == 0) {
            this.spr_u2156__uFE3B_/* $VF was: spr⅖︻ */();
            this.spr_u203C_ = sprpxe.spr_u258B__u201D_/* $VF was: spr▋” */(this.spr_u201D_);
         }

         abyte1[l + k] = (byte)(this.spr_u203C_[this.spr_u2018_] ^ abyte[l + i]);
         int j1 = this.spr_u2018_ + 1;
         l++;
         this.spr_u2018_ = j1 & 1023;
      }

      return j;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprcye.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015&\u001d4\u001f");
   }

   public sprlvk() {
      this.spr_u2019_ = 256;
      this.spr_u201C_ = null;
      this.spr_u201D_ = null;
      this.spr_u00B6_ = 0;
      this.spr_u00AE_ = 0;
      this.spr_u00A9_ = 0;
      this.spr_u2018_ = 0;
      byte[] abyte = new byte[1024];
      boolean flag = true;
      this.spr_u203C_ = abyte;
      this.spr_u2026_ = null;
      this.spr_u2031_ = false;
   }

   private /* synthetic */ void spr_u2501__u2022_(byte[] arg0) {
        int n;
        this.spr_u2026_ = arg0;
        if (this.spr_u201C_ == null) {
            this.spr_u201C_ = new int[256];
        }
        if (this.spr_u201D_ == null) {
            this.spr_u201D_ = new int[256];
        }
        int n2 = n = 0;
        while (n2 < 256) {
            sprlvk sprlvk2 = this;
            int n3 = n++;
            sprlvk2.spr_u201D_[n3] = 0;
            sprlvk2.spr_u201C_[n3] = 0;
            n2 = n;
        }
        sprlvk sprlvk3 = this;
        sprlvk3.spr_u00A9_ = 0;
        sprlvk3.spr_u00AE_ = 0;
        sprlvk3.spr_u00B6_ = 0;
        this.spr_u2018_ = 0;
        byte[] byArray = new byte[arg0.length + (arg0.length & 3)];
        System.arraycopy(arg0, 0, byArray, 0, arg0.length);
        int n4 = n = 0;
        while (n4 < byArray.length) {
            int n5 = n >>> 2;
            int n6 = sprpxe.spr_u2503__u201D_((byte[])byArray, (int)n);
            this.spr_u201D_[n5] = n6;
            n4 = n += 4;
        }
        int[] nArray = new int[8];
        int n7 = n = 0;
        while (n7 < 8) {
            nArray[n++] = -1640531527;
            n7 = n;
        }
        int n8 = n = 0;
        while (n8 < 4) {
            this.spr_u00B6__uFE3C_(nArray);
            n8 = ++n;
        }
        int n9 = n = 0;
        while (n9 < 2) {
            int n10;
            int n11 = n10 = 0;
            while (n11 < 256) {
                int n12;
                int n13 = n12 = 0;
                while (n13 < 8) {
                    int n14 = n12;
                    nArray[n14] = nArray[n14] + (n < 1 ? this.spr_u201D_[n10 + n12] : this.spr_u201C_[n10 + n12]);
                    n13 = ++n12;
                }
                this.spr_u00B6__uFE3C_(nArray);
                int n15 = n12 = 0;
                while (n15 < 8) {
                    int n16 = n10 + n12;
                    int n17 = nArray[n12];
                    this.spr_u201C_[n16] = n17;
                    n15 = ++n12;
                }
                n11 = n10 += 8;
            }
            n9 = ++n;
        }
        this.spr_u2156__uFE3B_();
        this.spr_u2031_ = true;
    }

   private void spr_u2156__uFE3B_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u00AE_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u00A9_;
      int recoveredValue2 = (recoveredValue1 + 1);
      ((com.spire.presentation.packages.sprlvk)(this)).spr_u00A9_ = recoveredValue2;
      int recoveredValue3 = (recoveredValue0 + recoveredValue2);
      ((com.spire.presentation.packages.sprlvk)(this)).spr_u00AE_ = recoveredValue3;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= 256) {
            return;
         } else {
            int[] recoveredValue8 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201C_;
            int recoveredValue9 = recoveredValue8[recoveredValue5];
            int recoveredValue10 = recoveredValue9;
            int recoveredValue11 = (recoveredValue5 & 3);
            switch (recoveredValue11) {
               case 0: {
               com.spire.presentation.packages.sprlvk recoveredValue12 = (com.spire.presentation.packages.sprlvk)(this);
               looprecoveredValue13: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprlvk recoveredValue14 = (com.spire.presentation.packages.sprlvk)(recoveredValue12);
                     recoveredValue12 = recoveredValue14;
                     continue looprecoveredValue13;
                  } else {
                     int recoveredValue15 = ((com.spire.presentation.packages.sprlvk)(recoveredValue12)).spr_u00B6_;
                     int recoveredValue16 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u00B6_;
                     int recoveredValue17 = (recoveredValue16 << 13);
                     int recoveredValue18 = (recoveredValue15 ^ recoveredValue17);
                     ((com.spire.presentation.packages.sprlvk)(recoveredValue12)).spr_u00B6_ = recoveredValue18;
                     int recoveredValue19 = ((com.spire.presentation.packages.sprlvk)(recoveredValue12)).spr_u00B6_;
                     int[] recoveredValue20 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201C_;
                     int recoveredValue21 = (recoveredValue5 + 128);
                     int recoveredValue22 = (recoveredValue21 & 255);
                     int recoveredValue23 = recoveredValue20[recoveredValue22];
                     int recoveredValue24 = (recoveredValue19 + recoveredValue23);
                     ((com.spire.presentation.packages.sprlvk)(recoveredValue12)).spr_u00B6_ = recoveredValue24;
                     int[] recoveredValue25 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201C_;
                     int[] recoveredValue26 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201C_;
                     int recoveredValue27 = (recoveredValue10 >>> 2);
                     int recoveredValue28 = (recoveredValue27 & 255);
                     int recoveredValue29 = recoveredValue26[recoveredValue28];
                     int recoveredValue30 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u00B6_;
                     int recoveredValue31 = (recoveredValue29 + recoveredValue30);
                     int recoveredValue32 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u00AE_;
                     int recoveredValue33 = (recoveredValue31 + recoveredValue32);
                     int recoveredValue34 = recoveredValue33;
                     recoveredValue25[recoveredValue5] = recoveredValue33;
                     int[] recoveredValue35 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201D_;
                     int[] recoveredValue36 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201C_;
                     int recoveredValue37 = (recoveredValue34 >>> 10);
                     int recoveredValue38 = (recoveredValue37 & 255);
                     int recoveredValue39 = recoveredValue36[recoveredValue38];
                     int recoveredValue40 = (recoveredValue39 + recoveredValue10);
                     ((com.spire.presentation.packages.sprlvk)(this)).spr_u00AE_ = recoveredValue40;
                     int recoveredValue41 = recoveredValue5 + (1);
                     recoveredValue35[recoveredValue5] = recoveredValue40;
                     int recoveredValue42 = (int)(recoveredValue41);
                     int recoveredValue43 = (int)(recoveredValue41);
                     recoveredValue5 = recoveredValue42;
                     recoveredValue6 = recoveredValue43;
                     continue looprecoveredValue7;
                  }
               }
               }
               case 1: {
               int recoveredValue44 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u00B6_;
               int recoveredValue45 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u00B6_;
               int recoveredValue46 = (recoveredValue45 >>> 6);
               int recoveredValue47 = (recoveredValue44 ^ recoveredValue46);
               ((com.spire.presentation.packages.sprlvk)(this)).spr_u00B6_ = recoveredValue47;
               int recoveredValue48 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u00B6_;
               int[] recoveredValue49 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201C_;
               int recoveredValue50 = (recoveredValue5 + 128);
               int recoveredValue51 = (recoveredValue50 & 255);
               int recoveredValue52 = recoveredValue49[recoveredValue51];
               int recoveredValue53 = (recoveredValue48 + recoveredValue52);
               ((com.spire.presentation.packages.sprlvk)(this)).spr_u00B6_ = recoveredValue53;
               int[] recoveredValue54 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201C_;
               int[] recoveredValue55 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201C_;
               int recoveredValue56 = (recoveredValue10 >>> 2);
               int recoveredValue57 = (recoveredValue56 & 255);
               int recoveredValue58 = recoveredValue55[recoveredValue57];
               int recoveredValue59 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u00B6_;
               int recoveredValue60 = (recoveredValue58 + recoveredValue59);
               int recoveredValue61 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u00AE_;
               int recoveredValue62 = (recoveredValue60 + recoveredValue61);
               int recoveredValue63 = recoveredValue62;
               recoveredValue54[recoveredValue5] = recoveredValue62;
               int[] recoveredValue64 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201D_;
               int[] recoveredValue65 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201C_;
               int recoveredValue66 = (recoveredValue63 >>> 10);
               int recoveredValue67 = (recoveredValue66 & 255);
               int recoveredValue68 = recoveredValue65[recoveredValue67];
               int recoveredValue69 = (recoveredValue68 + recoveredValue10);
               ((com.spire.presentation.packages.sprlvk)(this)).spr_u00AE_ = recoveredValue69;
               int recoveredValue70 = recoveredValue5 + (1);
               recoveredValue64[recoveredValue5] = recoveredValue69;
               int recoveredValue71 = (int)(recoveredValue70);
               int recoveredValue72 = (int)(recoveredValue70);
               recoveredValue5 = recoveredValue71;
               recoveredValue6 = recoveredValue72;
               continue looprecoveredValue7;
               }
               case 2: {
               int recoveredValue73 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u00B6_;
               int recoveredValue74 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u00B6_;
               int recoveredValue75 = (recoveredValue74 << 2);
               int recoveredValue76 = (recoveredValue73 ^ recoveredValue75);
               ((com.spire.presentation.packages.sprlvk)(this)).spr_u00B6_ = recoveredValue76;
               int recoveredValue77 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u00B6_;
               int[] recoveredValue78 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201C_;
               int recoveredValue79 = (recoveredValue5 + 128);
               int recoveredValue80 = (recoveredValue79 & 255);
               int recoveredValue81 = recoveredValue78[recoveredValue80];
               int recoveredValue82 = (recoveredValue77 + recoveredValue81);
               ((com.spire.presentation.packages.sprlvk)(this)).spr_u00B6_ = recoveredValue82;
               int[] recoveredValue83 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201C_;
               int[] recoveredValue84 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201C_;
               int recoveredValue85 = (recoveredValue10 >>> 2);
               int recoveredValue86 = (recoveredValue85 & 255);
               int recoveredValue87 = recoveredValue84[recoveredValue86];
               int recoveredValue88 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u00B6_;
               int recoveredValue89 = (recoveredValue87 + recoveredValue88);
               int recoveredValue90 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u00AE_;
               int recoveredValue91 = (recoveredValue89 + recoveredValue90);
               int recoveredValue92 = recoveredValue91;
               recoveredValue83[recoveredValue5] = recoveredValue91;
               int[] recoveredValue93 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201D_;
               int[] recoveredValue94 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201C_;
               int recoveredValue95 = (recoveredValue92 >>> 10);
               int recoveredValue96 = (recoveredValue95 & 255);
               int recoveredValue97 = recoveredValue94[recoveredValue96];
               int recoveredValue98 = (recoveredValue97 + recoveredValue10);
               ((com.spire.presentation.packages.sprlvk)(this)).spr_u00AE_ = recoveredValue98;
               int recoveredValue99 = recoveredValue5 + (1);
               recoveredValue93[recoveredValue5] = recoveredValue98;
               int recoveredValue100 = (int)(recoveredValue99);
               int recoveredValue101 = (int)(recoveredValue99);
               recoveredValue5 = recoveredValue100;
               recoveredValue6 = recoveredValue101;
               continue looprecoveredValue7;
               }
               case 3: {
               int recoveredValue102 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u00B6_;
               int recoveredValue103 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u00B6_;
               int recoveredValue104 = (recoveredValue103 >>> 16);
               int recoveredValue105 = (recoveredValue102 ^ recoveredValue104);
               ((com.spire.presentation.packages.sprlvk)(this)).spr_u00B6_ = recoveredValue105;
               int recoveredValue106 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u00B6_;
               int[] recoveredValue107 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201C_;
               int recoveredValue108 = (recoveredValue5 + 128);
               int recoveredValue109 = (recoveredValue108 & 255);
               int recoveredValue110 = recoveredValue107[recoveredValue109];
               int recoveredValue111 = (recoveredValue106 + recoveredValue110);
               ((com.spire.presentation.packages.sprlvk)(this)).spr_u00B6_ = recoveredValue111;
               int[] recoveredValue112 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201C_;
               int[] recoveredValue113 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201C_;
               int recoveredValue114 = (recoveredValue10 >>> 2);
               int recoveredValue115 = (recoveredValue114 & 255);
               int recoveredValue116 = recoveredValue113[recoveredValue115];
               int recoveredValue117 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u00B6_;
               int recoveredValue118 = (recoveredValue116 + recoveredValue117);
               int recoveredValue119 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u00AE_;
               int recoveredValue120 = (recoveredValue118 + recoveredValue119);
               int recoveredValue121 = recoveredValue120;
               recoveredValue112[recoveredValue5] = recoveredValue120;
               int[] recoveredValue122 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201D_;
               int[] recoveredValue123 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201C_;
               int recoveredValue124 = (recoveredValue121 >>> 10);
               int recoveredValue125 = (recoveredValue124 & 255);
               int recoveredValue126 = recoveredValue123[recoveredValue125];
               int recoveredValue127 = (recoveredValue126 + recoveredValue10);
               ((com.spire.presentation.packages.sprlvk)(this)).spr_u00AE_ = recoveredValue127;
               int recoveredValue128 = recoveredValue5 + (1);
               recoveredValue122[recoveredValue5] = recoveredValue127;
               int recoveredValue129 = (int)(recoveredValue128);
               int recoveredValue130 = (int)(recoveredValue128);
               recoveredValue5 = recoveredValue129;
               recoveredValue6 = recoveredValue130;
               continue looprecoveredValue7;
               }
               default: {
               int recoveredValue131 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u00B6_;
               int[] recoveredValue132 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201C_;
               int recoveredValue133 = (recoveredValue5 + 128);
               int recoveredValue134 = (recoveredValue133 & 255);
               int recoveredValue135 = recoveredValue132[recoveredValue134];
               int recoveredValue136 = (recoveredValue131 + recoveredValue135);
               ((com.spire.presentation.packages.sprlvk)(this)).spr_u00B6_ = recoveredValue136;
               int[] recoveredValue137 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201C_;
               int[] recoveredValue138 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201C_;
               int recoveredValue139 = (recoveredValue10 >>> 2);
               int recoveredValue140 = (recoveredValue139 & 255);
               int recoveredValue141 = recoveredValue138[recoveredValue140];
               int recoveredValue142 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u00B6_;
               int recoveredValue143 = (recoveredValue141 + recoveredValue142);
               int recoveredValue144 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u00AE_;
               int recoveredValue145 = (recoveredValue143 + recoveredValue144);
               int recoveredValue146 = recoveredValue145;
               recoveredValue137[recoveredValue5] = recoveredValue145;
               int[] recoveredValue147 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201D_;
               int[] recoveredValue148 = ((com.spire.presentation.packages.sprlvk)(this)).spr_u201C_;
               int recoveredValue149 = (recoveredValue146 >>> 10);
               int recoveredValue150 = (recoveredValue149 & 255);
               int recoveredValue151 = recoveredValue148[recoveredValue150];
               int recoveredValue152 = (recoveredValue151 + recoveredValue10);
               ((com.spire.presentation.packages.sprlvk)(this)).spr_u00AE_ = recoveredValue152;
               int recoveredValue153 = recoveredValue5 + (1);
               recoveredValue147[recoveredValue5] = recoveredValue152;
               int recoveredValue154 = (int)(recoveredValue153);
               int recoveredValue155 = (int)(recoveredValue153);
               recoveredValue5 = recoveredValue154;
               recoveredValue6 = recoveredValue155;
               continue looprecoveredValue7;
               }
            }
         }
      }
   }


   private void spr_u00B6__uFE3C_(int[] arg0) {
      int recoveredValue0 = arg0[0];
      int recoveredValue1 = arg0[1];
      int recoveredValue2 = (recoveredValue1 << 11);
      int recoveredValue3 = (recoveredValue0 ^ recoveredValue2);
      arg0[0] = recoveredValue3;
      int recoveredValue5 = arg0[3];
      int recoveredValue6 = arg0[0];
      int recoveredValue7 = (recoveredValue5 + recoveredValue6);
      arg0[3] = recoveredValue7;
      int recoveredValue9 = arg0[1];
      int recoveredValue10 = arg0[2];
      int recoveredValue11 = (recoveredValue9 + recoveredValue10);
      arg0[1] = recoveredValue11;
      int recoveredValue13 = arg0[1];
      int recoveredValue14 = arg0[2];
      int recoveredValue15 = (recoveredValue14 >>> 2);
      int recoveredValue16 = (recoveredValue13 ^ recoveredValue15);
      arg0[1] = recoveredValue16;
      int recoveredValue18 = arg0[4];
      int recoveredValue19 = arg0[1];
      int recoveredValue20 = (recoveredValue18 + recoveredValue19);
      arg0[4] = recoveredValue20;
      int recoveredValue22 = arg0[2];
      int recoveredValue23 = arg0[3];
      int recoveredValue24 = (recoveredValue22 + recoveredValue23);
      arg0[2] = recoveredValue24;
      int recoveredValue26 = arg0[2];
      int recoveredValue27 = arg0[3];
      int recoveredValue28 = (recoveredValue27 << 8);
      int recoveredValue29 = (recoveredValue26 ^ recoveredValue28);
      arg0[2] = recoveredValue29;
      int recoveredValue31 = arg0[5];
      int recoveredValue32 = arg0[2];
      int recoveredValue33 = (recoveredValue31 + recoveredValue32);
      arg0[5] = recoveredValue33;
      int recoveredValue35 = arg0[3];
      int recoveredValue36 = arg0[4];
      int recoveredValue37 = (recoveredValue35 + recoveredValue36);
      arg0[3] = recoveredValue37;
      int recoveredValue39 = arg0[3];
      int recoveredValue40 = arg0[4];
      int recoveredValue41 = (recoveredValue40 >>> 16);
      int recoveredValue42 = (recoveredValue39 ^ recoveredValue41);
      arg0[3] = recoveredValue42;
      int recoveredValue44 = arg0[6];
      int recoveredValue45 = arg0[3];
      int recoveredValue46 = (recoveredValue44 + recoveredValue45);
      arg0[6] = recoveredValue46;
      int recoveredValue48 = arg0[4];
      int recoveredValue49 = arg0[5];
      int recoveredValue50 = (recoveredValue48 + recoveredValue49);
      arg0[4] = recoveredValue50;
      int recoveredValue52 = arg0[4];
      int recoveredValue53 = arg0[5];
      int recoveredValue54 = (recoveredValue53 << 10);
      int recoveredValue55 = (recoveredValue52 ^ recoveredValue54);
      arg0[4] = recoveredValue55;
      int recoveredValue57 = arg0[7];
      int recoveredValue58 = arg0[4];
      int recoveredValue59 = (recoveredValue57 + recoveredValue58);
      arg0[7] = recoveredValue59;
      int recoveredValue61 = arg0[5];
      int recoveredValue62 = arg0[6];
      int recoveredValue63 = (recoveredValue61 + recoveredValue62);
      arg0[5] = recoveredValue63;
      int recoveredValue65 = arg0[5];
      int recoveredValue66 = arg0[6];
      int recoveredValue67 = (recoveredValue66 >>> 4);
      int recoveredValue68 = (recoveredValue65 ^ recoveredValue67);
      arg0[5] = recoveredValue68;
      int recoveredValue70 = arg0[0];
      int recoveredValue71 = arg0[5];
      int recoveredValue72 = (recoveredValue70 + recoveredValue71);
      arg0[0] = recoveredValue72;
      int recoveredValue74 = arg0[6];
      int recoveredValue75 = arg0[7];
      int recoveredValue76 = (recoveredValue74 + recoveredValue75);
      arg0[6] = recoveredValue76;
      int recoveredValue78 = arg0[6];
      int recoveredValue79 = arg0[7];
      int recoveredValue80 = (recoveredValue79 << 8);
      int recoveredValue81 = (recoveredValue78 ^ recoveredValue80);
      arg0[6] = recoveredValue81;
      int recoveredValue83 = arg0[1];
      int recoveredValue84 = arg0[6];
      int recoveredValue85 = (recoveredValue83 + recoveredValue84);
      arg0[1] = recoveredValue85;
      int recoveredValue87 = arg0[7];
      int recoveredValue88 = arg0[0];
      int recoveredValue89 = (recoveredValue87 + recoveredValue88);
      arg0[7] = recoveredValue89;
      int recoveredValue91 = arg0[7];
      int recoveredValue92 = arg0[0];
      int recoveredValue93 = (recoveredValue92 >>> 9);
      int recoveredValue94 = (recoveredValue91 ^ recoveredValue93);
      arg0[7] = recoveredValue94;
      int recoveredValue96 = arg0[2];
      int recoveredValue97 = arg0[7];
      int recoveredValue98 = (recoveredValue96 + recoveredValue97);
      arg0[2] = recoveredValue98;
      int recoveredValue100 = arg0[0];
      int recoveredValue101 = arg0[1];
      int recoveredValue102 = (recoveredValue100 + recoveredValue101);
      arg0[0] = recoveredValue102;
      return;
   }
}
