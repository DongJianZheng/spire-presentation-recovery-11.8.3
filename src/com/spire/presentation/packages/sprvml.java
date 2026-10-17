package com.spire.presentation.packages;


import com.spire.presentation.packages.sprfrk;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprhel;
import com.spire.presentation.packages.sprhx;
import com.spire.presentation.packages.spriil;
import com.spire.presentation.packages.sprjod;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpl;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprsap;
import com.spire.presentation.packages.spruaf;
import com.spire.presentation.packages.sprud;
import com.spire.presentation.packages.sprwjl;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;
import java.util.Iterator;
import java.util.Stack;

public class sprvml implements sprpl, sprhx, sprud {
   private static final int spr_u222D_ = 10;
   private static final int spr_u21A1_ = 4;
   private static final int spr_u2328_ = 11;
   private static final int spr_u232E_ = 12;
   private static final int spr_u222B_ = 1024;
   private static final int spr_u21C6_ = 0;
   private static final int spr_u06E9_ = 2;
   private static final int spr_u233A_ = 64;
   private final int[] spr_u222C_;
   private static final int spr_u2326_ = 14;
   private int spr_u2243_;
   private final int[] spr_u2327_;
   private static final int spr_u232B_ = 64;
   private static final int spr_u2339_ = 16;
   private static final int spr_u21A0_ = 32;
   private static final int[] spr_u233B_;
   private static final int spr_u224C_ = 7;
   private final byte[] spr_u232D_;
   private static final int spr_u222E_ = 2;
   private static final int spr_u232C_ = 6;
   private int spr_u224B_;
   private long spr_uFE34_;
   private final byte[] spr_u2042_;
   private final int spr_u2030_;
   private boolean spr_uFE3C_;
   private static final int spr_u2023_ = 8;
   private long spr_u2013_;
   private final spriil spr_uFEFF__u2014_;
   private static final int spr_u00AC_ = 8;
   private static final int spr_uFE3B_ = 7;
   private static final int spr_u203B_ = 1;
   private static final byte[] spr_u00A7_;
   private final Stack spr_u2046_;
   private static final int spr_u2122_ = 5;
   private int spr_u2021_;
   private int spr_u2022_;
   private static final int spr_u00AE_ = 1;
   private final int[] spr_u00A9_;
   private static final String spr_u2019_ = "Already outputting";
   private static final int spr_u00B6_ = 4;
   private static final int spr_u201C_ = 15;
   private static final int spr_u2018_ = 9;
   private static final int spr_u2020_ = 3;
   private int spr_u2026_;
   private static final int spr_u203C_ = 13;
   private static final int spr_u201D_ = 8;
   private final int[] spr_u2031_;

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      return this.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, i, this.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */());
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u2030_;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprsap.spr_u2156__u201C_/* $VF was: spr⅖“ */("kphwl\u000f");
   }

   @Override
   public int spr_u2511__u2013_/* $VF was: spr┑– */(byte[] abyte, int i, int j) {
      if (i > abyte.length - j) {
         throw new sprwjl(sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f&\u0004#\u0005'P1\u00055\u00166\u0002s\u0004<\u001fs\u0003;\u001f!\u0004"));
      }

      if (!this.spr_uFE3C_) {
         this.spr_u2476__u246B_/* $VF was: spr⑶⑫ */(this.spr_u2022_);
      }

      if (j >= 0 && (this.spr_uFE34_ < 0L || j <= this.spr_uFE34_)) {
         int k = j;
         int l = i;
         if (this.spr_u2022_ < 64) {
            int i1 = Math.min(k, 64 - this.spr_u2022_);
            System.arraycopy(this.spr_u232D_, this.spr_u2022_, abyte, l, i1);
            this.spr_u2022_ += i1;
            l += i1;
            k -= i1;
         }

         int k1 = k;

         while (k1 > 0) {
            this.spr_u2593__u244A_/* $VF was: spr▓⑊ */();
            int j1 = Math.min(k, 64);
            System.arraycopy(this.spr_u232D_, 0, abyte, l, j1);
            this.spr_u2022_ += j1;
            l += j1;
            k1 = k -= j1;
         }

         this.spr_uFE34_ -= j;
         return j;
      } else {
         throw new IllegalArgumentException(sprsap.spr_u2156__u201C_/* $VF was: spr⅖“ */("`RZIOZ@_@YGH\t^PHLO\tNLQHUGUG["));
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u25A1__u246B_/* $VF was: spr□⑫ */();
      this.spr_u2022_ = 0;
      this.spr_uFE3C_ = false;
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u232D_, (byte)0);
   }

   public sprvml() {
      this(256);
   }

   @Override
   public sprhx spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprvml(this);
   }

   @Override
   public void spr_u224C__u00AC_/* $VF was: spr≌¬ */(sprhx sprhx) {
      sprvml sprvml = (sprvml)sprhx;
      this.spr_u2013_ = sprvml.spr_u2013_;
      this.spr_u2026_ = sprvml.spr_u2026_;
      this.spr_u2243_ = sprvml.spr_u2243_;
      this.spr_uFE3C_ = sprvml.spr_uFE3C_;
      this.spr_uFE34_ = sprvml.spr_uFE34_;
      this.spr_u2021_ = sprvml.spr_u2021_;
      this.spr_u224B_ = sprvml.spr_u224B_;
      System.arraycopy(sprvml.spr_u2031_, 0, this.spr_u2031_, 0, this.spr_u2031_.length);
      System.arraycopy(sprvml.spr_u2327_, 0, this.spr_u2327_, 0, this.spr_u2327_.length);
      System.arraycopy(sprvml.spr_u222C_, 0, this.spr_u222C_, 0, this.spr_u222C_.length);
      this.spr_u2046_.clear();

      Iterator iterator;
      for (Iterator iterator1 = iterator = sprvml.spr_u2046_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         this.spr_u2046_.push(sproze.spr_u2247__u2021_/* $VF was: spr≇‡ */((int[])iterator.next()));
      }

      System.arraycopy(sprvml.spr_u232D_, 0, this.spr_u232D_, 0, this.spr_u232D_.length);
      this.spr_u2022_ = sprvml.spr_u2022_;
   }

   public sprvml(sprvml sprvml) {
      byte[] abyte1 = new byte[64];
      boolean flag5 = true;
      this.spr_u232D_ = abyte1;
      int[] aint3 = new int[8];
      boolean flag4 = true;
      this.spr_u2327_ = aint3;
      int[] aint2 = new int[8];
      boolean flag3 = true;
      this.spr_u2031_ = aint2;
      int[] aint1 = new int[16];
      boolean flag2 = true;
      this.spr_u00A9_ = aint1;
      int[] aint = new int[16];
      boolean flag1 = true;
      this.spr_u222C_ = aint;
      byte[] abyte = new byte[16];
      boolean flag = true;
      this.spr_u2042_ = abyte;
      this.spr_u2046_ = new Stack();
      this.spr_u2030_ = sprvml.spr_u2030_;
      this.spr_uFEFF__u2014_ = sprvml.spr_uFEFF__u2014_;
      this.spr_u224C__u00AC_/* $VF was: spr≌¬ */(sprvml);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (this.spr_uFE3C_) {
         throw new IllegalStateException("Already outputting");
      }

      if (this.spr_u232D_.length - this.spr_u2022_ == 0) {
         this.spr_u322B__u20E1__u246B_/* $VF was: spr㈫⃡⑫ */(this.spr_u232D_, 0);
         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u232D_, (byte)0);
         this.spr_u2022_ = 0;
      }

      this.spr_u232D_[this.spr_u2022_] = (byte)i;
      this.spr_u2022_++;
   }

   public sprvml(int i, spriil spriil) {
      byte[] abyte1 = new byte[64];
      boolean flag5 = true;
      this.spr_u232D_ = abyte1;
      int[] aint3 = new int[8];
      boolean flag4 = true;
      this.spr_u2327_ = aint3;
      int[] aint2 = new int[8];
      boolean flag3 = true;
      this.spr_u2031_ = aint2;
      int[] aint1 = new int[16];
      boolean flag2 = true;
      this.spr_u00A9_ = aint1;
      int[] aint = new int[16];
      boolean flag1 = true;
      this.spr_u222C_ = aint;
      byte[] abyte = new byte[16];
      boolean flag = true;
      this.spr_u2042_ = abyte;
      this.spr_u2046_ = new Stack();
      this.spr_uFEFF__u2014_ = spriil;
      this.spr_u2030_ = i / 8;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprhel.spr_u2546__u2449_/* $VF was: spr╆⑉ */(this, this.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() * 8, spriil));
      this.spr_u2547__u244A_/* $VF was: spr╇⑊ */(null);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (abyte != null && j != 0) {
         if (this.spr_uFE3C_) {
            throw new IllegalStateException("Already outputting");
         }

         int k = 0;
         if (this.spr_u2022_ != 0) {
            if ((k = 64 - this.spr_u2022_) >= j) {
               System.arraycopy(abyte, i, this.spr_u232D_, this.spr_u2022_, j);
               this.spr_u2022_ += j;
               return;
            }

            System.arraycopy(abyte, i, this.spr_u232D_, this.spr_u2022_, k);
            this.spr_u322B__u20E1__u246B_/* $VF was: spr㈫⃡⑫ */(this.spr_u232D_, 0);
            this.spr_u2022_ = 0;
            sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u232D_, (byte)0);
         }

         int i1 = i + j - 64;

         int l;
         for (int k1 = l = i + k; k1 < i1; k1 = l) {
            int l1 = l;
            l += 64;
            this.spr_u322B__u20E1__u246B_/* $VF was: spr㈫⃡⑫ */(abyte, l1);
         }

         int j1 = j - l;
         System.arraycopy(abyte, l, this.spr_u232D_, 0, i + j1);
         this.spr_u2022_ += i + j1;
      }
   }

   static {
      byte[] aint = new byte[16];
      boolean flag = true;
      aint[0] = 2;
      aint[1] = 6;
      aint[2] = 3;
      aint[3] = 10;
      aint[4] = 7;
      aint[5] = 0;
      aint[6] = 4;
      aint[7] = 13;
      aint[8] = 1;
      aint[9] = 11;
      aint[10] = 12;
      aint[11] = 5;
      aint[12] = 9;
      aint[13] = 14;
      aint[14] = 15;
      aint[15] = 8;
      spr_u00A7_ = (byte[])aint;
      int[] aint__int_array_735_270 = new int[8];
      flag = true;
      aint__int_array_735_270[0] = 1779033703;
      aint__int_array_735_270[1] = -1150833019;
      aint__int_array_735_270[2] = 1013904242;
      aint__int_array_735_270[3] = -1521486534;
      aint__int_array_735_270[4] = 1359893119;
      aint__int_array_735_270[5] = -1694144372;
      aint__int_array_735_270[6] = 528734635;
      aint__int_array_735_270[7] = 1541459225;
      spr_u233B_ = aint__int_array_735_270;
   }

   public void spr_u2547__u244A_/* $VF was: spr╇⑊ */(sprfrk sprfrk) {
      byte[] abyte = sprfrk == null ? null : sprfrk.spr_u2447_/* $VF was: spr⑇ */();
      byte[] abyte1 = sprfrk == null ? null : sprfrk.spr_u2531__u00AC_/* $VF was: spr┱¬ */();
      this.spr_u2504_/* $VF was: spr┄ */();
      if (abyte != null) {
         this.spr_u25A0__u244A_/* $VF was: spr■⑊ */(abyte);
         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte, (byte)0);
      } else if (abyte1 != null) {
         this.spr_u2242__u246B_/* $VF was: spr≂⑫ */();
         this.spr_u2243_ = 32;
         this.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
         this.spr_u257E_/* $VF was: spr╾ */(this.spr_u232D_, 0);
         this.spr_u2594__u246B_/* $VF was: spr▔⑫ */();
         this.spr_u2504_/* $VF was: spr┄ */();
      } else {
         this.spr_u2242__u246B_/* $VF was: spr≂⑫ */();
         this.spr_u2243_ = 0;
      }
   }

   @Override
   public int spr_u2543__u2013_/* $VF was: spr╃– */(byte[] abyte, int i, int j) {
      int k = this.spr_u2511__u2013_/* $VF was: spr┑– */(abyte, i, j);
      this.spr_u2504_/* $VF was: spr┄ */();
      return k;
   }

   public sprvml(int i) {
      this(i > 100 ? i : i * 8, spriil.spr_u2020_);
   }

   @Override
   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return 64;
   }

   private void spr_u322B__u20E1__u246B_(byte[] arg0, int arg1) {
      this.spr_u257C__u244A_((int)(64), (boolean)(((0 & 1) != 0)));
      this.spr_u253B__u246B_((byte[])(arg0), (int)(arg1));
      this.spr_u2500__u2449_();
      int recoveredValue0 = this.spr_u2026_;
      if (recoveredValue0 != 0) {
         return;
      } else {
         this.spr_u2557__u246B_();
         return;
      }
   }

   private /* synthetic */ void spr_u2242__u246B_() {
        System.arraycopy(spr_u233B_, 0, this.spr_u2327_, 0, 8);
    }

   private void spr_u25A1__u246B_() {
      this.spr_u2013_ = 0L;
      this.spr_u2026_ = 0;
      return;
   }

   private void spr_u25A0__u244A_(byte[] arg0) {
      int[] recoveredValue0 = this.spr_u2327_;
      com.spire.presentation.packages.sprpxe.spr_uFE34__u2021_((byte[])(arg0), (int)(0), (int[])(recoveredValue0));
      this.spr_u2243_ = 16;
      return;
   }

   private void spr_u253B__u246B_(byte[] arg0, int arg1) {
      int[] recoveredValue0 = this.spr_u222C_;
      com.spire.presentation.packages.sprpxe.spr_uFE34__u2021_((byte[])(arg0), (int)(arg1), (int[])(recoveredValue0));
      return;
   }

   private void spr_u2476__u246B_(int arg0) {
      this.spr_u257C__u244A_((int)(arg0), (boolean)(true));
      byte[] recoveredValue1 = this.spr_u232D_;
      this.spr_u253B__u246B_((byte[])(recoveredValue1), (int)(0));
      this.spr_u2500__u2449_();
      this.spr_u25A5__u246B_();
      return;
   }

   private void spr_u2594__u246B_() {
      int[] recoveredValue0 = this.spr_u00A9_;
      int[] recoveredValue1 = this.spr_u2327_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue0), (int)(0), (java.lang.Object)(recoveredValue1), (int)(0), (int)(8));
      this.spr_u2243_ = 64;
      return;
   }

   private void spr_u257C__u244A_(int arg0, boolean arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_;
      if (recoveredValue0 != 0) {
         int[] recoveredValue1 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2031_;
         int[] recoveredValue2 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(0), (java.lang.Object)(recoveredValue2), (int)(0), (int)(8));
         int[] recoveredValue3 = com.spire.presentation.packages.sprvml.spr_u233B_;
         int[] recoveredValue4 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue3), (int)(0), (java.lang.Object)(recoveredValue4), (int)(8), (int)(4));
         int[] recoveredValue5 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
         long recoveredValue6 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2013_;
         int recoveredValue7 = (int)(recoveredValue6);
         recoveredValue5[12] = recoveredValue7;
         int[] recoveredValue8 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
         long recoveredValue9 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2013_;
         long recoveredValue10 = (recoveredValue9 >> 32);
         int recoveredValue11 = (int)(recoveredValue10);
         recoveredValue8[13] = recoveredValue11;
         int[] recoveredValue12 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
         recoveredValue12[14] = arg0;
         int[] recoveredValue13 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
         int recoveredValue14 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2243_;
         int recoveredValue15 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_;
         if (recoveredValue15 != 0) {
            int recoveredValue16 = (recoveredValue14 + 0);
            if ((arg1 ? 1 : 0) == 0) {
               int recoveredValue17 = (recoveredValue16 + 0);
               recoveredValue13[15] = recoveredValue17;
               int recoveredValue18 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_;
               int recoveredValue19 = (recoveredValue18 + arg0);
               ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_ = recoveredValue19;
               int recoveredValue20 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_;
               if (recoveredValue20 < 1024) {
                  if ((arg1 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.util.Stack recoveredValue21 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2046_;
                     boolean recoveredValue22 = ((java.util.Stack)(recoveredValue21)).isEmpty();
                     if ((recoveredValue22 ? 1 : 0) == 0) {
                        return;
                     } else {
                        this.spr_u2154__u244A_();
                        return;
                     }
                  }
               } else {
                  this.spr_u2156__u246B_();
                  int[] recoveredValue23 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
                  int recoveredValue24 = recoveredValue23[15];
                  int recoveredValue25 = (recoveredValue24 | 2);
                  recoveredValue23[15] = recoveredValue25;
                  if ((arg1 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.util.Stack recoveredValue26 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2046_;
                     boolean recoveredValue27 = ((java.util.Stack)(recoveredValue26)).isEmpty();
                     if ((recoveredValue27 ? 1 : 0) == 0) {
                        return;
                     } else {
                        this.spr_u2154__u244A_();
                        return;
                     }
                  }
               }
            } else {
               int recoveredValue28 = (recoveredValue16 + 2);
               recoveredValue13[15] = recoveredValue28;
               int recoveredValue29 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_;
               int recoveredValue30 = (recoveredValue29 + arg0);
               ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_ = recoveredValue30;
               int recoveredValue31 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_;
               if (recoveredValue31 < 1024) {
                  if ((arg1 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.util.Stack recoveredValue32 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2046_;
                     boolean recoveredValue33 = ((java.util.Stack)(recoveredValue32)).isEmpty();
                     if ((recoveredValue33 ? 1 : 0) == 0) {
                        return;
                     } else {
                        this.spr_u2154__u244A_();
                        return;
                     }
                  }
               } else {
                  this.spr_u2156__u246B_();
                  int[] recoveredValue34 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
                  int recoveredValue35 = recoveredValue34[15];
                  int recoveredValue36 = (recoveredValue35 | 2);
                  recoveredValue34[15] = recoveredValue36;
                  if ((arg1 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.util.Stack recoveredValue37 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2046_;
                     boolean recoveredValue38 = ((java.util.Stack)(recoveredValue37)).isEmpty();
                     if ((recoveredValue38 ? 1 : 0) == 0) {
                        return;
                     } else {
                        this.spr_u2154__u244A_();
                        return;
                     }
                  }
               }
            }
         } else {
            int recoveredValue39 = (recoveredValue14 + 1);
            if ((arg1 ? 1 : 0) == 0) {
               int recoveredValue40 = (recoveredValue39 + 0);
               recoveredValue13[15] = recoveredValue40;
               int recoveredValue41 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_;
               int recoveredValue42 = (recoveredValue41 + arg0);
               ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_ = recoveredValue42;
               int recoveredValue43 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_;
               if (recoveredValue43 < 1024) {
                  if ((arg1 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.util.Stack recoveredValue44 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2046_;
                     boolean recoveredValue45 = ((java.util.Stack)(recoveredValue44)).isEmpty();
                     if ((recoveredValue45 ? 1 : 0) == 0) {
                        return;
                     } else {
                        this.spr_u2154__u244A_();
                        return;
                     }
                  }
               } else {
                  this.spr_u2156__u246B_();
                  int[] recoveredValue46 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
                  int recoveredValue47 = recoveredValue46[15];
                  int recoveredValue48 = (recoveredValue47 | 2);
                  recoveredValue46[15] = recoveredValue48;
                  if ((arg1 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.util.Stack recoveredValue49 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2046_;
                     boolean recoveredValue50 = ((java.util.Stack)(recoveredValue49)).isEmpty();
                     if ((recoveredValue50 ? 1 : 0) == 0) {
                        return;
                     } else {
                        this.spr_u2154__u244A_();
                        return;
                     }
                  }
               }
            } else {
               int recoveredValue51 = (recoveredValue39 + 2);
               recoveredValue13[15] = recoveredValue51;
               int recoveredValue52 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_;
               int recoveredValue53 = (recoveredValue52 + arg0);
               ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_ = recoveredValue53;
               int recoveredValue54 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_;
               if (recoveredValue54 < 1024) {
                  if ((arg1 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.util.Stack recoveredValue55 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2046_;
                     boolean recoveredValue56 = ((java.util.Stack)(recoveredValue55)).isEmpty();
                     if ((recoveredValue56 ? 1 : 0) == 0) {
                        return;
                     } else {
                        this.spr_u2154__u244A_();
                        return;
                     }
                  }
               } else {
                  this.spr_u2156__u246B_();
                  int[] recoveredValue57 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
                  int recoveredValue58 = recoveredValue57[15];
                  int recoveredValue59 = (recoveredValue58 | 2);
                  recoveredValue57[15] = recoveredValue59;
                  if ((arg1 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.util.Stack recoveredValue60 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2046_;
                     boolean recoveredValue61 = ((java.util.Stack)(recoveredValue60)).isEmpty();
                     if ((recoveredValue61 ? 1 : 0) == 0) {
                        return;
                     } else {
                        this.spr_u2154__u244A_();
                        return;
                     }
                  }
               }
            }
         }
      } else {
         int[] recoveredValue62 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2327_;
         int[] recoveredValue63 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue62), (int)(0), (java.lang.Object)(recoveredValue63), (int)(0), (int)(8));
         int[] recoveredValue64 = com.spire.presentation.packages.sprvml.spr_u233B_;
         int[] recoveredValue65 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue64), (int)(0), (java.lang.Object)(recoveredValue65), (int)(8), (int)(4));
         int[] recoveredValue66 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
         long recoveredValue67 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2013_;
         int recoveredValue68 = (int)(recoveredValue67);
         recoveredValue66[12] = recoveredValue68;
         int[] recoveredValue69 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
         long recoveredValue70 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2013_;
         long recoveredValue71 = (recoveredValue70 >> 32);
         int recoveredValue72 = (int)(recoveredValue71);
         recoveredValue69[13] = recoveredValue72;
         int[] recoveredValue73 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
         recoveredValue73[14] = arg0;
         int[] recoveredValue74 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
         int recoveredValue75 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2243_;
         int recoveredValue76 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_;
         if (recoveredValue76 != 0) {
            int recoveredValue77 = (recoveredValue75 + 0);
            if ((arg1 ? 1 : 0) == 0) {
               int recoveredValue78 = (recoveredValue77 + 0);
               recoveredValue74[15] = recoveredValue78;
               int recoveredValue79 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_;
               int recoveredValue80 = (recoveredValue79 + arg0);
               ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_ = recoveredValue80;
               int recoveredValue81 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_;
               if (recoveredValue81 < 1024) {
                  if ((arg1 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.util.Stack recoveredValue82 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2046_;
                     boolean recoveredValue83 = ((java.util.Stack)(recoveredValue82)).isEmpty();
                     if ((recoveredValue83 ? 1 : 0) == 0) {
                        return;
                     } else {
                        this.spr_u2154__u244A_();
                        return;
                     }
                  }
               } else {
                  this.spr_u2156__u246B_();
                  int[] recoveredValue84 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
                  int recoveredValue85 = recoveredValue84[15];
                  int recoveredValue86 = (recoveredValue85 | 2);
                  recoveredValue84[15] = recoveredValue86;
                  if ((arg1 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.util.Stack recoveredValue87 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2046_;
                     boolean recoveredValue88 = ((java.util.Stack)(recoveredValue87)).isEmpty();
                     if ((recoveredValue88 ? 1 : 0) == 0) {
                        return;
                     } else {
                        this.spr_u2154__u244A_();
                        return;
                     }
                  }
               }
            } else {
               int recoveredValue89 = (recoveredValue77 + 2);
               recoveredValue74[15] = recoveredValue89;
               int recoveredValue90 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_;
               int recoveredValue91 = (recoveredValue90 + arg0);
               ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_ = recoveredValue91;
               int recoveredValue92 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_;
               if (recoveredValue92 < 1024) {
                  if ((arg1 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.util.Stack recoveredValue93 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2046_;
                     boolean recoveredValue94 = ((java.util.Stack)(recoveredValue93)).isEmpty();
                     if ((recoveredValue94 ? 1 : 0) == 0) {
                        return;
                     } else {
                        this.spr_u2154__u244A_();
                        return;
                     }
                  }
               } else {
                  this.spr_u2156__u246B_();
                  int[] recoveredValue95 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
                  int recoveredValue96 = recoveredValue95[15];
                  int recoveredValue97 = (recoveredValue96 | 2);
                  recoveredValue95[15] = recoveredValue97;
                  if ((arg1 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.util.Stack recoveredValue98 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2046_;
                     boolean recoveredValue99 = ((java.util.Stack)(recoveredValue98)).isEmpty();
                     if ((recoveredValue99 ? 1 : 0) == 0) {
                        return;
                     } else {
                        this.spr_u2154__u244A_();
                        return;
                     }
                  }
               }
            }
         } else {
            int recoveredValue100 = (recoveredValue75 + 1);
            if ((arg1 ? 1 : 0) == 0) {
               int recoveredValue101 = (recoveredValue100 + 0);
               recoveredValue74[15] = recoveredValue101;
               int recoveredValue102 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_;
               int recoveredValue103 = (recoveredValue102 + arg0);
               ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_ = recoveredValue103;
               int recoveredValue104 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_;
               if (recoveredValue104 < 1024) {
                  if ((arg1 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.util.Stack recoveredValue105 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2046_;
                     boolean recoveredValue106 = ((java.util.Stack)(recoveredValue105)).isEmpty();
                     if ((recoveredValue106 ? 1 : 0) == 0) {
                        return;
                     } else {
                        this.spr_u2154__u244A_();
                        return;
                     }
                  }
               } else {
                  this.spr_u2156__u246B_();
                  int[] recoveredValue107 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
                  int recoveredValue108 = recoveredValue107[15];
                  int recoveredValue109 = (recoveredValue108 | 2);
                  recoveredValue107[15] = recoveredValue109;
                  if ((arg1 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.util.Stack recoveredValue110 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2046_;
                     boolean recoveredValue111 = ((java.util.Stack)(recoveredValue110)).isEmpty();
                     if ((recoveredValue111 ? 1 : 0) == 0) {
                        return;
                     } else {
                        this.spr_u2154__u244A_();
                        return;
                     }
                  }
               }
            } else {
               int recoveredValue112 = (recoveredValue100 + 2);
               recoveredValue74[15] = recoveredValue112;
               int recoveredValue113 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_;
               int recoveredValue114 = (recoveredValue113 + arg0);
               ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_ = recoveredValue114;
               int recoveredValue115 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_;
               if (recoveredValue115 < 1024) {
                  if ((arg1 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.util.Stack recoveredValue116 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2046_;
                     boolean recoveredValue117 = ((java.util.Stack)(recoveredValue116)).isEmpty();
                     if ((recoveredValue117 ? 1 : 0) == 0) {
                        return;
                     } else {
                        this.spr_u2154__u244A_();
                        return;
                     }
                  }
               } else {
                  this.spr_u2156__u246B_();
                  int[] recoveredValue118 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
                  int recoveredValue119 = recoveredValue118[15];
                  int recoveredValue120 = (recoveredValue119 | 2);
                  recoveredValue118[15] = recoveredValue120;
                  if ((arg1 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.util.Stack recoveredValue121 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2046_;
                     boolean recoveredValue122 = ((java.util.Stack)(recoveredValue121)).isEmpty();
                     if ((recoveredValue122 ? 1 : 0) == 0) {
                        return;
                     } else {
                        this.spr_u2154__u244A_();
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u2593__u244A_() {
      long recoveredValue0 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2013_;
      long recoveredValue1 = (recoveredValue0 + 1L);
      ((com.spire.presentation.packages.sprvml)(this)).spr_u2013_ = recoveredValue1;
      int[] recoveredValue2 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2031_;
      int[] recoveredValue3 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue2), (int)(0), (java.lang.Object)(recoveredValue3), (int)(0), (int)(8));
      int[] recoveredValue4 = com.spire.presentation.packages.sprvml.spr_u233B_;
      int[] recoveredValue5 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(0), (java.lang.Object)(recoveredValue5), (int)(8), (int)(4));
      int[] recoveredValue6 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      long recoveredValue7 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2013_;
      int recoveredValue8 = (int)(recoveredValue7);
      recoveredValue6[12] = recoveredValue8;
      int[] recoveredValue9 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      long recoveredValue10 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2013_;
      long recoveredValue11 = (recoveredValue10 >> 32);
      int recoveredValue12 = (int)(recoveredValue11);
      recoveredValue9[13] = recoveredValue12;
      int[] recoveredValue13 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int recoveredValue14 = ((com.spire.presentation.packages.sprvml)(this)).spr_u224B_;
      recoveredValue13[14] = recoveredValue14;
      int[] recoveredValue15 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int recoveredValue16 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2021_;
      recoveredValue15[15] = recoveredValue16;
      this.spr_u2500__u2449_();
      return;
   }

   private void spr_u2154__u244A_() {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int recoveredValue1 = recoveredValue0[15];
      int recoveredValue2 = (recoveredValue1 | 8);
      recoveredValue0[15] = recoveredValue2;
      int[] recoveredValue3 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int recoveredValue4 = recoveredValue3[15];
      ((com.spire.presentation.packages.sprvml)(this)).spr_u2021_ = recoveredValue4;
      int[] recoveredValue5 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int recoveredValue6 = recoveredValue5[14];
      ((com.spire.presentation.packages.sprvml)(this)).spr_u224B_ = recoveredValue6;
      ((com.spire.presentation.packages.sprvml)(this)).spr_u2013_ = 0L;
      ((com.spire.presentation.packages.sprvml)(this)).spr_uFE3C_ = ((1 & 1) != 0);
      ((com.spire.presentation.packages.sprvml)(this)).spr_uFE34_ = -1L;
      int[] recoveredValue7 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int[] recoveredValue8 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2031_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue7), (int)(0), (java.lang.Object)(recoveredValue8), (int)(0), (int)(8));
      return;
   }

   private void spr_u2156__u246B_() {
      long recoveredValue0 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2013_;
      long recoveredValue1 = (recoveredValue0 + 1L);
      ((com.spire.presentation.packages.sprvml)(this)).spr_u2013_ = recoveredValue1;
      ((com.spire.presentation.packages.sprvml)(this)).spr_u2026_ = 0;
      return;
   }

   private void spr_u2500__u2449_() {
      this.spr_u21A1__u246B_();
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 6) {
            this.spr_u2585__u246B_();
            this.spr_u25D0__u244A_();
            return;
         } else {
            int recoveredValue4 = recoveredValue1 + (1);
            this.spr_u2585__u246B_();
            this.spr_u2539__u246B_();
            int recoveredValue5 = (int)(recoveredValue4);
            int recoveredValue6 = (int)(recoveredValue4);
            recoveredValue1 = recoveredValue5;
            recoveredValue2 = recoveredValue6;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u25A5__u246B_() {
      com.spire.presentation.packages.sprvml recoveredValue0 = (com.spire.presentation.packages.sprvml)(this);
      looprecoveredValue1: while (true) {
         java.util.Stack recoveredValue2 = ((com.spire.presentation.packages.sprvml)(recoveredValue0)).spr_u2046_;
         boolean recoveredValue3 = ((java.util.Stack)(recoveredValue2)).isEmpty();
         if ((recoveredValue3 ? 1 : 0) != 0) {
            return;
         } else {
            java.util.Stack recoveredValue4 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2046_;
            java.lang.Object recoveredValue5 = ((java.util.Stack)(recoveredValue4)).pop();
            int[] recoveredValue6 = (int[])(recoveredValue5);
            int[] recoveredValue7 = (int[])(recoveredValue6);
            int[] recoveredValue8 = ((com.spire.presentation.packages.sprvml)(this)).spr_u222C_;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue7), (int)(0), (java.lang.Object)(recoveredValue8), (int)(0), (int)(8));
            int[] recoveredValue9 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2031_;
            int[] recoveredValue10 = ((com.spire.presentation.packages.sprvml)(this)).spr_u222C_;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue9), (int)(0), (java.lang.Object)(recoveredValue10), (int)(8), (int)(8));
            this.spr_u2555__u246B_();
            java.util.Stack recoveredValue11 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2046_;
            boolean recoveredValue12 = ((java.util.Stack)(recoveredValue11)).isEmpty();
            if ((recoveredValue12 ? 1 : 0) == 0) {
               this.spr_u2500__u2449_();
               com.spire.presentation.packages.sprvml recoveredValue13 = (com.spire.presentation.packages.sprvml)(this);
               recoveredValue0 = recoveredValue13;
               continue looprecoveredValue1;
            } else {
               this.spr_u2154__u244A_();
               this.spr_u2500__u2449_();
               com.spire.presentation.packages.sprvml recoveredValue14 = (com.spire.presentation.packages.sprvml)(this);
               recoveredValue0 = recoveredValue14;
               continue looprecoveredValue1;
            }
         }
      }
   }

   private void spr_u2557__u246B_() {
      long recoveredValue0 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2013_;
      long recoveredValue1 = recoveredValue0;
      long recoveredValue2 = (long)(recoveredValue1);
      long recoveredValue3 = (long)(recoveredValue0);
      looprecoveredValue4: while (true) {
         int recoveredValue5 = (recoveredValue3 > 0L ? 1 : recoveredValue3 == 0L ? 0 : -1);
         if (recoveredValue5 <= 0) {
            java.util.Stack recoveredValue6 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2046_;
            int[] recoveredValue7 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2031_;
            int[] recoveredValue8 = com.spire.presentation.packages.sproze.spr_u250E__u2021_((int[])(recoveredValue7), (int)(8));
            java.lang.Object recoveredValue9 = ((java.util.Stack)(recoveredValue6)).push((java.lang.Object)(recoveredValue8));
            return;
         } else {
            long recoveredValue10 = (recoveredValue2 & 1L);
            int recoveredValue11 = (recoveredValue10 > 1L ? 1 : recoveredValue10 == 1L ? 0 : -1);
            if (recoveredValue11 != 0) {
               java.util.Stack recoveredValue12 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2046_;
               java.lang.Object recoveredValue13 = ((java.util.Stack)(recoveredValue12)).pop();
               int[] recoveredValue14 = (int[])(recoveredValue13);
               int[] recoveredValue15 = (int[])(recoveredValue14);
               int[] recoveredValue16 = ((com.spire.presentation.packages.sprvml)(this)).spr_u222C_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue15), (int)(0), (java.lang.Object)(recoveredValue16), (int)(0), (int)(8));
               int[] recoveredValue17 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2031_;
               int[] recoveredValue18 = ((com.spire.presentation.packages.sprvml)(this)).spr_u222C_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue17), (int)(0), (java.lang.Object)(recoveredValue18), (int)(8), (int)(8));
               this.spr_u2555__u246B_();
               this.spr_u2500__u2449_();
               long recoveredValue19 = (recoveredValue2 >> 1);
               long recoveredValue20 = recoveredValue19;
               long recoveredValue21 = (long)(recoveredValue20);
               long recoveredValue22 = (long)(recoveredValue19);
               recoveredValue2 = recoveredValue21;
               recoveredValue3 = recoveredValue22;
               continue looprecoveredValue4;
            } else {
               java.util.Stack recoveredValue23 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2046_;
               int[] recoveredValue24 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2031_;
               int[] recoveredValue25 = com.spire.presentation.packages.sproze.spr_u250E__u2021_((int[])(recoveredValue24), (int)(8));
               java.lang.Object recoveredValue26 = ((java.util.Stack)(recoveredValue23)).push((java.lang.Object)(recoveredValue25));
               return;
            }
         }
      }
   }

   private void spr_u2555__u246B_() {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2327_;
      int[] recoveredValue1 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue0), (int)(0), (java.lang.Object)(recoveredValue1), (int)(0), (int)(8));
      int[] recoveredValue2 = com.spire.presentation.packages.sprvml.spr_u233B_;
      int[] recoveredValue3 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue2), (int)(0), (java.lang.Object)(recoveredValue3), (int)(8), (int)(4));
      int[] recoveredValue4 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      recoveredValue4[12] = 0;
      int[] recoveredValue5 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      recoveredValue5[13] = 0;
      int[] recoveredValue6 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      recoveredValue6[14] = 64;
      int[] recoveredValue7 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int recoveredValue8 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2243_;
      int recoveredValue9 = (recoveredValue8 | 4);
      recoveredValue7[15] = recoveredValue9;
      return;
   }

   private void spr_u2585__u246B_() {
      this.spr_u203B__u246B_((int)(0), (int)(0), (int)(4), (int)(8), (int)(12));
      this.spr_u203B__u246B_((int)(1), (int)(1), (int)(5), (int)(9), (int)(13));
      this.spr_u203B__u246B_((int)(2), (int)(2), (int)(6), (int)(10), (int)(14));
      this.spr_u203B__u246B_((int)(3), (int)(3), (int)(7), (int)(11), (int)(15));
      this.spr_u203B__u246B_((int)(4), (int)(0), (int)(5), (int)(10), (int)(15));
      this.spr_u203B__u246B_((int)(5), (int)(1), (int)(6), (int)(11), (int)(12));
      this.spr_u203B__u246B_((int)(6), (int)(2), (int)(7), (int)(8), (int)(13));
      this.spr_u203B__u246B_((int)(7), (int)(3), (int)(4), (int)(9), (int)(14));
      return;
   }

   private void spr_u21A1__u246B_() {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         byte[] recoveredValue4 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2042_;
         int recoveredValue5 = recoveredValue4.length;
         if (recoveredValue2 >= recoveredValue5) {
            return;
         } else {
            byte[] recoveredValue6 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2042_;
            recoveredValue6[recoveredValue1] = (byte)(recoveredValue1);
            int recoveredValue7 = (recoveredValue1 + 1);
            byte recoveredValue8 = (byte)(recoveredValue7);
            byte recoveredValue9 = recoveredValue8;
            int recoveredValue10 = (int)(recoveredValue9);
            int recoveredValue11 = (int)(recoveredValue8);
            recoveredValue1 = recoveredValue10;
            recoveredValue2 = recoveredValue11;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u203B__u246B_(int arg0, int arg1, int arg2, int arg3, int arg4) {
      int recoveredValue0 = (arg0 << 1);
      int recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int recoveredValue3 = recoveredValue2[arg1];
      int[] recoveredValue4 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int recoveredValue5 = recoveredValue4[arg2];
      int[] recoveredValue6 = ((com.spire.presentation.packages.sprvml)(this)).spr_u222C_;
      byte[] recoveredValue7 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2042_;
      byte recoveredValue8 = recoveredValue7[recoveredValue1];
      int recoveredValue9 = recoveredValue1 + (1);
      int recoveredValue10 = recoveredValue6[recoveredValue8];
      int recoveredValue11 = (recoveredValue5 + recoveredValue10);
      int recoveredValue12 = (recoveredValue3 + recoveredValue11);
      recoveredValue2[arg1] = recoveredValue12;
      int[] recoveredValue13 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int[] recoveredValue14 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int recoveredValue15 = recoveredValue14[arg4];
      int[] recoveredValue16 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int recoveredValue17 = recoveredValue16[arg1];
      int recoveredValue18 = (recoveredValue15 ^ recoveredValue17);
      int recoveredValue19 = com.spire.presentation.packages.spruaf.spr_u2550__u201D_((int)(recoveredValue18), (int)(16));
      recoveredValue13[arg4] = recoveredValue19;
      int[] recoveredValue20 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int recoveredValue21 = recoveredValue20[arg3];
      int[] recoveredValue22 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int recoveredValue23 = recoveredValue22[arg4];
      int recoveredValue24 = (recoveredValue21 + recoveredValue23);
      recoveredValue20[arg3] = recoveredValue24;
      int[] recoveredValue25 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int[] recoveredValue26 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int recoveredValue27 = recoveredValue26[arg2];
      int[] recoveredValue28 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int recoveredValue29 = recoveredValue28[arg3];
      int recoveredValue30 = (recoveredValue27 ^ recoveredValue29);
      int recoveredValue31 = com.spire.presentation.packages.spruaf.spr_u2550__u201D_((int)(recoveredValue30), (int)(12));
      recoveredValue25[arg2] = recoveredValue31;
      int[] recoveredValue32 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int recoveredValue33 = recoveredValue32[arg1];
      int[] recoveredValue34 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int recoveredValue35 = recoveredValue34[arg2];
      int[] recoveredValue36 = ((com.spire.presentation.packages.sprvml)(this)).spr_u222C_;
      byte[] recoveredValue37 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2042_;
      byte recoveredValue38 = recoveredValue37[recoveredValue9];
      int recoveredValue39 = recoveredValue36[recoveredValue38];
      int recoveredValue40 = (recoveredValue35 + recoveredValue39);
      int recoveredValue41 = (recoveredValue33 + recoveredValue40);
      recoveredValue32[arg1] = recoveredValue41;
      int[] recoveredValue42 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int[] recoveredValue43 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int recoveredValue44 = recoveredValue43[arg4];
      int[] recoveredValue45 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int recoveredValue46 = recoveredValue45[arg1];
      int recoveredValue47 = (recoveredValue44 ^ recoveredValue46);
      int recoveredValue48 = com.spire.presentation.packages.spruaf.spr_u2550__u201D_((int)(recoveredValue47), (int)(8));
      recoveredValue42[arg4] = recoveredValue48;
      int[] recoveredValue49 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int recoveredValue50 = recoveredValue49[arg3];
      int[] recoveredValue51 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int recoveredValue52 = recoveredValue51[arg4];
      int recoveredValue53 = (recoveredValue50 + recoveredValue52);
      recoveredValue49[arg3] = recoveredValue53;
      int[] recoveredValue54 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int[] recoveredValue55 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int recoveredValue56 = recoveredValue55[arg2];
      int[] recoveredValue57 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
      int recoveredValue58 = recoveredValue57[arg3];
      int recoveredValue59 = (recoveredValue56 ^ recoveredValue58);
      int recoveredValue60 = com.spire.presentation.packages.spruaf.spr_u2550__u201D_((int)(recoveredValue59), (int)(7));
      recoveredValue54[arg2] = recoveredValue60;
      return;
   }

   private void spr_u25D0__u244A_() {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprvml)(this)).spr_uFE3C_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         int recoveredValue1 = 0;
         int recoveredValue2 = (int)(recoveredValue1);
         int recoveredValue3 = (int)(0);
         looprecoveredValue4: while (true) {
            if (recoveredValue3 >= 8) {
               return;
            } else {
               int[] recoveredValue5 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2031_;
               int[] recoveredValue6 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
               int recoveredValue7 = recoveredValue6[recoveredValue2];
               int[] recoveredValue8 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
               int recoveredValue9 = (recoveredValue2 + 8);
               int recoveredValue10 = recoveredValue8[recoveredValue9];
               int recoveredValue11 = (recoveredValue7 ^ recoveredValue10);
               int recoveredValue12 = recoveredValue2 + (1);
               recoveredValue5[recoveredValue2] = recoveredValue11;
               int recoveredValue13 = (int)(recoveredValue12);
               int recoveredValue14 = (int)(recoveredValue12);
               recoveredValue2 = recoveredValue13;
               recoveredValue3 = recoveredValue14;
               continue looprecoveredValue4;
            }
         }
      } else {
         int recoveredValue15 = 0;
         int recoveredValue16 = (int)(recoveredValue15);
         int recoveredValue17 = (int)(0);
         looprecoveredValue18: while (true) {
            if (recoveredValue17 >= 8) {
               int[] recoveredValue19 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
               byte[] recoveredValue20 = ((com.spire.presentation.packages.sprvml)(this)).spr_u232D_;
               com.spire.presentation.packages.sprpxe.spr_u2440__u201D_((int[])(recoveredValue19), (byte[])(recoveredValue20), (int)(0));
               ((com.spire.presentation.packages.sprvml)(this)).spr_u2022_ = 0;
               return;
            } else {
               int[] recoveredValue21 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
               int recoveredValue22 = recoveredValue21[recoveredValue16];
               int[] recoveredValue23 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
               int recoveredValue24 = (recoveredValue16 + 8);
               int recoveredValue25 = recoveredValue23[recoveredValue24];
               int recoveredValue26 = (recoveredValue22 ^ recoveredValue25);
               recoveredValue21[recoveredValue16] = recoveredValue26;
               int[] recoveredValue27 = ((com.spire.presentation.packages.sprvml)(this)).spr_u00A9_;
               int recoveredValue28 = (recoveredValue16 + 8);
               int recoveredValue29 = recoveredValue27[recoveredValue28];
               int[] recoveredValue30 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2031_;
               int recoveredValue31 = recoveredValue30[recoveredValue16];
               int recoveredValue32 = (recoveredValue29 ^ recoveredValue31);
               int recoveredValue33 = recoveredValue16 + (1);
               recoveredValue27[recoveredValue28] = recoveredValue32;
               int recoveredValue34 = (int)(recoveredValue33);
               int recoveredValue35 = (int)(recoveredValue33);
               recoveredValue16 = recoveredValue34;
               recoveredValue17 = recoveredValue35;
               continue looprecoveredValue18;
            }
         }
      }
   }

   private void spr_u2539__u246B_() {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         byte[] recoveredValue4 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2042_;
         int recoveredValue5 = recoveredValue4.length;
         if (recoveredValue2 >= recoveredValue5) {
            return;
         } else {
            byte[] recoveredValue6 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2042_;
            byte[] recoveredValue7 = com.spire.presentation.packages.sprvml.spr_u00A7_;
            byte[] recoveredValue8 = ((com.spire.presentation.packages.sprvml)(this)).spr_u2042_;
            byte recoveredValue9 = recoveredValue8[recoveredValue1];
            byte recoveredValue10 = recoveredValue7[recoveredValue9];
            recoveredValue6[recoveredValue1] = recoveredValue10;
            int recoveredValue11 = (recoveredValue1 + 1);
            byte recoveredValue12 = (byte)(recoveredValue11);
            byte recoveredValue13 = recoveredValue12;
            int recoveredValue14 = (int)(recoveredValue13);
            int recoveredValue15 = (int)(recoveredValue12);
            recoveredValue1 = recoveredValue14;
            recoveredValue2 = recoveredValue15;
            continue looprecoveredValue3;
         }
      }
   }
}
