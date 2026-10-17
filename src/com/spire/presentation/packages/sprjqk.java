package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprbzk;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprdsh;
import com.spire.presentation.packages.spreqk;
import com.spire.presentation.packages.sprfq;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprswk;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprtxk;
import com.spire.presentation.packages.spruci;
import com.spire.presentation.packages.sprull;
import com.spire.presentation.packages.sprwjl;
public class sprjqk implements sprfq {
   private byte[] spr_u00A9_;
   private int spr_u2019_;
   private sprbj spr_u00B6_;
   private sprbzk spr_u201C_;
   private int spr_u2018_;
   private byte[] spr_u2020_;
   private sprmr spr_u2026_;
   private sprbzk spr_u203C_ = new sprbzk();
   private byte[] spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      int j = i + this.spr_u201C_.size();
      if (this.spr_u2031_) {
         return j + this.spr_u2019_;
      } else {
         return j < this.spr_u2019_ ? 0 : j - this.spr_u2019_;
      }
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u2026_.spr_u2589_/* $VF was: spr▉ */()).append(spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("yE\u0015K")).toString();
   }

   public int spr_u232B__uFE3C_/* $VF was: spr⌫︼ */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws IllegalStateException, sprull, sprddl {
      if (this.spr_u00B6_ == null) {
         throw new IllegalStateException(sprdsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u0002na@(S)F3\u00034M(W(B-J;F%\r"));
      }

      int l = this.spr_u00A9_.length;
      int i1;
      if ((i1 = 15 - l) < 4) {
         int j1 = 1 << 8 * i1;
         if (j >= j1) {
            throw new IllegalStateException(spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\u0015Kvv7e=c\"&\"i9&:g$a3&0i$&5n9o5cvi0&'("));
         }
      }

      byte[] abyte9 = new byte[this.spr_u2018_];
      boolean flag1 = true;
      byte[] abyte3 = abyte9;
      abyte9[0] = (byte)(i1 - 1 & 7);
      System.arraycopy(this.spr_u00A9_, 0, abyte3, 1, this.spr_u00A9_.length);
      sprswk sprswk = new sprswk(this.spr_u2026_);
      sprswk.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(this.spr_u2031_, new sprkpk(this.spr_u00B6_, abyte3));
      int l1 = i;
      int i2 = k;
      if (this.spr_u2031_) {
         int k2 = j + this.spr_u2019_;
         if (abyte1.length < k2 + k) {
            throw new sprwjl(sprdsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eV5S4WaA4E'F3\u00035L.\u00032K.Q5\r"));
         }

         this.spr_u252E__uFE3C_/* $VF was: spr┮︼ */(abyte, i, j, this.spr_u2020_);
         abyte9 = new byte[this.spr_u2018_];
         flag1 = true;
         byte[] abyte5 = abyte9;
         sprswk.spr_u2543_/* $VF was: spr╃ */(this.spr_u2020_, 0, abyte5, 0);

         for (int i3 = l1; i3 < i + j - this.spr_u2018_; i3 = l1) {
            sprswk.spr_u2543_/* $VF was: spr╃ */(abyte, l1, abyte1, i2);
            i2 += this.spr_u2018_;
            l1 += this.spr_u2018_;
         }

         byte[] abyte7 = new byte[this.spr_u2018_];
         boolean flag = true;
         byte[] abyte6 = abyte7;
         System.arraycopy(abyte, l1, abyte6, 0, j + i - l1);
         sprswk.spr_u2543_/* $VF was: spr╃ */(abyte6, 0, abyte6, 0);
         System.arraycopy(abyte6, 0, abyte1, i2, j + i - l1);
         System.arraycopy(abyte5, 0, abyte1, k + j, this.spr_u2019_);
         return k2;
      } else {
         if (j < this.spr_u2019_) {
            throw new sprull(spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("2g\"gvr9ivu>i$r"));
         }

         int k1 = j - this.spr_u2019_;
         if (abyte1.length < k1 + k) {
            throw new sprwjl(sprdsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eV5S4WaA4E'F3\u00035L.\u00032K.Q5\r"));
         }

         System.arraycopy(abyte, i + k1, this.spr_u2020_, 0, this.spr_u2019_);
         sprswk.spr_u2543_/* $VF was: spr╃ */(this.spr_u2020_, 0, this.spr_u2020_, 0);
         int j2 = this.spr_u2019_;

         for (int j3 = j2; j3 != this.spr_u2020_.length; j3 = j2) {
            this.spr_u2020_[j2++] = 0;
         }

         for (int l2 = l1; l2 < i + k1 - this.spr_u2018_; l2 = l1) {
            sprswk.spr_u2543_/* $VF was: spr╃ */(abyte, l1, abyte1, i2);
            i2 += this.spr_u2018_;
            l1 += this.spr_u2018_;
         }

         abyte9 = new byte[this.spr_u2018_];
         flag1 = true;
         byte[] abyte4 = abyte9;
         System.arraycopy(abyte, l1, abyte4, 0, k1 - (l1 - i));
         sprswk.spr_u2543_/* $VF was: spr╃ */(abyte4, 0, abyte4, 0);
         System.arraycopy(abyte4, 0, abyte1, i2, k1 - (l1 - i));
         byte[] abyte8 = new byte[this.spr_u2018_];
         boolean flag2 = true;
         byte[] abyte2 = abyte8;
         this.spr_u252E__uFE3C_/* $VF was: spr┮︼ */(abyte1, k, k1, abyte2);
         if (!sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(this.spr_u2020_, abyte2)) {
            throw new sprull(spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("k7eve>c5mvo8&\u0015E\u001b&0g?j3b"));
         } else {
            return k1;
         }
      }
   }

   @Override
   public void spr_u2555_/* $VF was: spr╕ */(byte i) {
      this.spr_u203C_.write(i);
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      byte[] abyte1 = new byte[this.spr_u2019_];
      boolean flag = true;
      byte[] abyte = abyte1;
      System.arraycopy(this.spr_u2020_, 0, abyte, 0, abyte.length);
      return abyte;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws IllegalStateException, sprull {
      int j = this.spr_u232B__uFE3C_/* $VF was: spr⌫︼ */(this.spr_u201C_.spr_u2157__uFE3B_/* $VF was: spr⅗︻ */(), 0, this.spr_u201C_.size(), abyte, i);
      this.spr_u2504_/* $VF was: spr┄ */();
      return j;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2026_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.reset();
      this.spr_u201C_.reset();
   }

   @Override
   public void spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(byte[] abyte, int i, int j) {
      this.spr_u203C_.write(abyte, i, j);
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      return 0;
   }

   public static sprfq spr_u253E__u2447_/* $VF was: spr┾⑇ */(sprmr sprmr) {
      return new sprjqk(sprmr);
   }

   public sprjqk(sprmr sprmr) {
      this.spr_u201C_ = new sprbzk();
      this.spr_u2026_ = sprmr;
      this.spr_u2018_ = sprmr.spr_u257C_/* $VF was: spr╼ */();
      byte[] abyte = new byte[this.spr_u2018_];
      boolean flag = true;
      this.spr_u2020_ = abyte;
      if (this.spr_u2018_ != 16) {
         throw new IllegalArgumentException(spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("5o&n3tvt3w#o$c2&!o\"nvgvd:i5mvu?|3&9`v7`("));
      }
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprddl, IllegalStateException {
      this.spr_u201C_.write(i);
      return 0;
   }

   @Override
   public sprmr spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u2026_;
   }

   public byte[] spr_u2554__uFE3B_/* $VF was: spr╔︻ */(byte[] abyte, int i, int j) throws IllegalStateException, sprull {
      byte[] abyte1;
      sprjqk sprjqk;
      if (this.spr_u2031_) {
         byte[] abyte3 = new byte[j + this.spr_u2019_];
         boolean flag1 = true;
         abyte1 = abyte3;
         sprjqk = this;
      } else {
         if (j < this.spr_u2019_) {
            throw new sprull(sprdsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("%B5BaW.LaP)L3W"));
         }

         byte[] abyte2 = new byte[j - this.spr_u2019_];
         boolean flag = true;
         abyte1 = abyte2;
         sprjqk = this;
      }

      sprjqk.spr_u232B__uFE3C_/* $VF was: spr⌫︼ */(abyte, i, j, abyte1, 0);
      return abyte1;
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprddl, IllegalStateException {
      if (abyte.length < i + j) {
         throw new sprddl(spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fh&s\"&4s0`3tvr9ivu>i$r"));
      }

      this.spr_u201C_.write(abyte, i, j);
      return 0;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_(boolean arg0, com.spire.presentation.packages.sprbj arg1) throws java.lang.IllegalArgumentException {
      ((com.spire.presentation.packages.sprjqk)(this)).spr_u2031_ = arg0;
      boolean recoveredValue0 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprtxk);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         boolean recoveredValue1 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprkpk);
         if ((recoveredValue1 ? 1 : 0) == 0) {
            java.lang.IllegalArgumentException recoveredValue12 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprdsh.spr_u2156__u201C_((java.lang.String)(("(M7B-J%\u00031B3B,F5F3PaS P2F%\u00035La`\u0002n{\u0003"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg1)).getClass()))).getName())))))).toString())));
            throw recoveredValue12;
         } else {
            com.spire.presentation.packages.sprkpk recoveredValue13 = (com.spire.presentation.packages.sprkpk)((java.lang.Object)(arg1));
            com.spire.presentation.packages.sprkpk recoveredValue14 = recoveredValue13;
            byte[] recoveredValue15 = ((com.spire.presentation.packages.sprkpk)(recoveredValue14)).spr_u252A_();
            ((com.spire.presentation.packages.sprjqk)(this)).spr_u00A9_ = recoveredValue15;
            ((com.spire.presentation.packages.sprjqk)(this)).spr_u201D_ = null;
            int recoveredValue16 = this.spr_u21C6__u2449_((boolean)(arg0), (int)(64));
            ((com.spire.presentation.packages.sprjqk)(this)).spr_u2019_ = recoveredValue16;
            com.spire.presentation.packages.sprbj recoveredValue17 = ((com.spire.presentation.packages.sprkpk)(recoveredValue13)).spr_u25D1_();
            com.spire.presentation.packages.sprbj recoveredValue18 = recoveredValue17;
            if (recoveredValue17 == null) {
               byte[] recoveredValue19 = ((com.spire.presentation.packages.sprjqk)(this)).spr_u00A9_;
               if (recoveredValue19 == null) {
                  java.lang.IllegalArgumentException recoveredValue23 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spruci.spr_u2156__u201C_((java.lang.String)(("8i8e3&;s%rvn7p3&:c8a\"nv`$i;&a&\"iv7e&9e\"c\"u"))))));
                  throw recoveredValue23;
               } else {
                  byte[] recoveredValue24 = ((com.spire.presentation.packages.sprjqk)(this)).spr_u00A9_;
                  int recoveredValue25 = recoveredValue24.length;
                  if (recoveredValue25 < 7) {
                     java.lang.IllegalArgumentException recoveredValue29 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spruci.spr_u2156__u201C_((java.lang.String)(("8i8e3&;s%rvn7p3&:c8a\"nv`$i;&a&\"iv7e&9e\"c\"u"))))));
                     throw recoveredValue29;
                  } else {
                     byte[] recoveredValue30 = ((com.spire.presentation.packages.sprjqk)(this)).spr_u00A9_;
                     int recoveredValue31 = recoveredValue30.length;
                     if (!(recoveredValue31 <= 13)) {
                        java.lang.IllegalArgumentException recoveredValue35 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spruci.spr_u2156__u201C_((java.lang.String)(("8i8e3&;s%rvn7p3&:c8a\"nv`$i;&a&\"iv7e&9e\"c\"u"))))));
                        throw recoveredValue35;
                     }
                     ((com.spire.presentation.packages.sprjqk)(this)).spr_u2504_();
                     return;
                  }
               }
            } else {
               ((com.spire.presentation.packages.sprjqk)(this)).spr_u00B6_ = recoveredValue18;
               byte[] recoveredValue36 = ((com.spire.presentation.packages.sprjqk)(this)).spr_u00A9_;
               if (recoveredValue36 == null) {
                  java.lang.IllegalArgumentException recoveredValue40 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spruci.spr_u2156__u201C_((java.lang.String)(("8i8e3&;s%rvn7p3&:c8a\"nv`$i;&a&\"iv7e&9e\"c\"u"))))));
                  throw recoveredValue40;
               } else {
                  byte[] recoveredValue41 = ((com.spire.presentation.packages.sprjqk)(this)).spr_u00A9_;
                  int recoveredValue42 = recoveredValue41.length;
                  if (recoveredValue42 < 7) {
                     java.lang.IllegalArgumentException recoveredValue46 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spruci.spr_u2156__u201C_((java.lang.String)(("8i8e3&;s%rvn7p3&:c8a\"nv`$i;&a&\"iv7e&9e\"c\"u"))))));
                     throw recoveredValue46;
                  } else {
                     byte[] recoveredValue47 = ((com.spire.presentation.packages.sprjqk)(this)).spr_u00A9_;
                     int recoveredValue48 = recoveredValue47.length;
                     if (!(recoveredValue48 <= 13)) {
                        java.lang.IllegalArgumentException recoveredValue52 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spruci.spr_u2156__u201C_((java.lang.String)(("8i8e3&;s%rvn7p3&:c8a\"nv`$i;&a&\"iv7e&9e\"c\"u"))))));
                        throw recoveredValue52;
                     }
                     ((com.spire.presentation.packages.sprjqk)(this)).spr_u2504_();
                     return;
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprtxk recoveredValue53 = (com.spire.presentation.packages.sprtxk)((java.lang.Object)(arg1));
         com.spire.presentation.packages.sprtxk recoveredValue54 = recoveredValue53;
         byte[] recoveredValue55 = ((com.spire.presentation.packages.sprtxk)(recoveredValue54)).spr_u2587__u2013_();
         ((com.spire.presentation.packages.sprjqk)(this)).spr_u00A9_ = recoveredValue55;
         byte[] recoveredValue56 = ((com.spire.presentation.packages.sprtxk)(recoveredValue54)).spr_u232C__uFE3C_();
         ((com.spire.presentation.packages.sprjqk)(this)).spr_u201D_ = recoveredValue56;
         int recoveredValue57 = ((com.spire.presentation.packages.sprtxk)(recoveredValue54)).spr_u2542__uFEFF__u2014_();
         int recoveredValue58 = this.spr_u21C6__u2449_((boolean)(arg0), (int)(recoveredValue57));
         ((com.spire.presentation.packages.sprjqk)(this)).spr_u2019_ = recoveredValue58;
         com.spire.presentation.packages.sprtpk recoveredValue59 = ((com.spire.presentation.packages.sprtxk)(recoveredValue53)).spr_u2447_();
         com.spire.presentation.packages.sprtpk recoveredValue60 = recoveredValue59;
         if (recoveredValue59 == null) {
            byte[] recoveredValue61 = ((com.spire.presentation.packages.sprjqk)(this)).spr_u00A9_;
            if (recoveredValue61 == null) {
               java.lang.IllegalArgumentException recoveredValue65 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spruci.spr_u2156__u201C_((java.lang.String)(("8i8e3&;s%rvn7p3&:c8a\"nv`$i;&a&\"iv7e&9e\"c\"u"))))));
               throw recoveredValue65;
            } else {
               byte[] recoveredValue66 = ((com.spire.presentation.packages.sprjqk)(this)).spr_u00A9_;
               int recoveredValue67 = recoveredValue66.length;
               if (recoveredValue67 < 7) {
                  java.lang.IllegalArgumentException recoveredValue71 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spruci.spr_u2156__u201C_((java.lang.String)(("8i8e3&;s%rvn7p3&:c8a\"nv`$i;&a&\"iv7e&9e\"c\"u"))))));
                  throw recoveredValue71;
               } else {
                  byte[] recoveredValue72 = ((com.spire.presentation.packages.sprjqk)(this)).spr_u00A9_;
                  int recoveredValue73 = recoveredValue72.length;
                  if (!(recoveredValue73 <= 13)) {
                     java.lang.IllegalArgumentException recoveredValue77 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spruci.spr_u2156__u201C_((java.lang.String)(("8i8e3&;s%rvn7p3&:c8a\"nv`$i;&a&\"iv7e&9e\"c\"u"))))));
                     throw recoveredValue77;
                  }
                  ((com.spire.presentation.packages.sprjqk)(this)).spr_u2504_();
                  return;
               }
            }
         } else {
            ((com.spire.presentation.packages.sprjqk)(this)).spr_u00B6_ = recoveredValue60;
            byte[] recoveredValue78 = ((com.spire.presentation.packages.sprjqk)(this)).spr_u00A9_;
            if (recoveredValue78 == null) {
               java.lang.IllegalArgumentException recoveredValue82 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spruci.spr_u2156__u201C_((java.lang.String)(("8i8e3&;s%rvn7p3&:c8a\"nv`$i;&a&\"iv7e&9e\"c\"u"))))));
               throw recoveredValue82;
            } else {
               byte[] recoveredValue83 = ((com.spire.presentation.packages.sprjqk)(this)).spr_u00A9_;
               int recoveredValue84 = recoveredValue83.length;
               if (recoveredValue84 < 7) {
                  java.lang.IllegalArgumentException recoveredValue88 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spruci.spr_u2156__u201C_((java.lang.String)(("8i8e3&;s%rvn7p3&:c8a\"nv`$i;&a&\"iv7e&9e\"c\"u"))))));
                  throw recoveredValue88;
               } else {
                  byte[] recoveredValue89 = ((com.spire.presentation.packages.sprjqk)(this)).spr_u00A9_;
                  int recoveredValue90 = recoveredValue89.length;
                  if (!(recoveredValue90 <= 13)) {
                     java.lang.IllegalArgumentException recoveredValue94 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spruci.spr_u2156__u201C_((java.lang.String)(("8i8e3&;s%rvn7p3&:c8a\"nv`$i;&a&\"iv7e&9e\"c\"u"))))));
                     throw recoveredValue94;
                  }
                  ((com.spire.presentation.packages.sprjqk)(this)).spr_u2504_();
                  return;
               }
            }
         }
      }
   }

   private /* synthetic */ int spr_u252E__uFE3C_(byte[] arg0, int arg1, int arg2, byte[] arg3) {
        sprjqk sprjqk2 = this;
        spreqk spreqk2 = new spreqk(sprjqk2.spr_u2026_, sprjqk2.spr_u2019_ * 8);
        spreqk2.spr_u2547__u2013_(this.spr_u00B6_);
        byte[] byArray = new byte[16];
        if (this.spr_u2520__uFE3C_()) {
            byArray[0] = (byte)(byArray[0] | 0x40);
        }
        byte[] byArray2 = byArray;
        byArray2[0] = (byte)(byArray2[0] | ((spreqk2.spr_u2542__uFEFF__u2014_() - 2) / 2 & 7) << 3);
        byArray[0] = (byte)(byArray[0] | 15 - this.spr_u00A9_.length - 1 & 7);
        System.arraycopy(this.spr_u00A9_, 0, byArray, 1, this.spr_u00A9_.length);
        int n = arg2;
        int n2 = 1;
        int n3 = n;
        while (n3 > 0) {
            byArray[byArray.length - n2] = (byte)(n & 0xFF);
            ++n2;
            n3 = n >>>= 8;
        }
        spreqk2.spr_u2449_(byArray, 0, byArray.length);
        if (this.spr_u2520__uFE3C_()) {
            int n4;
            sprjqk sprjqk3;
            int n5 = this.spr_u2587__uFE3C_();
            if (n5 < 65280) {
                sprjqk3 = this;
                spreqk spreqk3 = spreqk2;
                spreqk3.spr_u244A_((byte)(n5 >> 8));
                spreqk3.spr_u244A_((byte)n5);
                n4 = 2;
            } else {
                spreqk spreqk4 = spreqk2;
                int n6 = n5;
                spreqk spreqk5 = spreqk2;
                spreqk spreqk6 = spreqk2;
                spreqk6.spr_u244A_((byte)-1);
                spreqk6.spr_u244A_((byte)-2);
                spreqk5.spr_u244A_((byte)(n5 >> 24));
                spreqk5.spr_u244A_((byte)(n5 >> 16));
                spreqk4.spr_u244A_((byte)(n6 >> 8));
                spreqk4.spr_u244A_((byte)n6);
                n4 = 6;
                sprjqk3 = this;
            }
            if (sprjqk3.spr_u201D_ != null) {
                spreqk2.spr_u2449_(this.spr_u201D_, 0, this.spr_u201D_.length);
            }
            if (this.spr_u203C_.size() > 0) {
                spreqk2.spr_u2449_(this.spr_u203C_.spr_u2157__uFE3B_(), 0, this.spr_u203C_.size());
            }
            if ((n4 = (n4 + n5) % 16) != 0) {
                int n7;
                int n8 = n7 = n4;
                while (n8 != 16) {
                    spreqk2.spr_u244A_((byte)0);
                    n8 = ++n7;
                }
            }
        }
        spreqk2.spr_u2449_(arg0, arg1, arg2);
        return spreqk2.spr_u257E_(arg3, 0);
    }

   private /* synthetic */ int spr_u21C6__u2449_(boolean arg0, int arg1) {
        if (arg0 && (arg1 < 32 || arg1 > 128 || 0 != (arg1 & 0xF))) {
            throw new IllegalArgumentException(sprdsh.spr_u2156__u201C_((String)"W DaO$M&W)\u0003(MaL\"W$W2\u0003,V2WaA$\u0003.M$\u0003.EaXu\u000fw\u000fy\u000fp\u0013m\u0012s\u000fp\u0017m\u0012w^"));
        }
        return arg1 >>> 3;
    }

   private /* synthetic */ boolean spr_u2520__uFE3C_() {
        return this.spr_u2587__uFE3C_() > 0;
    }

   private /* synthetic */ int spr_u2587__uFE3C_() {
        return this.spr_u203C_.size() + (this.spr_u201D_ == null ? 0 : this.spr_u201D_.length);
    }
}
