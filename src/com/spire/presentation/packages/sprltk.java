package com.spire.presentation.packages;


import com.spire.presentation.packages.sprael;
import com.spire.presentation.packages.sprau;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprhrk;
import com.spire.presentation.packages.sprjxk;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sprnjo;
import com.spire.presentation.packages.sproxfa;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprtxk;
import com.spire.presentation.packages.sprull;
import com.spire.presentation.packages.sprwjl;
import com.spire.presentation.packages.sprysk;
import com.spire.presentation.packages.sprzu;
public class sprltk implements sprzu {
   private static final int spr_u2013_ = 16;
   private static final int spr_uFEFF__u2014_ = 2147483623;
   private static final int spr_u00AC_ = 8;
   private final byte[] spr_uFE3B_;
   private static final int spr_u203B_ = 2;
   private final sprysk spr_u00A7_;
   private byte[] spr_u2046_;
   private sprjxk spr_u2122_;
   private final sprysk spr_u2021_;
   private int spr_u2022_;
   private byte[] spr_u00AE_;
   private final sprmr spr_u00A9_;
   private final sprau spr_u2019_;
   private final byte[] spr_u00B6_;
   private static final byte spr_u201C_ = -128;
   private static final int spr_u2018_ = 12;
   private static final int spr_u2020_ = 1;
   private byte[] spr_u2026_;
   private static final byte spr_u203C_ = -31;
   private sprjxk spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public void spr_u2555_/* $VF was: spr╕ */(byte i) {
      this.spr_u2530__u2447_/* $VF was: spr┰⑇ */(1);
      this.spr_u2021_.spr_u258A__u2447_/* $VF was: spr▊⑇ */((byte)i);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u00A9_.spr_u2589_/* $VF was: spr▉ */()).append(sproxfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(". @*.4J1")).toString();
   }

   @Override
   public void spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(byte[] abyte, int i, int j) {
      this.spr_u2530__u2447_/* $VF was: spr┰⑇ */(j);
      spr_uFE34__u2449_/* $VF was: spr︴⑉ */(abyte, i, j, false);
      this.spr_u2021_.spr_u2122__u2447_/* $VF was: spr™⑇ */(abyte, i, j);
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprddl {
      this.spr_u2546__u2447_/* $VF was: spr╆⑇ */(1);
      if (this.spr_u2031_) {
         this.spr_u201D_.write(i);
         this.spr_u00A7_.spr_u258A__u2447_/* $VF was: spr▊⑇ */((byte)i);
      } else {
         this.spr_u2122_.write(i);
      }

      return 0;
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprddl {
      this.spr_u2546__u2447_/* $VF was: spr╆⑇ */(j);
      spr_uFE34__u2449_/* $VF was: spr︴⑉ */(abyte, i, j, false);
      if (this.spr_u2031_) {
         this.spr_u201D_.write(abyte, i, j);
         this.spr_u00A7_.spr_u2122__u2447_/* $VF was: spr™⑇ */(abyte, i, j);
      } else {
         this.spr_u2122_.write(abyte, i, j);
      }

      return 0;
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      return 0;
   }

   public sprltk(sprmr sprmr, sprau sprau) {
      byte[] abyte2 = new byte[16];
      boolean flag2 = true;
      this.spr_uFE3B_ = abyte2;
      byte[] abyte1 = new byte[16];
      boolean flag1 = true;
      this.spr_u00B6_ = abyte1;
      byte[] abyte = new byte[16];
      boolean flag = true;
      this.spr_u2026_ = abyte;
      if (sprmr.spr_u257C_/* $VF was: spr╼ */() != 16) {
         throw new IllegalArgumentException(
            sprnjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("vDEEP_\u0015_P\\@DGHQ\rBDAE\u0015L\u0015OYBVF\u0015^\\WP\rZK\u0015\u001c\u0003\u0003")
         );
      }

      this.spr_u00A9_ = sprmr;
      this.spr_u2019_ = sprau;
      this.spr_u2021_ = new sprysk(this, null);
      this.spr_u00A7_ = new sprysk(this, null);
   }

   @Override
   public sprmr spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u00A9_;
   }

   public sprltk() {
      this(sprael.spr_u258F__u2449_/* $VF was: spr▏⑉ */());
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      if (this.spr_u2031_) {
         return i + this.spr_u201D_.size() + 16;
      }

      int j;
      return (j = i + this.spr_u2122_.size()) > 16 ? j - 16 : 0;
   }

   public sprltk(sprmr sprmr) {
      this(sprmr, new sprhrk());
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      byte[] abyte = null;
      Object object = null;
      sprtpk sprtpk = null;
      byte[] abyte1;
      if (sprbj instanceof sprtxk) {
         sprtxk sprtxkx;
         sprtxk sprtxkx__local129_17 = sprtxkx = (sprtxk)sprbj;
         abyte = sprtxkx__local129_17.spr_u232C__uFE3C_/* $VF was: spr⌬︼ */();
         object = sprtxkx__local129_17.spr_u2587__u2013_/* $VF was: spr▇– */();
         sprtpk = sprtxkx__local129_17.spr_u2447_/* $VF was: spr⑇ */();
         abyte1 = (byte[])object;
      } else {
         if (!(sprbj instanceof sprkpk)) {
            throw new IllegalArgumentException(sprnjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\CCLYDQ\rELGLXHAHG^\u0015]T^FHQ\rAB\u0015jv`\u0018~|{"));
         }

         sprkpk sprkpkx;
         sprkpk sprkpkx__local140_17 = sprkpkx = (sprkpk)sprbj;
         object = sprkpkx__local140_17.spr_u252A_/* $VF was: spr┪ */();
         sprtpk = (sprtpk)sprkpkx__local140_17.spr_u25D1_/* $VF was: spr◑ */();
         abyte1 = (byte[])object;
      }

      if (abyte1 != null && ((Object[])object).length == 12) {
         if (sprtpk != null && (sprtpk.spr_u2513__u21C7_/* $VF was: spr┓⇇ */() == 16 || sprtpk.spr_u2513__u21C7_/* $VF was: spr┓⇇ */() == 32)) {
            this.spr_u2031_ = (boolean)i;
            this.spr_u2046_ = abyte;
            this.spr_u00AE_ = (byte[])object;
            this.spr_u258E__u2447_/* $VF was: spr▎⑇ */(sprtpk);
            this.spr_u2519__u2447_/* $VF was: spr┙⑇ */();
         } else {
            throw new IllegalArgumentException(sprnjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("d[[TA\\I\u0015FPT"));
         }
      } else {
         throw new IllegalArgumentException(sproxfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(".m\u0011b\u000bj\u0003#\tl\t`\u0002"));
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2519__u2447_/* $VF was: spr┙⑇ */();
   }

   @Override
   public int spr_u257E_(byte[] arg0, int arg1) throws java.lang.IllegalStateException, com.spire.presentation.packages.sprull {
      this.spr_u2546__u2447_((int)(0));
      int recoveredValue0 = ((com.spire.presentation.packages.sprltk)(this)).spr_u2584__uFEFF__u2014_((int)(0));
      com.spire.presentation.packages.sprltk.spr_uFE34__u2449_((byte[])(arg0), (int)(arg1), (int)(recoveredValue0), (boolean)(((1 & 1) != 0)));
      boolean recoveredValue1 = this.spr_u2031_;
      if ((recoveredValue1 ? 1 : 0) == 0) {
         this.spr_u232C__u2447_();
         com.spire.presentation.packages.sprjxk recoveredValue2 = this.spr_u201D_;
         int recoveredValue3 = ((com.spire.presentation.packages.sprjxk)(recoveredValue2)).size();
         int recoveredValue4 = recoveredValue3;
         com.spire.presentation.packages.sprjxk recoveredValue5 = this.spr_u201D_;
         byte[] recoveredValue6 = ((com.spire.presentation.packages.sprjxk)(recoveredValue5)).spr_u2157__uFE3B_();
         byte[] recoveredValue7 = recoveredValue6;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue6), (int)(0), (java.lang.Object)(arg0), (int)(arg1), (int)(recoveredValue4));
         this.spr_u2519__u2447_();
         return (int)(recoveredValue4);
      } else {
         byte[] recoveredValue8 = this.spr_u2502__u2447_();
         byte[] recoveredValue9 = recoveredValue8;
         int recoveredValue10 = this.spr_u00A7__u2447_((byte[])(recoveredValue9), (byte[])(arg0), (int)(arg1));
         int recoveredValue11 = (16 + recoveredValue10);
         int recoveredValue12 = recoveredValue11;
         com.spire.presentation.packages.sprjxk recoveredValue13 = this.spr_u201D_;
         int recoveredValue14 = ((com.spire.presentation.packages.sprjxk)(recoveredValue13)).size();
         int recoveredValue15 = (arg1 + recoveredValue14);
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue9), (int)(0), (java.lang.Object)(arg0), (int)(recoveredValue15), (int)(16));
         byte[] recoveredValue16 = this.spr_u2026_;
         byte[] recoveredValue17 = this.spr_u2026_;
         int recoveredValue18 = recoveredValue17.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue9), (int)(0), (java.lang.Object)(recoveredValue16), (int)(0), (int)(recoveredValue18));
         this.spr_u2519__u2447_();
         return (int)(recoveredValue12);
      }
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2026_);
   }

   private static void spr_uFE34__u2449_(byte[] arg0, int arg1, int arg2, boolean arg3) {
      int var4 = spr_u2122__u2449_(arg0);
      int var5 = arg1 + arg2;
      boolean var6 = arg2 < 0 || arg1 < 0 || var5 < 0;
      if (var6 || var5 > var4) {
         throw arg3 ? new sprwjl(sproxfa.spr_u2156__u201C_("L\u0012w\u0017v\u0013#\u0005v\u0001e\u0002qGw\blGp\u000fl\u0015wI")) : new sprddl(sprnjo.spr_u2156__u201C_("d[]@Y\u0015O@KSHG\rABZ\rFEZ_A\u0003"));
      }
   }

   private void spr_u2519__u2447_() {
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u2591__u2447_();
      }

      this.spr_u2021_.spr_u2504_();
      this.spr_u00A7_.spr_u2504_();
      this.spr_u201D_ = new sprjxk();
      this.spr_u2122_ = this.spr_u2031_ ? null : new sprjxk();
      this.spr_u2022_ &= -3;
      sproze.spr_u21C7__u2021_(this.spr_uFE3B_, (byte)0);
      if (this.spr_u2046_ != null) {
         this.spr_u2021_.spr_u2122__u2447_(this.spr_u2046_, 0, this.spr_u2046_.length);
      }

   }

   private void spr_u2546__u2447_(int arg0) {
      if ((this.spr_u2022_ & 1) == 0) {
         throw new IllegalStateException(sproxfa.spr_u2156__u201C_("$j\u0017k\u0002qGj\u0014#\tl\u0013#\u000em\u000ew\u000eb\u000bj\u0014f\u0003"));
      } else {
         if ((this.spr_u2022_ & 2) == 0) {
            this.spr_u2021_.spr_u322D__u20DF__u2447_();
            this.spr_u2022_ |= 2;
         }

         long var2 = 2147483623L;
         long var4 = (long)this.spr_u201D_.size();
         if (!this.spr_u2031_) {
            var2 += 16L;
            var4 = (long)this.spr_u2122_.size();
         }

         if (var4 + Long.MIN_VALUE > var2 - (long)arg0 + Long.MIN_VALUE) {
            throw new IllegalStateException(sprnjo.spr_u2156__u201C_("OLYP\rVB@CA\rPUVHPIPI"));
         }
      }
   }

   private /* synthetic */ void spr_u2530__u2447_(int arg0) {
        if ((this.spr_u2022_ & 1) == 0) {
            throw new IllegalStateException(sproxfa.spr_u2156__u201C_((String)"$j\u0017k\u0002qGj\u0014#\tl\u0013#\u000em\u000ew\u000eb\u000bj\u0014f\u0003"));
        }
        if ((this.spr_u2022_ & 2) != 0) {
            throw new IllegalStateException(sprnjo.spr_u2156__u201C_((String)"lplq\rQLAL\u0015NTC[BA\rWH\u0015]GBVHF^PI\u0015LSYP_\u0015BGI\\CT_L\rQLAL"));
        }
        if (this.spr_u2021_.spr_u2587__u2447_() + Long.MIN_VALUE > (long)(0x7FFFFFE7 - arg0) + Long.MIN_VALUE) {
            throw new IllegalStateException(sproxfa.spr_u2156__u201C_((String)"B\"B##\u0005z\u0013fG`\bv\twGf\u001f`\u0002f\u0003f\u0003"));
        }
    }


   public static /* synthetic */ void spr_u2018__u2447_(byte[] source, int offset, int length, byte[] target) {
      int sourceIndex = 0;
      int targetIndex = 15;
      while (sourceIndex < length) {
         target[targetIndex] = source[offset + sourceIndex];
         sourceIndex++;
         targetIndex--;
      }
   }

   public static /* synthetic */ void spr_u2504__u2447_(sprltk owner, byte[] value) {
      int index = 0;
      while (index < 16) {
         owner.spr_uFE3B_[index] = (byte)(owner.spr_uFE3B_[index] ^ value[index]);
         index++;
      }
      owner.spr_u2019_.spr_u2020__uFEFF__u2014_(owner.spr_uFE3B_);
   }

   public static /* synthetic */ byte[] spr_u2122__u2447_(sprltk arg0) {
      return arg0.spr_u00B6_;
   }

   private static int spr_u2122__u2449_(byte[] arg0) {
      if (arg0 != null) {
         int recoveredValue0 = arg0.length;
         return (int)(recoveredValue0);
      } else {
         return (int)(0);
      }
   }

   private void spr_u258E__u2447_(com.spire.presentation.packages.sprtpk arg0) {
      byte[] recoveredValue0 = new byte[16];
      byte[] recoveredValue1 = recoveredValue0;
      byte[] recoveredValue2 = new byte[16];
      byte[] recoveredValue3 = recoveredValue2;
      byte[] recoveredValue4 = new byte[16];
      byte[] recoveredValue5 = recoveredValue4;
      int recoveredValue6 = ((com.spire.presentation.packages.sprtpk)(arg0)).spr_u2513__u21C7_();
      byte[] recoveredValue7 = new byte[recoveredValue6];
      byte[] recoveredValue8 = recoveredValue7;
      byte[] recoveredValue9 = this.spr_u00AE_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue9), (int)(0), (java.lang.Object)(recoveredValue1), (int)(4), (int)(12));
      com.spire.presentation.packages.sprmr recoveredValue10 = this.spr_u00A9_;
      ((com.spire.presentation.packages.sprmr)(recoveredValue10)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(arg0));
      int recoveredValue11 = 0;
      com.spire.presentation.packages.sprmr recoveredValue12 = this.spr_u00A9_;
      int recoveredValue13 = ((com.spire.presentation.packages.sprmr)(recoveredValue12)).spr_u2543_((byte[])(recoveredValue1), (int)(0), (byte[])(recoveredValue3), (int)(0));
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue3), (int)(0), (java.lang.Object)(recoveredValue5), (int)(recoveredValue11), (int)(8));
      byte recoveredValue14 = recoveredValue1[0];
      int recoveredValue15 = (recoveredValue14 + 1);
      byte recoveredValue16 = (byte)(recoveredValue15);
      int recoveredValue17 = recoveredValue11 + (8);
      recoveredValue1[0] = recoveredValue16;
      com.spire.presentation.packages.sprmr recoveredValue18 = this.spr_u00A9_;
      int recoveredValue19 = ((com.spire.presentation.packages.sprmr)(recoveredValue18)).spr_u2543_((byte[])(recoveredValue1), (int)(0), (byte[])(recoveredValue3), (int)(0));
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue3), (int)(0), (java.lang.Object)(recoveredValue5), (int)(recoveredValue17), (int)(8));
      byte recoveredValue20 = recoveredValue1[0];
      int recoveredValue21 = (recoveredValue20 + 1);
      byte recoveredValue22 = (byte)(recoveredValue21);
      recoveredValue1[0] = recoveredValue22;
      int recoveredValue23 = 0;
      com.spire.presentation.packages.sprmr recoveredValue24 = this.spr_u00A9_;
      int recoveredValue25 = ((com.spire.presentation.packages.sprmr)(recoveredValue24)).spr_u2543_((byte[])(recoveredValue1), (int)(0), (byte[])(recoveredValue3), (int)(0));
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue3), (int)(0), (java.lang.Object)(recoveredValue8), (int)(recoveredValue23), (int)(8));
      byte recoveredValue26 = recoveredValue1[0];
      int recoveredValue27 = (recoveredValue26 + 1);
      byte recoveredValue28 = (byte)(recoveredValue27);
      int recoveredValue29 = recoveredValue23 + (8);
      recoveredValue1[0] = recoveredValue28;
      com.spire.presentation.packages.sprmr recoveredValue30 = this.spr_u00A9_;
      int recoveredValue31 = ((com.spire.presentation.packages.sprmr)(recoveredValue30)).spr_u2543_((byte[])(recoveredValue1), (int)(0), (byte[])(recoveredValue3), (int)(0));
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue3), (int)(0), (java.lang.Object)(recoveredValue8), (int)(recoveredValue29), (int)(8));
      int recoveredValue32 = recoveredValue7.length;
      if (recoveredValue32 != 32) {
         com.spire.presentation.packages.sprmr recoveredValue33 = this.spr_u00A9_;
         com.spire.presentation.packages.sprtpk recoveredValue35 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue8));
         ((com.spire.presentation.packages.sprmr)(recoveredValue33)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue35));
         com.spire.presentation.packages.sprltk.spr_uFE3C__u2449_((byte[])(recoveredValue5), (int)(0), (int)(16), (byte[])(recoveredValue3));
         com.spire.presentation.packages.sprltk.spr_u3028__u2446_((byte[])(recoveredValue3));
         com.spire.presentation.packages.sprau recoveredValue36 = this.spr_u2019_;
         ((com.spire.presentation.packages.sprau)(recoveredValue36)).spr_u252F__uFEFF__u2014_((byte[])(recoveredValue3));
         int recoveredValue37 = this.spr_u2022_;
         int recoveredValue38 = (recoveredValue37 | 1);
         this.spr_u2022_ = recoveredValue38;
         return;
      } else {
         byte recoveredValue39 = recoveredValue1[0];
         int recoveredValue40 = (recoveredValue39 + 1);
         byte recoveredValue41 = (byte)(recoveredValue40);
         int recoveredValue42 = recoveredValue29 + (8);
         recoveredValue1[0] = recoveredValue41;
         com.spire.presentation.packages.sprmr recoveredValue43 = this.spr_u00A9_;
         int recoveredValue44 = ((com.spire.presentation.packages.sprmr)(recoveredValue43)).spr_u2543_((byte[])(recoveredValue1), (int)(0), (byte[])(recoveredValue3), (int)(0));
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue3), (int)(0), (java.lang.Object)(recoveredValue8), (int)(recoveredValue42), (int)(8));
         byte recoveredValue45 = recoveredValue1[0];
         int recoveredValue46 = (recoveredValue45 + 1);
         byte recoveredValue47 = (byte)(recoveredValue46);
         int recoveredValue48 = recoveredValue42 + (8);
         recoveredValue1[0] = recoveredValue47;
         com.spire.presentation.packages.sprmr recoveredValue49 = this.spr_u00A9_;
         int recoveredValue50 = ((com.spire.presentation.packages.sprmr)(recoveredValue49)).spr_u2543_((byte[])(recoveredValue1), (int)(0), (byte[])(recoveredValue3), (int)(0));
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue3), (int)(0), (java.lang.Object)(recoveredValue8), (int)(recoveredValue48), (int)(8));
         com.spire.presentation.packages.sprmr recoveredValue51 = this.spr_u00A9_;
         com.spire.presentation.packages.sprtpk recoveredValue53 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue8));
         ((com.spire.presentation.packages.sprmr)(recoveredValue51)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue53));
         com.spire.presentation.packages.sprltk.spr_uFE3C__u2449_((byte[])(recoveredValue5), (int)(0), (int)(16), (byte[])(recoveredValue3));
         com.spire.presentation.packages.sprltk.spr_u3028__u2446_((byte[])(recoveredValue3));
         com.spire.presentation.packages.sprau recoveredValue54 = this.spr_u2019_;
         ((com.spire.presentation.packages.sprau)(recoveredValue54)).spr_u252F__uFEFF__u2014_((byte[])(recoveredValue3));
         int recoveredValue55 = this.spr_u2022_;
         int recoveredValue56 = (recoveredValue55 | 1);
         this.spr_u2022_ = recoveredValue56;
         return;
      }
   }

   private int spr_u00A7__u2447_(byte[] arg0, byte[] arg1, int arg2) {
      com.spire.presentation.packages.sprjxk recoveredValue0 = ((com.spire.presentation.packages.sprltk)(this)).spr_u201D_;
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprjxk)(recoveredValue0)).spr_u2157__uFE3B_();
      byte[] recoveredValue2 = recoveredValue1;
      byte[] recoveredValue3 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg0));
      byte[] recoveredValue4 = recoveredValue3;
      byte recoveredValue5 = recoveredValue4[15];
      int recoveredValue6 = (recoveredValue5 | -128);
      byte recoveredValue7 = (byte)(recoveredValue6);
      recoveredValue4[15] = recoveredValue7;
      byte[] recoveredValue8 = new byte[16];
      byte[] recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprjxk recoveredValue10 = ((com.spire.presentation.packages.sprltk)(this)).spr_u201D_;
      int recoveredValue11 = ((com.spire.presentation.packages.sprjxk)(recoveredValue10)).size();
      int recoveredValue12 = recoveredValue11;
      int recoveredValue13 = 0;
      int recoveredValue14 = (int)(recoveredValue12);
      int recoveredValue15 = (int)(recoveredValue13);
      int recoveredValue16 = (int)(recoveredValue12);
      looprecoveredValue17: while (true) {
         if (recoveredValue16 <= 0) {
            com.spire.presentation.packages.sprjxk recoveredValue18 = ((com.spire.presentation.packages.sprltk)(this)).spr_u201D_;
            int recoveredValue19 = ((com.spire.presentation.packages.sprjxk)(recoveredValue18)).size();
            return (int)(recoveredValue19);
         } else {
            com.spire.presentation.packages.sprmr recoveredValue20 = ((com.spire.presentation.packages.sprltk)(this)).spr_u00A9_;
            int recoveredValue21 = ((com.spire.presentation.packages.sprmr)(recoveredValue20)).spr_u2543_((byte[])(recoveredValue4), (int)(0), (byte[])(recoveredValue9), (int)(0));
            int recoveredValue22 = java.lang.Math.min((int)(16), (int)(recoveredValue14));
            int recoveredValue23 = recoveredValue22;
            com.spire.presentation.packages.sprltk.spr_u215A__u2446_((byte[])(recoveredValue9), (byte[])(recoveredValue2), (int)(recoveredValue15), (int)(recoveredValue23));
            int recoveredValue24 = (arg2 + recoveredValue15);
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue9), (int)(0), (java.lang.Object)(arg1), (int)(recoveredValue24), (int)(recoveredValue23));
            int recoveredValue25 = (recoveredValue14 - recoveredValue23);
            int recoveredValue26 = recoveredValue25;
            int recoveredValue27 = (recoveredValue15 + recoveredValue23);
            int recoveredValue28 = recoveredValue27;
            com.spire.presentation.packages.sprltk.spr_u2022__u2449_((byte[])(recoveredValue4));
            int recoveredValue29 = (int)(recoveredValue26);
            int recoveredValue30 = (int)(recoveredValue28);
            int recoveredValue31 = (int)(recoveredValue26);
            recoveredValue14 = recoveredValue29;
            recoveredValue15 = recoveredValue30;
            recoveredValue16 = recoveredValue31;
            continue looprecoveredValue17;
         }
      }
   }

   private static void spr_uFE3C__u2449_(byte[] arg0, int arg1, int arg2, byte[] arg3) {
      int recoveredValue0 = 0;
      int recoveredValue1 = 15;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(recoveredValue0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= arg2) {
            return;
         } else {
            int recoveredValue6 = (arg1 + recoveredValue2);
            byte recoveredValue7 = arg0[recoveredValue6];
            int recoveredValue8 = recoveredValue2 + (1);
            arg3[recoveredValue3] = recoveredValue7;
            int recoveredValue9 = recoveredValue3 + (-1);
            int recoveredValue10 = (int)(recoveredValue8);
            int recoveredValue11 = (int)(recoveredValue9);
            int recoveredValue12 = (int)(recoveredValue8);
            recoveredValue2 = recoveredValue10;
            recoveredValue3 = recoveredValue11;
            recoveredValue4 = recoveredValue12;
            continue looprecoveredValue5;
         }
      }
   }

   private static void spr_u3028__u2446_(byte[] arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= 16) {
            if (recoveredValue2 == 0) {
               return;
            } else {
               byte recoveredValue6 = arg0[0];
               int recoveredValue7 = (recoveredValue6 ^ -31);
               byte recoveredValue8 = (byte)(recoveredValue7);
               arg0[0] = recoveredValue8;
               return;
            }
         } else {
            byte recoveredValue9 = arg0[recoveredValue3];
            byte recoveredValue10 = recoveredValue9;
            int recoveredValue11 = (recoveredValue10 >> 1);
            int recoveredValue12 = (recoveredValue11 & 127);
            int recoveredValue13 = (recoveredValue12 | recoveredValue2);
            byte recoveredValue14 = (byte)(recoveredValue13);
            arg0[recoveredValue3] = recoveredValue14;
            int recoveredValue15 = (recoveredValue10 & 1);
            if (recoveredValue15 != 0) {
               int recoveredValue16 = -128;
               int recoveredValue17 = recoveredValue3 + (1);
               int recoveredValue18 = (int)(recoveredValue16);
               int recoveredValue19 = (int)(recoveredValue17);
               int recoveredValue20 = (int)(recoveredValue17);
               recoveredValue2 = recoveredValue18;
               recoveredValue3 = recoveredValue19;
               recoveredValue4 = recoveredValue20;
               continue looprecoveredValue5;
            } else {
               int recoveredValue21 = 0;
               int recoveredValue22 = recoveredValue3 + (1);
               int recoveredValue23 = (int)(recoveredValue21);
               int recoveredValue24 = (int)(recoveredValue22);
               int recoveredValue25 = (int)(recoveredValue22);
               recoveredValue2 = recoveredValue23;
               recoveredValue3 = recoveredValue24;
               recoveredValue4 = recoveredValue25;
               continue looprecoveredValue5;
            }
         }
      }
   }

   private void spr_u232C__u2447_() throws com.spire.presentation.packages.sprull {
      com.spire.presentation.packages.sprjxk recoveredValue0 = ((com.spire.presentation.packages.sprltk)(this)).spr_u2122_;
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprjxk)(recoveredValue0)).spr_u2157__uFE3B_();
      byte[] recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprjxk recoveredValue3 = ((com.spire.presentation.packages.sprltk)(this)).spr_u2122_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprjxk)(recoveredValue3)).size();
      int recoveredValue5 = (recoveredValue4 - 16);
      int recoveredValue6 = recoveredValue5;
      if (!(recoveredValue5 >= 0)) {
         com.spire.presentation.packages.sprull recoveredValue10 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprnjo.spr_u2156__u201C_((java.lang.String)(("qLAL\u0015YZB\u0015^]BGY"))))));
         throw recoveredValue10;
      }
      int recoveredValue11 = (recoveredValue6 + 16);
      byte[] recoveredValue12 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue2), (int)(recoveredValue6), (int)(recoveredValue11));
      byte[] recoveredValue13 = recoveredValue12;
      byte[] recoveredValue14 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(recoveredValue12));
      byte[] recoveredValue15 = recoveredValue14;
      byte recoveredValue16 = recoveredValue15[15];
      int recoveredValue17 = (recoveredValue16 | -128);
      byte recoveredValue18 = (byte)(recoveredValue17);
      recoveredValue15[15] = recoveredValue18;
      byte[] recoveredValue19 = new byte[16];
      byte[] recoveredValue20 = recoveredValue19;
      int recoveredValue21 = 0;
      int recoveredValue22 = (int)(recoveredValue6);
      int recoveredValue23 = (int)(recoveredValue21);
      int recoveredValue24 = (int)(recoveredValue6);
      looprecoveredValue25: while (true) {
         if (recoveredValue24 <= 0) {
            byte[] recoveredValue26 = this.spr_u2502__u2447_();
            byte[] recoveredValue27 = recoveredValue26;
            boolean recoveredValue28 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue26), (byte[])(recoveredValue13));
            if (!((recoveredValue28 ? 1 : 0) != 0)) {
               ((com.spire.presentation.packages.sprltk)(this)).spr_u2504_();
               com.spire.presentation.packages.sprull recoveredValue32 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sproxfa.spr_u2156__u201C_((java.lang.String)(("n\u0006`G`\u000ff\u0004hGe\u0006j\u000bf\u0003"))))));
               throw recoveredValue32;
            }
            byte[] recoveredValue33 = ((com.spire.presentation.packages.sprltk)(this)).spr_u2026_;
            byte[] recoveredValue34 = ((com.spire.presentation.packages.sprltk)(this)).spr_u2026_;
            int recoveredValue35 = recoveredValue34.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue27), (int)(0), (java.lang.Object)(recoveredValue33), (int)(0), (int)(recoveredValue35));
            return;
         } else {
            com.spire.presentation.packages.sprmr recoveredValue36 = ((com.spire.presentation.packages.sprltk)(this)).spr_u00A9_;
            int recoveredValue37 = ((com.spire.presentation.packages.sprmr)(recoveredValue36)).spr_u2543_((byte[])(recoveredValue15), (int)(0), (byte[])(recoveredValue20), (int)(0));
            int recoveredValue38 = java.lang.Math.min((int)(16), (int)(recoveredValue22));
            int recoveredValue39 = recoveredValue38;
            com.spire.presentation.packages.sprltk.spr_u215A__u2446_((byte[])(recoveredValue20), (byte[])(recoveredValue2), (int)(recoveredValue23), (int)(recoveredValue39));
            com.spire.presentation.packages.sprjxk recoveredValue40 = ((com.spire.presentation.packages.sprltk)(this)).spr_u201D_;
            ((com.spire.presentation.packages.sprjxk)(recoveredValue40)).write((byte[])(recoveredValue20), (int)(0), (int)(recoveredValue39));
            com.spire.presentation.packages.sprysk recoveredValue41 = ((com.spire.presentation.packages.sprltk)(this)).spr_u00A7_;
            ((com.spire.presentation.packages.sprysk)(recoveredValue41)).spr_u2122__u2447_((byte[])(recoveredValue20), (int)(0), (int)(recoveredValue39));
            int recoveredValue42 = (recoveredValue22 - recoveredValue39);
            int recoveredValue43 = recoveredValue42;
            int recoveredValue44 = (recoveredValue23 + recoveredValue39);
            int recoveredValue45 = recoveredValue44;
            com.spire.presentation.packages.sprltk.spr_u2022__u2449_((byte[])(recoveredValue15));
            int recoveredValue46 = (int)(recoveredValue43);
            int recoveredValue47 = (int)(recoveredValue45);
            int recoveredValue48 = (int)(recoveredValue43);
            recoveredValue22 = recoveredValue46;
            recoveredValue23 = recoveredValue47;
            recoveredValue24 = recoveredValue48;
            continue looprecoveredValue25;
         }
      }
   }

   private byte[] spr_u2502__u2447_() {
      com.spire.presentation.packages.sprysk recoveredValue0 = ((com.spire.presentation.packages.sprltk)(this)).spr_u00A7_;
      ((com.spire.presentation.packages.sprysk)(recoveredValue0)).spr_u322D__u20DF__u2447_();
      byte[] recoveredValue1 = this.spr_u25A4__u2446_();
      byte[] recoveredValue2 = recoveredValue1;
      byte[] recoveredValue3 = new byte[16];
      byte[] recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 >= 12) {
            byte recoveredValue9 = recoveredValue2[15];
            int recoveredValue10 = (recoveredValue9 & -129);
            byte recoveredValue11 = (byte)(recoveredValue10);
            recoveredValue2[15] = recoveredValue11;
            com.spire.presentation.packages.sprmr recoveredValue12 = ((com.spire.presentation.packages.sprltk)(this)).spr_u00A9_;
            int recoveredValue13 = ((com.spire.presentation.packages.sprmr)(recoveredValue12)).spr_u2543_((byte[])(recoveredValue2), (int)(0), (byte[])(recoveredValue4), (int)(0));
            return (byte[])(recoveredValue4);
         } else {
            byte recoveredValue14 = recoveredValue2[recoveredValue6];
            byte[] recoveredValue15 = ((com.spire.presentation.packages.sprltk)(this)).spr_u00AE_;
            byte recoveredValue16 = recoveredValue15[recoveredValue6];
            int recoveredValue17 = (recoveredValue14 ^ recoveredValue16);
            byte recoveredValue18 = (byte)(recoveredValue17);
            int recoveredValue19 = recoveredValue6 + (1);
            recoveredValue2[recoveredValue6] = recoveredValue18;
            int recoveredValue20 = (int)(recoveredValue19);
            int recoveredValue21 = (int)(recoveredValue19);
            recoveredValue6 = recoveredValue20;
            recoveredValue7 = recoveredValue21;
            continue looprecoveredValue8;
         }
      }
   }

   private byte[] spr_u25A4__u2446_() {
      byte[] recoveredValue0 = new byte[16];
      byte[] recoveredValue1 = recoveredValue0;
      this.spr_u203C__u2447_();
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprltk)(this)).spr_uFE3B_;
      com.spire.presentation.packages.sprltk.spr_uFE3C__u2449_((byte[])(recoveredValue2), (int)(0), (int)(16), (byte[])(recoveredValue1));
      return (byte[])(recoveredValue0);
   }

   private void spr_u203C__u2447_() {
      byte[] recoveredValue0 = new byte[16];
      byte[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprysk recoveredValue2 = ((com.spire.presentation.packages.sprltk)(this)).spr_u00A7_;
      long recoveredValue3 = ((com.spire.presentation.packages.sprysk)(recoveredValue2)).spr_u2587__u2447_();
      long recoveredValue4 = (8L * recoveredValue3);
      com.spire.presentation.packages.sprpxe.spr_u232B__u201D_((long)(recoveredValue4), (byte[])(recoveredValue1), (int)(0));
      com.spire.presentation.packages.sprysk recoveredValue5 = ((com.spire.presentation.packages.sprltk)(this)).spr_u2021_;
      long recoveredValue6 = ((com.spire.presentation.packages.sprysk)(recoveredValue5)).spr_u2587__u2447_();
      long recoveredValue7 = (8L * recoveredValue6);
      com.spire.presentation.packages.sprpxe.spr_u232B__u201D_((long)(recoveredValue7), (byte[])(recoveredValue1), (int)(8));
      this.spr_u25A6__u2446_((byte[])(recoveredValue1));
      return;
   }

   private static void spr_u2022__u2449_(byte[] arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 4) {
            return;
         } else {
            byte recoveredValue4 = arg0[recoveredValue1];
            int recoveredValue5 = (recoveredValue4 + 1);
            byte recoveredValue6 = (byte)(recoveredValue5);
            arg0[recoveredValue1] = recoveredValue6;
            if (recoveredValue6 == 0) {
               int recoveredValue7 = recoveredValue1 + (1);
               int recoveredValue8 = (int)(recoveredValue7);
               int recoveredValue9 = (int)(recoveredValue7);
               recoveredValue1 = recoveredValue8;
               recoveredValue2 = recoveredValue9;
               continue looprecoveredValue3;
            } else {
               return;
            }
         }
      }
   }

   private static void spr_u215A__u2446_(byte[] arg0, byte[] arg1, int arg2, int arg3) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg3) {
            return;
         } else {
            byte recoveredValue4 = arg0[recoveredValue1];
            int recoveredValue5 = (recoveredValue1 + arg2);
            byte recoveredValue6 = arg1[recoveredValue5];
            int recoveredValue7 = (recoveredValue4 ^ recoveredValue6);
            byte recoveredValue8 = (byte)(recoveredValue7);
            int recoveredValue9 = recoveredValue1 + (1);
            arg0[recoveredValue1] = recoveredValue8;
            int recoveredValue10 = (int)(recoveredValue9);
            int recoveredValue11 = (int)(recoveredValue9);
            recoveredValue1 = recoveredValue10;
            recoveredValue2 = recoveredValue11;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u25A6__u2446_(byte[] arg0) {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprltk)(this)).spr_uFE3B_;
      com.spire.presentation.packages.sprltk.spr_u2505__u2447_((byte[])(recoveredValue0), (byte[])(arg0));
      com.spire.presentation.packages.sprau recoveredValue1 = ((com.spire.presentation.packages.sprltk)(this)).spr_u2019_;
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprltk)(this)).spr_uFE3B_;
      ((com.spire.presentation.packages.sprau)(recoveredValue1)).spr_u2020__uFEFF__u2014_((byte[])(recoveredValue2));
      return;
   }

   private static void spr_u2505__u2447_(byte[] arg0, byte[] arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 16) {
            return;
         } else {
            byte recoveredValue4 = arg0[recoveredValue1];
            byte recoveredValue5 = arg1[recoveredValue1];
            int recoveredValue6 = (recoveredValue4 ^ recoveredValue5);
            byte recoveredValue7 = (byte)(recoveredValue6);
            int recoveredValue8 = recoveredValue1 + (1);
            arg0[recoveredValue1] = recoveredValue7;
            int recoveredValue9 = (int)(recoveredValue8);
            int recoveredValue10 = (int)(recoveredValue8);
            recoveredValue1 = recoveredValue9;
            recoveredValue2 = recoveredValue10;
            continue looprecoveredValue3;
         }
      }
   }
}
