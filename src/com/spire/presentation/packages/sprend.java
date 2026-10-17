package com.spire.presentation.packages;


import com.spire.presentation.packages.spraws;
import com.spire.presentation.packages.sprazy;
import com.spire.presentation.packages.sprgrc;
import com.spire.presentation.packages.sprjkd;
import com.spire.presentation.packages.sprrj;
import com.spire.presentation.packages.sprwcd;
import com.spire.presentation.packages.sprwhd;
import com.spire.presentation.packages.sprxkd;
import com.spire.presentation.packages.sprycd;
import com.spire.presentation.packages.sprzra;
import java.util.Enumeration;
import java.util.Vector;
import java.util.Hashtable;

public class sprend implements sprrj {
   public static final int spr_u203B_ = 1024;
   private static final int spr_u00A7_ = 4;
   private static final int spr_u2046_ = 63;
   private long[] spr_u2122_;
   public long[] spr_u2021_;
   private final sprwhd spr_u2022_;
   public final sprxkd spr_u00AE_;
   private sprycd[] spr_u00A9_;
   private final int spr_u2019_;
   private static final Hashtable spr_u00B6_ = new Hashtable();
   private static final int spr_u201C_ = 48;
   public static final int spr_u2018_ = 256;
   private sprycd[] spr_u2020_;
   private static final int spr_u2026_ = 0;
   private byte[] spr_u203C_;
   private final byte[] spr_u201D_;
   public static final int spr_u2031_ = 512;

   public sprend(sprend sprend) {
      this(sprend.spr_u257C_/* $VF was: spr╼ */() * 8, sprend.spr_u250F__u06E9_/* $VF was: spr┏۩ */() * 8);
      this.spr_u00A7__u21A1_/* $VF was: spr§↡ */(sprend);
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      System.arraycopy(this.spr_u2122_, 0, this.spr_u2021_, 0, this.spr_u2021_.length);
      this.spr_u222F__u06E9_/* $VF was: spr∯۩ */(48);
   }

   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u2476__u21A1_/* $VF was: spr⑶↡ */();
      this.spr_u2022_.spr_u2510__u06E9_/* $VF was: spr┐۩ */(abyte, i, j, this.spr_u2021_);
   }

   @Override
   public void spr_u2579_/* $VF was: spr╹ */(sprrj sprrj) {
      sprend sprend = (sprend)sprrj;
      if (this.spr_u257C_/* $VF was: spr╼ */() == sprend.spr_u257C_/* $VF was: spr╼ */() && this.spr_u2019_ == sprend.spr_u2019_) {
         this.spr_u00A7__u21A1_/* $VF was: spr§↡ */(sprend);
      } else {
         throw new IllegalArgumentException(spraws.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000O*N$Q(U C%DiQ(S(L,U,S:\u0001 OiQ;N?H-D-\u0001\u001aJ,H'd'F O,\u000f"));
      }
   }

   public void spr_u2587__u06E9_(com.spire.presentation.packages.sprgrc arg0) {
      ((com.spire.presentation.packages.sprend)(this)).spr_u2021_ = null;
      ((com.spire.presentation.packages.sprend)(this)).spr_u203C_ = null;
      ((com.spire.presentation.packages.sprend)(this)).spr_u2020_ = null;
      ((com.spire.presentation.packages.sprend)(this)).spr_u00A9_ = null;
      if (arg0 == null) {
         this.spr_u2509__u06E9_();
         this.spr_u222F__u06E9_((int)(48));
         return;
      } else {
         byte[] recoveredValue0 = ((com.spire.presentation.packages.sprgrc)(arg0)).spr_u2447_();
         int recoveredValue1 = recoveredValue0.length;
         if (!(recoveredValue1 >= 16)) {
            java.lang.IllegalArgumentException recoveredValue5 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprazy.spr_u2156__u201C_((java.lang.String)(("O3y1rxw=exq-o,<:yx},<4y9o,<i.`<:u,ov"))))));
            throw recoveredValue5;
         }
         java.util.Hashtable recoveredValue6 = ((com.spire.presentation.packages.sprgrc)(arg0)).spr_u25D1_();
         this.spr_u2581__u06E9_((java.util.Hashtable)(recoveredValue6));
         this.spr_u2509__u06E9_();
         this.spr_u222F__u06E9_((int)(48));
         return;
      }
   }

   public int spr_u250F__u06E9_/* $VF was: spr┏۩ */() {
      return this.spr_u2019_;
   }

   static {
      long[] along = new long[4];
      boolean flag = true;
      along[0] = -2228972824489528736L;
      along[1] = -8629553674646093540L;
      along[2] = 1155188648486244218L;
      along[3] = -3677226592081559102L;
      spr_u233A__u06E9_/* $VF was: spr⌺۩ */(256, 128, along);
      along = new long[4];
      flag = true;
      along[0] = 1450197650740764312L;
      along[1] = 3081844928540042640L;
      along[2] = -3136097061834271170L;
      along[3] = 3301952811952417661L;
      spr_u233A__u06E9_/* $VF was: spr⌺۩ */(256, 160, along);
      along = new long[4];
      flag = true;
      along[0] = -4176654842910610933L;
      along[1] = -8688192972455077604L;
      along[2] = -7364642305011795836L;
      along[3] = 4056579644589979102L;
      spr_u233A__u06E9_/* $VF was: spr⌺۩ */(256, 224, along);
      along = new long[4];
      flag = true;
      along[0] = -243853671043386295L;
      along[1] = 3443677322885453875L;
      along[2] = -5531612722399640561L;
      along[3] = 7662005193972177513L;
      spr_u233A__u06E9_/* $VF was: spr⌺۩ */(256, 256, along);
      along = new long[8];
      flag = true;
      along[0] = -6288014694233956526L;
      along[1] = 2204638249859346602L;
      along[2] = 3502419045458743507L;
      along[3] = -4829063503441264548L;
      along[4] = 983504137758028059L;
      along[5] = 1880512238245786339L;
      along[6] = -6715892782214108542L;
      along[7] = 7602827311880509485L;
      spr_u233A__u06E9_/* $VF was: spr⌺۩ */(512, 128, along);
      along = new long[8];
      flag = true;
      along[0] = 2934123928682216849L;
      along[1] = -4399710721982728305L;
      along[2] = 1684584802963255058L;
      along[3] = 5744138295201861711L;
      along[4] = 2444857010922934358L;
      along[5] = -2807833639722848072L;
      along[6] = -5121587834665610502L;
      along[7] = 118355523173251694L;
      spr_u233A__u06E9_/* $VF was: spr⌺۩ */(512, 160, along);
      along = new long[8];
      flag = true;
      along[0] = -3688341020067007964L;
      along[1] = -3772225436291745297L;
      along[2] = -8300862168937575580L;
      along[3] = 4146387520469897396L;
      along[4] = 1106145742801415120L;
      along[5] = 7455425944880474941L;
      along[6] = -7351063101234211863L;
      along[7] = -7048981346965512457L;
      spr_u233A__u06E9_/* $VF was: spr⌺۩ */(512, 224, along);
      along = new long[8];
      flag = true;
      along[0] = -6631894876634615969L;
      along[1] = -5692838220127733084L;
      along[2] = -7099962856338682626L;
      along[3] = -2911352911530754598L;
      along[4] = 2000907093792408677L;
      along[5] = 9140007292425499655L;
      along[6] = 6093301768906360022L;
      along[7] = 2769176472213098488L;
      spr_u233A__u06E9_/* $VF was: spr⌺۩ */(512, 384, along);
      along = new long[8];
      flag = true;
      along[0] = 5261240102383538638L;
      along[1] = 978932832955457283L;
      along[2] = -8083517948103779378L;
      along[3] = -7339365279355032399L;
      along[4] = 6752626034097301424L;
      along[5] = -1531723821829733388L;
      along[6] = -7417126464950782685L;
      along[7] = -5901786942805128141L;
      spr_u233A__u06E9_/* $VF was: spr⌺۩ */(512, 512, along);
   }

   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u00AE_.spr_u257C_/* $VF was: spr╼ */();
   }

   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u2476__u21A1_/* $VF was: spr⑶↡ */();
      if (abyte.length < i + this.spr_u2019_) {
         throw new sprjkd(
            new StringBuilder()
               .insert(0, spraws.spr_u2156__u201C_/* $VF was: spr⅖“ */("n<U9T=\u0001+T/G,SiH:\u0001=N&\u0001:I&S=\u0001=NiI&M-\u0001&T=Q<UiN/\u0001"))
               .append(this.spr_u2019_)
               .append(sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("<:e,y+"))
               .toString()
         );
      }

      this.spr_u21A0__u21A1_/* $VF was: spr↠↡ */();
      int j;
      if (this.spr_u00A9_ != null) {
         for (int l1 = j = 0; l1 < this.spr_u00A9_.length; l1 = j) {
            sprycd sprycd;
            int i2 = (sprycd = this.spr_u00A9_[j]).spr_u2583_/* $VF was: spr▃ */();
            j++;
            this.spr_u232D__u06E9_/* $VF was: spr⌭۩ */(i2, sprycd.spr_u2540_/* $VF was: spr╀ */());
         }
      }

      j = this.spr_u257C_/* $VF was: spr╼ */();
      int i1 = (this.spr_u2019_ + j - 1) / j;

      int k;
      for (int j1 = k = 0; j1 < i1; j1 = k) {
         int l = Math.min(j, this.spr_u2019_ - k * j);
         long k1 = k;
         int j2 = k * j;
         k++;
         this.spr_u251D__u06E9_/* $VF was: spr┝۩ */(k1, abyte, i + j2, l);
      }

      this.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u2019_;
   }

   public sprend(int i, int j) {
      byte[] abyte = new byte[1];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      if (j % 8 != 0) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, spraws.spr_u2156__u201C_/* $VF was: spr⅖“ */("n<U9T=\u0001:H3DiL<R=\u0001+Di@iL<M=H9M,\u0001&Gi\u0019iC U:\u000fi\u001b"))
               .append(j)
               .toString()
         );
      }

      this.spr_u2019_ = j / 8;
      this.spr_u00AE_ = new sprxkd(i);
      this.spr_u2022_ = new sprwhd(this, this.spr_u00AE_.spr_u257C_/* $VF was: spr╼ */());
   }

   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u201D_[0] = (byte)i;
      this.spr_u2449_/* $VF was: spr⑉ */(this.spr_u201D_, 0, 1);
   }

   @Override
   public sprrj spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprend(this);
   }

   private static void spr_u233A__u06E9_(int arg0, int arg1, long[] arg2) {
      spr_u00B6_.put(spr_u2446__u06E9_(arg0 / 8, arg1 / 8), arg2);
   }

   private void spr_u00A7__u21A1_(sprend arg0) {
      this.spr_u2022_.spr_u253F__u06E9_(arg0.spr_u2022_);
      this.spr_u2021_ = sprzra.spr_u2535__u201D_(arg0.spr_u2021_, this.spr_u2021_);
      this.spr_u2122_ = sprzra.spr_u2535__u201D_(arg0.spr_u2122_, this.spr_u2122_);
      this.spr_u203C_ = sprzra.spr_u2042__u201D_(arg0.spr_u203C_, this.spr_u203C_);
      this.spr_u2020_ = spr_u2503__u06E9_(arg0.spr_u2020_, this.spr_u2020_);
      this.spr_u00A9_ = spr_u2503__u06E9_(arg0.spr_u00A9_, this.spr_u00A9_);
   }

   private void spr_u222F__u06E9_(int arg0) {
      this.spr_u2022_.spr_u2594__u06E9_(arg0);
   }

   private void spr_u2476__u21A1_() {
      if (this.spr_u2022_ == null) {
         throw new IllegalArgumentException(sprazy.spr_u2156__u201C_("O3y1rxy6{1r=<1oxr7hxu6u,u9p1o=xv"));
      }
   }

   private static /* synthetic */ sprycd[] spr_u2503__u06E9_(sprycd[] arg0, sprycd[] arg1) {
        if (arg0 == null) {
            return null;
        }
        if (arg1 == null || arg1.length != arg0.length) {
            arg1 = new sprycd[arg0.length];
        }
        System.arraycopy(arg0, 0, arg1, 0, arg1.length);
        return arg1;
    }


    private static  Integer spr_u2446__u06E9_(int arg0, int arg1) {
        return new Integer(arg1 << 16 | arg0);
    }

   private void spr_u21A0__u21A1_() {
      com.spire.presentation.packages.sprwhd recoveredValue0 = this.spr_u2022_;
      long[] recoveredValue1 = this.spr_u2021_;
      ((com.spire.presentation.packages.sprwhd)(recoveredValue0)).spr_u2523__u06E9_((long[])(recoveredValue1));
      return;
   }

   private void spr_u232D__u06E9_(int arg0, byte[] arg1) {
      this.spr_u222F__u06E9_((int)(arg0));
      com.spire.presentation.packages.sprwhd recoveredValue1 = this.spr_u2022_;
      int recoveredValue2 = arg1.length;
      long[] recoveredValue3 = this.spr_u2021_;
      ((com.spire.presentation.packages.sprwhd)(recoveredValue1)).spr_u2510__u06E9_((byte[])(arg1), (int)(0), (int)(recoveredValue2), (long[])(recoveredValue3));
      this.spr_u21A0__u21A1_();
      return;
   }

   private void spr_u251D__u06E9_(long arg0, byte[] arg1, int arg2, int arg3) {
      byte[] recoveredValue0 = new byte[8];
      byte[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprxkd.spr_u2525__uFE3C_((long)(arg0), (byte[])(recoveredValue1), (int)(0));
      long[] recoveredValue2 = ((com.spire.presentation.packages.sprend)(this)).spr_u2021_;
      int recoveredValue3 = recoveredValue2.length;
      long[] recoveredValue4 = new long[recoveredValue3];
      long[] recoveredValue5 = recoveredValue4;
      this.spr_u222F__u06E9_((int)(63));
      com.spire.presentation.packages.sprwhd recoveredValue6 = ((com.spire.presentation.packages.sprend)(this)).spr_u2022_;
      int recoveredValue7 = recoveredValue1.length;
      ((com.spire.presentation.packages.sprwhd)(recoveredValue6)).spr_u2510__u06E9_((byte[])(recoveredValue1), (int)(0), (int)(recoveredValue7), (long[])(recoveredValue5));
      com.spire.presentation.packages.sprwhd recoveredValue8 = ((com.spire.presentation.packages.sprend)(this)).spr_u2022_;
      ((com.spire.presentation.packages.sprwhd)(recoveredValue8)).spr_u2523__u06E9_((long[])(recoveredValue5));
      int recoveredValue9 = (arg3 + 8);
      int recoveredValue10 = (recoveredValue9 - 1);
      int recoveredValue11 = (recoveredValue10 / 8);
      int recoveredValue12 = recoveredValue11;
      int recoveredValue13 = 0;
      int recoveredValue14 = (int)(recoveredValue13);
      int recoveredValue15 = (int)(0);
      looprecoveredValue16: while (true) {
         if (recoveredValue15 >= recoveredValue12) {
            return;
         } else {
            int recoveredValue17 = (recoveredValue14 * 8);
            int recoveredValue18 = (arg3 - recoveredValue17);
            int recoveredValue19 = java.lang.Math.min((int)(8), (int)(recoveredValue18));
            int recoveredValue20 = recoveredValue19;
            if (recoveredValue19 != 8) {
               long recoveredValue21 = recoveredValue5[recoveredValue14];
               com.spire.presentation.packages.sprxkd.spr_u2525__uFE3C_((long)(recoveredValue21), (byte[])(recoveredValue1), (int)(0));
               int recoveredValue22 = (recoveredValue14 * 8);
               int recoveredValue23 = (arg2 + recoveredValue22);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(0), (java.lang.Object)(arg1), (int)(recoveredValue23), (int)(recoveredValue20));
               int recoveredValue24 = recoveredValue14 + (1);
               int recoveredValue25 = (int)(recoveredValue24);
               int recoveredValue26 = (int)(recoveredValue24);
               recoveredValue14 = recoveredValue25;
               recoveredValue15 = recoveredValue26;
               continue looprecoveredValue16;
            } else {
               long recoveredValue27 = recoveredValue5[recoveredValue14];
               int recoveredValue28 = (recoveredValue14 * 8);
               int recoveredValue29 = (arg2 + recoveredValue28);
               com.spire.presentation.packages.sprxkd.spr_u2525__uFE3C_((long)(recoveredValue27), (byte[])(arg1), (int)(recoveredValue29));
               int recoveredValue30 = recoveredValue14 + (1);
               int recoveredValue31 = (int)(recoveredValue30);
               int recoveredValue32 = (int)(recoveredValue30);
               recoveredValue14 = recoveredValue31;
               recoveredValue15 = recoveredValue32;
               continue looprecoveredValue16;
            }
         }
      }
   }

   private void spr_u2509__u06E9_() {
      java.util.Hashtable recoveredValue0 = com.spire.presentation.packages.sprend.spr_u00B6_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprend)(this)).spr_u257C_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprend)(this)).spr_u250F__u06E9_();
      java.lang.Integer recoveredValue3 = com.spire.presentation.packages.sprend.spr_u2446__u06E9_((int)(recoveredValue1), (int)(recoveredValue2));
      java.lang.Object recoveredValue4 = ((java.util.Hashtable)(recoveredValue0)).get((java.lang.Object)(recoveredValue3));
      long[] recoveredValue5 = (long[])(recoveredValue4);
      long[] recoveredValue6 = (long[])(recoveredValue5);
      long[] recoveredValue7 = recoveredValue6;
      byte[] recoveredValue8 = ((com.spire.presentation.packages.sprend)(this)).spr_u203C_;
      if (recoveredValue8 != null) {
         int recoveredValue9 = ((com.spire.presentation.packages.sprend)(this)).spr_u257C_();
         int recoveredValue10 = (recoveredValue9 / 8);
         long[] recoveredValue11 = new long[recoveredValue10];
         ((com.spire.presentation.packages.sprend)(this)).spr_u2021_ = recoveredValue11;
         byte[] recoveredValue12 = ((com.spire.presentation.packages.sprend)(this)).spr_u203C_;
         if (recoveredValue12 == null) {
            com.spire.presentation.packages.sprwcd recoveredValue17 = new com.spire.presentation.packages.sprwcd((long)(((long)((((((com.spire.presentation.packages.sprend)(this)).spr_u2019_) * 8))))));
            byte[] recoveredValue18 = ((com.spire.presentation.packages.sprwcd)(recoveredValue17)).spr_u00A7__u00AC_();
            this.spr_u232D__u06E9_((int)(4), (byte[])(recoveredValue18));
            com.spire.presentation.packages.sprycd[] recoveredValue19 = ((com.spire.presentation.packages.sprend)(this)).spr_u2020_;
            if (recoveredValue19 == null) {
               long[] recoveredValue20 = ((com.spire.presentation.packages.sprend)(this)).spr_u2021_;
               long[] recoveredValue21 = com.spire.presentation.packages.sprzra.spr_u257E__u201D_((long[])(recoveredValue20));
               ((com.spire.presentation.packages.sprend)(this)).spr_u2122_ = recoveredValue21;
               return;
            } else {
               int recoveredValue22 = 0;
               int recoveredValue23 = (int)(recoveredValue22);
               int recoveredValue24 = (int)(0);
               looprecoveredValue25: while (true) {
                  com.spire.presentation.packages.sprycd[] recoveredValue26 = ((com.spire.presentation.packages.sprend)(this)).spr_u2020_;
                  int recoveredValue27 = recoveredValue26.length;
                  if (recoveredValue24 >= recoveredValue27) {
                     long[] recoveredValue28 = ((com.spire.presentation.packages.sprend)(this)).spr_u2021_;
                     long[] recoveredValue29 = com.spire.presentation.packages.sprzra.spr_u257E__u201D_((long[])(recoveredValue28));
                     ((com.spire.presentation.packages.sprend)(this)).spr_u2122_ = recoveredValue29;
                     return;
                  } else {
                     com.spire.presentation.packages.sprycd[] recoveredValue30 = ((com.spire.presentation.packages.sprend)(this)).spr_u2020_;
                     com.spire.presentation.packages.sprycd recoveredValue31 = recoveredValue30[recoveredValue23];
                     com.spire.presentation.packages.sprycd recoveredValue32 = recoveredValue31;
                     int recoveredValue33 = ((com.spire.presentation.packages.sprycd)(recoveredValue31)).spr_u2583_();
                     int recoveredValue34 = recoveredValue23 + (1);
                     byte[] recoveredValue35 = ((com.spire.presentation.packages.sprycd)(recoveredValue32)).spr_u2540_();
                     this.spr_u232D__u06E9_((int)(recoveredValue33), (byte[])(recoveredValue35));
                     int recoveredValue36 = (int)(recoveredValue34);
                     int recoveredValue37 = (int)(recoveredValue34);
                     recoveredValue23 = recoveredValue36;
                     recoveredValue24 = recoveredValue37;
                     continue looprecoveredValue25;
                  }
               }
            }
         } else {
            byte[] recoveredValue38 = ((com.spire.presentation.packages.sprend)(this)).spr_u203C_;
            this.spr_u232D__u06E9_((int)(0), (byte[])(recoveredValue38));
            com.spire.presentation.packages.sprwcd recoveredValue43 = new com.spire.presentation.packages.sprwcd((long)(((long)((((((com.spire.presentation.packages.sprend)(this)).spr_u2019_) * 8))))));
            byte[] recoveredValue44 = ((com.spire.presentation.packages.sprwcd)(recoveredValue43)).spr_u00A7__u00AC_();
            this.spr_u232D__u06E9_((int)(4), (byte[])(recoveredValue44));
            com.spire.presentation.packages.sprycd[] recoveredValue45 = ((com.spire.presentation.packages.sprend)(this)).spr_u2020_;
            if (recoveredValue45 == null) {
               long[] recoveredValue46 = ((com.spire.presentation.packages.sprend)(this)).spr_u2021_;
               long[] recoveredValue47 = com.spire.presentation.packages.sprzra.spr_u257E__u201D_((long[])(recoveredValue46));
               ((com.spire.presentation.packages.sprend)(this)).spr_u2122_ = recoveredValue47;
               return;
            } else {
               int recoveredValue48 = 0;
               int recoveredValue49 = (int)(recoveredValue48);
               int recoveredValue50 = (int)(0);
               looprecoveredValue51: while (true) {
                  com.spire.presentation.packages.sprycd[] recoveredValue52 = ((com.spire.presentation.packages.sprend)(this)).spr_u2020_;
                  int recoveredValue53 = recoveredValue52.length;
                  if (recoveredValue50 >= recoveredValue53) {
                     long[] recoveredValue54 = ((com.spire.presentation.packages.sprend)(this)).spr_u2021_;
                     long[] recoveredValue55 = com.spire.presentation.packages.sprzra.spr_u257E__u201D_((long[])(recoveredValue54));
                     ((com.spire.presentation.packages.sprend)(this)).spr_u2122_ = recoveredValue55;
                     return;
                  } else {
                     com.spire.presentation.packages.sprycd[] recoveredValue56 = ((com.spire.presentation.packages.sprend)(this)).spr_u2020_;
                     com.spire.presentation.packages.sprycd recoveredValue57 = recoveredValue56[recoveredValue49];
                     com.spire.presentation.packages.sprycd recoveredValue58 = recoveredValue57;
                     int recoveredValue59 = ((com.spire.presentation.packages.sprycd)(recoveredValue57)).spr_u2583_();
                     int recoveredValue60 = recoveredValue49 + (1);
                     byte[] recoveredValue61 = ((com.spire.presentation.packages.sprycd)(recoveredValue58)).spr_u2540_();
                     this.spr_u232D__u06E9_((int)(recoveredValue59), (byte[])(recoveredValue61));
                     int recoveredValue62 = (int)(recoveredValue60);
                     int recoveredValue63 = (int)(recoveredValue60);
                     recoveredValue49 = recoveredValue62;
                     recoveredValue50 = recoveredValue63;
                     continue looprecoveredValue51;
                  }
               }
            }
         }
      } else {
         if (recoveredValue7 == null) {
            int recoveredValue64 = ((com.spire.presentation.packages.sprend)(this)).spr_u257C_();
            int recoveredValue65 = (recoveredValue64 / 8);
            long[] recoveredValue66 = new long[recoveredValue65];
            ((com.spire.presentation.packages.sprend)(this)).spr_u2021_ = recoveredValue66;
            byte[] recoveredValue67 = ((com.spire.presentation.packages.sprend)(this)).spr_u203C_;
            if (recoveredValue67 == null) {
               com.spire.presentation.packages.sprwcd recoveredValue72 = new com.spire.presentation.packages.sprwcd((long)(((long)((((((com.spire.presentation.packages.sprend)(this)).spr_u2019_) * 8))))));
               byte[] recoveredValue73 = ((com.spire.presentation.packages.sprwcd)(recoveredValue72)).spr_u00A7__u00AC_();
               this.spr_u232D__u06E9_((int)(4), (byte[])(recoveredValue73));
               com.spire.presentation.packages.sprycd[] recoveredValue74 = ((com.spire.presentation.packages.sprend)(this)).spr_u2020_;
               if (recoveredValue74 == null) {
                  long[] recoveredValue75 = ((com.spire.presentation.packages.sprend)(this)).spr_u2021_;
                  long[] recoveredValue76 = com.spire.presentation.packages.sprzra.spr_u257E__u201D_((long[])(recoveredValue75));
                  ((com.spire.presentation.packages.sprend)(this)).spr_u2122_ = recoveredValue76;
                  return;
               } else {
                  int recoveredValue77 = 0;
                  int recoveredValue78 = (int)(recoveredValue77);
                  int recoveredValue79 = (int)(0);
                  looprecoveredValue80: while (true) {
                     com.spire.presentation.packages.sprycd[] recoveredValue81 = ((com.spire.presentation.packages.sprend)(this)).spr_u2020_;
                     int recoveredValue82 = recoveredValue81.length;
                     if (recoveredValue79 >= recoveredValue82) {
                        long[] recoveredValue83 = ((com.spire.presentation.packages.sprend)(this)).spr_u2021_;
                        long[] recoveredValue84 = com.spire.presentation.packages.sprzra.spr_u257E__u201D_((long[])(recoveredValue83));
                        ((com.spire.presentation.packages.sprend)(this)).spr_u2122_ = recoveredValue84;
                        return;
                     } else {
                        com.spire.presentation.packages.sprycd[] recoveredValue85 = ((com.spire.presentation.packages.sprend)(this)).spr_u2020_;
                        com.spire.presentation.packages.sprycd recoveredValue86 = recoveredValue85[recoveredValue78];
                        com.spire.presentation.packages.sprycd recoveredValue87 = recoveredValue86;
                        int recoveredValue88 = ((com.spire.presentation.packages.sprycd)(recoveredValue86)).spr_u2583_();
                        int recoveredValue89 = recoveredValue78 + (1);
                        byte[] recoveredValue90 = ((com.spire.presentation.packages.sprycd)(recoveredValue87)).spr_u2540_();
                        this.spr_u232D__u06E9_((int)(recoveredValue88), (byte[])(recoveredValue90));
                        int recoveredValue91 = (int)(recoveredValue89);
                        int recoveredValue92 = (int)(recoveredValue89);
                        recoveredValue78 = recoveredValue91;
                        recoveredValue79 = recoveredValue92;
                        continue looprecoveredValue80;
                     }
                  }
               }
            } else {
               byte[] recoveredValue93 = ((com.spire.presentation.packages.sprend)(this)).spr_u203C_;
               this.spr_u232D__u06E9_((int)(0), (byte[])(recoveredValue93));
               com.spire.presentation.packages.sprwcd recoveredValue98 = new com.spire.presentation.packages.sprwcd((long)(((long)((((((com.spire.presentation.packages.sprend)(this)).spr_u2019_) * 8))))));
               byte[] recoveredValue99 = ((com.spire.presentation.packages.sprwcd)(recoveredValue98)).spr_u00A7__u00AC_();
               this.spr_u232D__u06E9_((int)(4), (byte[])(recoveredValue99));
               com.spire.presentation.packages.sprycd[] recoveredValue100 = ((com.spire.presentation.packages.sprend)(this)).spr_u2020_;
               if (recoveredValue100 == null) {
                  long[] recoveredValue101 = ((com.spire.presentation.packages.sprend)(this)).spr_u2021_;
                  long[] recoveredValue102 = com.spire.presentation.packages.sprzra.spr_u257E__u201D_((long[])(recoveredValue101));
                  ((com.spire.presentation.packages.sprend)(this)).spr_u2122_ = recoveredValue102;
                  return;
               } else {
                  int recoveredValue103 = 0;
                  int recoveredValue104 = (int)(recoveredValue103);
                  int recoveredValue105 = (int)(0);
                  looprecoveredValue106: while (true) {
                     com.spire.presentation.packages.sprycd[] recoveredValue107 = ((com.spire.presentation.packages.sprend)(this)).spr_u2020_;
                     int recoveredValue108 = recoveredValue107.length;
                     if (recoveredValue105 >= recoveredValue108) {
                        long[] recoveredValue109 = ((com.spire.presentation.packages.sprend)(this)).spr_u2021_;
                        long[] recoveredValue110 = com.spire.presentation.packages.sprzra.spr_u257E__u201D_((long[])(recoveredValue109));
                        ((com.spire.presentation.packages.sprend)(this)).spr_u2122_ = recoveredValue110;
                        return;
                     } else {
                        com.spire.presentation.packages.sprycd[] recoveredValue111 = ((com.spire.presentation.packages.sprend)(this)).spr_u2020_;
                        com.spire.presentation.packages.sprycd recoveredValue112 = recoveredValue111[recoveredValue104];
                        com.spire.presentation.packages.sprycd recoveredValue113 = recoveredValue112;
                        int recoveredValue114 = ((com.spire.presentation.packages.sprycd)(recoveredValue112)).spr_u2583_();
                        int recoveredValue115 = recoveredValue104 + (1);
                        byte[] recoveredValue116 = ((com.spire.presentation.packages.sprycd)(recoveredValue113)).spr_u2540_();
                        this.spr_u232D__u06E9_((int)(recoveredValue114), (byte[])(recoveredValue116));
                        int recoveredValue117 = (int)(recoveredValue115);
                        int recoveredValue118 = (int)(recoveredValue115);
                        recoveredValue104 = recoveredValue117;
                        recoveredValue105 = recoveredValue118;
                        continue looprecoveredValue106;
                     }
                  }
               }
            }
         } else {
            long[] recoveredValue119 = com.spire.presentation.packages.sprzra.spr_u257E__u201D_((long[])(recoveredValue7));
            ((com.spire.presentation.packages.sprend)(this)).spr_u2021_ = recoveredValue119;
            com.spire.presentation.packages.sprycd[] recoveredValue120 = ((com.spire.presentation.packages.sprend)(this)).spr_u2020_;
            if (recoveredValue120 == null) {
               long[] recoveredValue121 = ((com.spire.presentation.packages.sprend)(this)).spr_u2021_;
               long[] recoveredValue122 = com.spire.presentation.packages.sprzra.spr_u257E__u201D_((long[])(recoveredValue121));
               ((com.spire.presentation.packages.sprend)(this)).spr_u2122_ = recoveredValue122;
               return;
            } else {
               int recoveredValue123 = 0;
               int recoveredValue124 = (int)(recoveredValue123);
               int recoveredValue125 = (int)(0);
               looprecoveredValue126: while (true) {
                  com.spire.presentation.packages.sprycd[] recoveredValue127 = ((com.spire.presentation.packages.sprend)(this)).spr_u2020_;
                  int recoveredValue128 = recoveredValue127.length;
                  if (recoveredValue125 >= recoveredValue128) {
                     long[] recoveredValue129 = ((com.spire.presentation.packages.sprend)(this)).spr_u2021_;
                     long[] recoveredValue130 = com.spire.presentation.packages.sprzra.spr_u257E__u201D_((long[])(recoveredValue129));
                     ((com.spire.presentation.packages.sprend)(this)).spr_u2122_ = recoveredValue130;
                     return;
                  } else {
                     com.spire.presentation.packages.sprycd[] recoveredValue131 = ((com.spire.presentation.packages.sprend)(this)).spr_u2020_;
                     com.spire.presentation.packages.sprycd recoveredValue132 = recoveredValue131[recoveredValue124];
                     com.spire.presentation.packages.sprycd recoveredValue133 = recoveredValue132;
                     int recoveredValue134 = ((com.spire.presentation.packages.sprycd)(recoveredValue132)).spr_u2583_();
                     int recoveredValue135 = recoveredValue124 + (1);
                     byte[] recoveredValue136 = ((com.spire.presentation.packages.sprycd)(recoveredValue133)).spr_u2540_();
                     this.spr_u232D__u06E9_((int)(recoveredValue134), (byte[])(recoveredValue136));
                     int recoveredValue137 = (int)(recoveredValue135);
                     int recoveredValue138 = (int)(recoveredValue135);
                     recoveredValue124 = recoveredValue137;
                     recoveredValue125 = recoveredValue138;
                     continue looprecoveredValue126;
                  }
               }
            }
         }
      }
   }

   private void spr_u2581__u06E9_(java.util.Hashtable arg0) {
      java.util.Enumeration recoveredValue0 = ((java.util.Hashtable)(arg0)).keys();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.util.Vector recoveredValue3 = new java.util.Vector();
      java.util.Vector recoveredValue4 = recoveredValue3;
      java.util.Vector recoveredValue6 = new java.util.Vector();
      java.util.Vector recoveredValue7 = recoveredValue6;
      looprecoveredValue8: while (true) {
         boolean recoveredValue9 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if ((recoveredValue9 ? 1 : 0) == 0) {
            int recoveredValue10 = ((java.util.Vector)(recoveredValue4)).size();
            com.spire.presentation.packages.sprycd[] recoveredValue11 = new com.spire.presentation.packages.sprycd[recoveredValue10];
            ((com.spire.presentation.packages.sprend)(this)).spr_u2020_ = recoveredValue11;
            com.spire.presentation.packages.sprycd[] recoveredValue12 = ((com.spire.presentation.packages.sprend)(this)).spr_u2020_;
            ((java.util.Vector)(recoveredValue4)).copyInto((java.lang.Object[])(recoveredValue12));
            com.spire.presentation.packages.sprycd[] recoveredValue13 = ((com.spire.presentation.packages.sprend)(this)).spr_u2020_;
            com.spire.presentation.packages.sprend.spr_u2326__u21A1_((com.spire.presentation.packages.sprycd[])(recoveredValue13));
            int recoveredValue14 = ((java.util.Vector)(recoveredValue7)).size();
            com.spire.presentation.packages.sprycd[] recoveredValue15 = new com.spire.presentation.packages.sprycd[recoveredValue14];
            ((com.spire.presentation.packages.sprend)(this)).spr_u00A9_ = recoveredValue15;
            com.spire.presentation.packages.sprycd[] recoveredValue16 = ((com.spire.presentation.packages.sprend)(this)).spr_u00A9_;
            ((java.util.Vector)(recoveredValue7)).copyInto((java.lang.Object[])(recoveredValue16));
            com.spire.presentation.packages.sprycd[] recoveredValue17 = ((com.spire.presentation.packages.sprend)(this)).spr_u00A9_;
            com.spire.presentation.packages.sprend.spr_u2326__u21A1_((com.spire.presentation.packages.sprycd[])(recoveredValue17));
            return;
         } else {
            java.lang.Object recoveredValue18 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            java.lang.Integer recoveredValue19 = (java.lang.Integer)(recoveredValue18);
            java.lang.Integer recoveredValue20 = recoveredValue19;
            java.lang.Object recoveredValue21 = ((java.util.Hashtable)(arg0)).get((java.lang.Object)(recoveredValue20));
            byte[] recoveredValue22 = (byte[])(recoveredValue21);
            byte[] recoveredValue23 = (byte[])(recoveredValue22);
            byte[] recoveredValue24 = recoveredValue23;
            int recoveredValue25 = ((java.lang.Integer)(recoveredValue20)).intValue();
            if (recoveredValue25 != 0) {
               int recoveredValue26 = ((java.lang.Integer)(recoveredValue20)).intValue();
               if (recoveredValue26 >= 48) {
                  com.spire.presentation.packages.sprycd recoveredValue29 = new com.spire.presentation.packages.sprycd((int)((((java.lang.Integer)(recoveredValue20)).intValue())), (byte[])(recoveredValue24));
                  ((java.util.Vector)(recoveredValue7)).addElement((java.lang.Object)(recoveredValue29));
                  continue looprecoveredValue8;
               } else {
                  com.spire.presentation.packages.sprycd recoveredValue32 = new com.spire.presentation.packages.sprycd((int)((((java.lang.Integer)(recoveredValue20)).intValue())), (byte[])(recoveredValue24));
                  ((java.util.Vector)(recoveredValue4)).addElement((java.lang.Object)(recoveredValue32));
                  continue looprecoveredValue8;
               }
            } else {
               ((com.spire.presentation.packages.sprend)(this)).spr_u203C_ = recoveredValue24;
               continue looprecoveredValue8;
            }
         }
      }
   }

   private static void spr_u2326__u21A1_(com.spire.presentation.packages.sprycd[] arg0) {
      if (arg0 != null) {
         int recoveredValue0 = 1;
         int recoveredValue1 = (int)(recoveredValue0);
         int recoveredValue2 = (int)(1);
         looprecoveredValue3: while (true) {
            int recoveredValue4 = arg0.length;
            if (recoveredValue2 >= recoveredValue4) {
               return;
            } else {
               com.spire.presentation.packages.sprycd recoveredValue5 = arg0[recoveredValue1];
               com.spire.presentation.packages.sprycd recoveredValue6 = recoveredValue5;
               int recoveredValue7 = recoveredValue1;
               int recoveredValue8 = (int)(recoveredValue7);
               int recoveredValue9 = (int)(recoveredValue1);
               looprecoveredValue10: while (true) {
                  if (recoveredValue9 <= 0) {
                     int recoveredValue11 = recoveredValue1 + (1);
                     ((java.lang.Object[])(arg0))[recoveredValue8] = recoveredValue6;
                     int recoveredValue12 = (int)(recoveredValue11);
                     int recoveredValue13 = (int)(recoveredValue11);
                     recoveredValue1 = recoveredValue12;
                     recoveredValue2 = recoveredValue13;
                     continue looprecoveredValue3;
                  } else {
                     int recoveredValue14 = ((com.spire.presentation.packages.sprycd)(recoveredValue6)).spr_u2583_();
                     int recoveredValue15 = (recoveredValue8 - 1);
                     com.spire.presentation.packages.sprycd recoveredValue16 = arg0[recoveredValue15];
                     int recoveredValue17 = ((com.spire.presentation.packages.sprycd)(recoveredValue16)).spr_u2583_();
                     if (recoveredValue14 >= recoveredValue17) {
                        int recoveredValue18 = recoveredValue1 + (1);
                        ((java.lang.Object[])(arg0))[recoveredValue8] = recoveredValue6;
                        int recoveredValue19 = (int)(recoveredValue18);
                        int recoveredValue20 = (int)(recoveredValue18);
                        recoveredValue1 = recoveredValue19;
                        recoveredValue2 = recoveredValue20;
                        continue looprecoveredValue3;
                     } else {
                        int recoveredValue21 = (recoveredValue8 - 1);
                        com.spire.presentation.packages.sprycd recoveredValue22 = arg0[recoveredValue21];
                        ((java.lang.Object[])(arg0))[recoveredValue8] = recoveredValue22;
                        int recoveredValue23 = (recoveredValue8 - 1);
                        int recoveredValue24 = recoveredValue23;
                        int recoveredValue25 = (int)(recoveredValue24);
                        int recoveredValue26 = (int)(recoveredValue23);
                        recoveredValue8 = recoveredValue25;
                        recoveredValue9 = recoveredValue26;
                        continue looprecoveredValue10;
                     }
                  }
               }
            }
         }
      } else {
         return;
      }
   }
}
