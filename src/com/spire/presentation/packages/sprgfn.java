package com.spire.presentation.packages;

@sprtea
public final class sprgfn {
   @sprtea
   public int spr_uFE34_;
   @sprtea
   public int spr_u2042_;
   private static final int spr_u2030_ = 8;
   private static final int spr_uFE3C_ = 7;
   private static final int spr_u2023_ = 6;
   private static final int spr_u2013_ = 4;
   private static final int spr_uFEFF__u2014_ = 8;
   private static final int spr_u00AC_ = 32;
   private static final int spr_uFE3B_ = 10;
   private static final int spr_u203B_ = 12;
   @sprtea
   public long spr_u00A7_;
   @sprtea
   public int spr_u2046_;
   @sprtea
   public sprzfn spr_u2122_;
   @sprtea
   public spracn spr_u2021_;
   private static final int spr_u2022_ = 2;
   @sprtea
   public long[] spr_u00AE_;
   private boolean spr_u00A9_;
   private static final int spr_u2019_ = 9;
   private static final int spr_u00B6_ = 13;
   private static byte[] spr_u201C_;
   private static final int spr_u2018_ = 11;
   @sprtea
   public int spr_u2020_;
   private static final int spr_u2026_ = 1;
   private static final int spr_u203C_ = 5;
   private static final int spr_u201D_ = 3;
   private static final int spr_u2031_ = 0;

   @sprtea
   public int spr_u2505__u2505_/* $VF was: spr┅┅ */(spracn spracn) {
      return this.spr_u2122_.spr_u222D__u2505_/* $VF was: spr∭┅ */();
   }

   public sprgfn() {
      long[] along = new long[1];
      boolean flag = true;
      this.spr_u00AE_ = along;
      this.spr_u00A9_ = true;
   }

   @sprtea
   public int spr_u2502__u00AE_/* $VF was: spr│® */() {
      if (this.spr_u2122_ != null) {
         this.spr_u2122_.spr_u25CF__u2505_/* $VF was: spr●┅ */();
      }

      this.spr_u2122_ = null;
      return 0;
   }

   @sprtea
   public boolean spr_u251A__u2505_/* $VF was: spr┚┅ */() {
      return this.spr_u00A9_;
   }

   @sprtea
   public int spr_u244A__u2503_/* $VF was: spr⑊┃ */(byte[] abyte) {
      int i = 0;
      int j = abyte.length;
      if (this.spr_u2020_ != 6) {
         throw new sprurca(sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u0013+\u00028\ny\u0002+\u00156\u0015w"));
      }

      if (sprggn.spr_u222C__u2505_/* $VF was: spr∬┅ */(1L, abyte, 0, abyte.length) != this.spr_u2021_.spr_u2022_) {
         return -3;
      }

      this.spr_u2021_.spr_u2022_ = sprggn.spr_u222C__u2505_/* $VF was: spr∬┅ */(0L, null, 0, 0);
      if (j >= 1 << this.spr_u2046_) {
         j = (1 << this.spr_u2046_) - 1;
         i = abyte.length - j;
      }

      this.spr_u2122_.spr_u2588__u2504_/* $VF was: spr█┄ */(abyte, i, j);
      this.spr_u2020_ = 7;
      return 0;
   }

   @sprtea
   public int spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2021_.spr_u2019_ = this.spr_u2021_.spr_u00AE_ = 0L;
      this.spr_u2021_.spr_u201D_ = null;
      this.spr_u2020_ = this.spr_u251A__u2505_/* $VF was: spr┚┅ */() ? 0 : 7;
      this.spr_u2122_.spr_u2122__u2504_/* $VF was: spr™┄ */(null);
      return 0;
   }

   @sprtea
   public int spr_u322C__u20DD__u2503_/* $VF was: spr㈬⃝┃ */(int i) {
      int l = i;
      if (this.spr_u2021_.spr_u00A9_ == null) {
         throw new sprurca(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u0003\f\u0018\b/\t\u000b\u001a\b\u000eM\u0015\u001e\\\u0003\t\u0001\u0010C\\"));
      }

      l = l == 4 ? -5 : 0;
      int j = -5;
      sprgfn sprgfn = this;

      label156: {
         label146:
         while (true) {
            label158: {
               label159: {
                  label160: {
                     label161: {
                        switch (sprgfn.spr_u2020_) {
                           case 0:

                              if (this.spr_u2021_.spr_u2020_ == 0) {
                                 return j;
                              }

                              j = l;
                              this.spr_u2021_.spr_u2020_--;
                              this.spr_u2021_.spr_u2019_++;
                              if (((this.spr_u2042_ = this.spr_u2021_.spr_u00A9_[this.spr_u2021_.spr_u2018_++] & 255) & 15) != 8) {
                                 this.spr_u2020_ = 13;
                                 spracn spracn = this.spr_u2021_;
                                 String s = sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                                    ",\t2\t6\u00107G:\b4\u0017+\u0002*\u00140\b7G4\u0002-\u000f6\u0003yOi\u001f\"Wc?k\u001ap"
                                 );
                                 Object[] aobject1 = new Object[1];
                                 boolean flag = true;
                                 aobject1[0] = this.spr_u2042_;
                                 spracn.spr_u201D_ = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject1);
                                 sprgfn = this;
                                 this.spr_uFE34_ = 5;
                                 continue;
                              } else if ((this.spr_u2042_ >> 4) + 8 > this.spr_u2046_) {
                                 this.spr_u2020_ = 13;
                                 spracn spracnx = this.spr_u2021_;
                                 String s1 = sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                                    "\u0015\u0003\n\f\u0010\u0004\u0018M\u000b\u0004\u0012\t\u0013\u001a\\\u001e\u0015\u0017\u0019MT\u0016L\u0010U"
                                 );
                                 Object[] aobject = new Object[1];
                                 boolean flag1 = true;
                                 aobject[0] = (this.spr_u2042_ >> 4) + 8;
                                 spracnx.spr_u201D_ = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
                                 sprgfn = this;
                                 this.spr_uFE34_ = 5;
                                 continue;
                              } else {
                                 this.spr_u2020_ = 1;
                              }
                           case 1:
                              if (this.spr_u2021_.spr_u2020_ == 0) {
                                 return j;
                              }

                              j = l;
                              this.spr_u2021_.spr_u2020_--;
                              this.spr_u2021_.spr_u2019_++;
                              int k = this.spr_u2021_.spr_u00A9_[this.spr_u2021_.spr_u2018_++] & 255 & 0xFF;
                              if (((this.spr_u2042_ << 8) + k) % 31 != 0) {
                                 sprgfn = this;
                                 this.spr_u2020_ = 13;
                                 this.spr_u2021_.spr_u201D_ = "incorrect header check";
                                 this.spr_uFE34_ = 5;
                                 continue;
                              } else if ((k & 32) == 0) {
                                 sprgfn = this;
                                 this.spr_u2020_ = 7;
                                 continue;
                              } else {
                                 this.spr_u2020_ = 2;
                              }
                           case 2:
                              break label161;
                           case 3:
                              break label159;
                           case 4:
                              break label146;
                           case 5:
                              break label156;
                           case 6:
                              this.spr_u2020_ = 13;
                              this.spr_u2021_.spr_u201D_ = "need dictionary";
                              this.spr_uFE34_ = 0;
                              return -2;
                           case 7:
                              if ((j = this.spr_u2122_.spr_u258F__u2505_/* $VF was: spr▏┅ */(j)) == -3) {
                                 sprgfn = this;
                                 this.spr_u2020_ = 13;
                                 this.spr_uFE34_ = 0;
                                 continue;
                              } else {
                                 if (j == 0) {
                                    j = l;
                                 }

                                 if (j != 1) {
                                    return j;
                                 }

                                 j = l;
                                 this.spr_u2122_.spr_u2122__u2504_/* $VF was: spr™┄ */(this.spr_u00AE_);
                                 if (!this.spr_u251A__u2505_/* $VF was: spr┚┅ */()) {
                                    sprgfn = this;
                                    this.spr_u2020_ = 12;
                                    continue;
                                 } else {
                                    this.spr_u2020_ = 8;
                                 }
                              }
                           case 8:
                              if (this.spr_u2021_.spr_u2020_ == 0) {
                                 return j;
                              }

                              j = l;
                              this.spr_u2021_.spr_u2020_--;
                              this.spr_u2021_.spr_u2019_++;
                              this.spr_u00A7_ = (this.spr_u2021_.spr_u00A9_[this.spr_u2021_.spr_u2018_++] & 255 & 0xFF) << 24 & 0xFF000000;
                              this.spr_u2020_ = 9;
                           case 9:
                              break;
                           case 10:
                              break label160;
                           case 11:
                              break label158;
                           case 12:
                              return 1;
                           case 13:
                              String s2 = sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0006=G*\u00138\u0013<Gq\u001ci\u001ap");
                              Object[] aobject2 = new Object[1];
                              boolean flag2 = true;
                              aobject2[0] = this.spr_u2021_.spr_u201D_;
                              throw new sprurca(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s2, aobject2));
                           default:
                              throw new sprurca(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u0019\u000e\b\u001d\u0000\\\b\u000e\u001f\u0013\u001fR"));
                        }

                        if (this.spr_u2021_.spr_u2020_ == 0) {
                           return j;
                        }

                        j = l;
                        this.spr_u2021_.spr_u2020_--;
                        this.spr_u2021_.spr_u2019_++;
                        this.spr_u00A7_ = this.spr_u00A7_ + ((this.spr_u2021_.spr_u00A9_[this.spr_u2021_.spr_u2018_++] & 255 & 0xFF) << 16 & 16711680L);
                        this.spr_u2020_ = 10;
                        break label160;
                     }

                     if (this.spr_u2021_.spr_u2020_ == 0) {
                        return j;
                     }

                     j = l;
                     this.spr_u2021_.spr_u2020_--;
                     this.spr_u2021_.spr_u2019_++;
                     this.spr_u00A7_ = (this.spr_u2021_.spr_u00A9_[this.spr_u2021_.spr_u2018_++] & 255 & 0xFF) << 24 & 0xFF000000;
                     this.spr_u2020_ = 3;
                     break label159;
                  }

                  if (this.spr_u2021_.spr_u2020_ == 0) {
                     return j;
                  }

                  j = l;
                  this.spr_u2021_.spr_u2020_--;
                  this.spr_u2021_.spr_u2019_++;
                  this.spr_u00A7_ = this.spr_u00A7_ + ((this.spr_u2021_.spr_u00A9_[this.spr_u2021_.spr_u2018_++] & 255 & 0xFF) << 8 & 65280L);
                  this.spr_u2020_ = 11;
                  break label158;
               }

               if (this.spr_u2021_.spr_u2020_ == 0) {
                  return j;
               }

               j = l;
               this.spr_u2021_.spr_u2020_--;
               this.spr_u2021_.spr_u2019_++;
               this.spr_u00A7_ = this.spr_u00A7_ + ((this.spr_u2021_.spr_u00A9_[this.spr_u2021_.spr_u2018_++] & 255 & 0xFF) << 16 & 16711680L);
               this.spr_u2020_ = 4;
               break;
            }

            if (this.spr_u2021_.spr_u2020_ == 0) {
               return j;
            }

            j = l;
            this.spr_u2021_.spr_u2020_--;
            this.spr_u2021_.spr_u2019_++;
            this.spr_u00A7_ = this.spr_u00A7_ + (this.spr_u2021_.spr_u00A9_[this.spr_u2021_.spr_u2018_++] & 0xFF & 255L);
            if ((int)this.spr_u00AE_[0] == (int)this.spr_u00A7_) {
               this.spr_u2020_ = 12;
               return 1;
            }

            sprgfn = this;
            this.spr_u2020_ = 13;
            this.spr_u2021_.spr_u201D_ = "incorrect data check";
            this.spr_uFE34_ = 5;
         }

         if (this.spr_u2021_.spr_u2020_ == 0) {
            return j;
         }

         j = l;
         this.spr_u2021_.spr_u2020_--;
         this.spr_u2021_.spr_u2019_++;
         this.spr_u00A7_ = this.spr_u00A7_ + ((this.spr_u2021_.spr_u00A9_[this.spr_u2021_.spr_u2018_++] & 255 & 0xFF) << 8 & 65280L);
         this.spr_u2020_ = 5;
      }

      if (this.spr_u2021_.spr_u2020_ == 0) {
         return j;
      }

      this.spr_u2021_.spr_u2020_--;
      this.spr_u2021_.spr_u2019_++;
      this.spr_u00A7_ = this.spr_u00A7_ + (this.spr_u2021_.spr_u00A9_[this.spr_u2021_.spr_u2018_++] & 0xFF & 255L);
      this.spr_u2021_.spr_u2022_ = this.spr_u00A7_;
      this.spr_u2020_ = 6;
      return 2;
   }

   @sprtea
   public int spr_u00AC__u2505_/* $VF was: spr¬┅ */() {
      if (this.spr_u2020_ != 13) {
         this.spr_u2020_ = 13;
         this.spr_uFE34_ = 0;
      }

      int i = this.spr_u2021_.spr_u2020_;
      if (this.spr_u2021_.spr_u2020_ == 0) {
         return -5;
      }

      int j = this.spr_u2021_.spr_u2018_;
      int k = this.spr_uFE34_;

      for (int j1 = i; j1 != 0 && k < 4; j1 = --i) {
         if (this.spr_u2021_.spr_u00A9_[j] == spr_u201C_[k]) {
            k++;
         } else if (this.spr_u2021_.spr_u00A9_[j] != 0) {
            k = 0;
         } else {
            k = 4 - k;
         }

         j++;
      }

      this.spr_u2021_.spr_u2019_ = this.spr_u2021_.spr_u2019_ + (j - this.spr_u2021_.spr_u2018_);
      this.spr_u2021_.spr_u2018_ = j;
      this.spr_u2021_.spr_u2020_ = i;
      this.spr_uFE34_ = k;
      if (k != 4) {
         return -3;
      }

      long l = this.spr_u2021_.spr_u2019_;
      long i1 = this.spr_u2021_.spr_u00AE_;
      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2021_.spr_u2019_ = l;
      this.spr_u2021_.spr_u00AE_ = i1;
      this.spr_u2020_ = 7;
      return 0;
   }

   @sprtea
   public int spr_u2590__u2504_/* $VF was: spr▐┄ */(spracn spracn, int i) {
      this.spr_u2021_ = spracn;
      this.spr_u2021_.spr_u201D_ = null;
      this.spr_u2122_ = null;
      if (i >= 8 && i <= 15) {
         this.spr_u2046_ = i;
         this.spr_u2122_ = new sprzfn(spracn, this.spr_u251A__u2505_/* $VF was: spr┚┅ */() ? this : null, 1 << i);
         this.spr_u2504_/* $VF was: spr┄ */();
         return 0;
      } else {
         this.spr_u2502__u00AE_/* $VF was: spr│® */();
         throw new sprurca(sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("%8\u0003y\u00100\t=\b.G*\u000e#\u0002w"));
      }
   }

   @sprtea
   public void spr_u254B__u2505_/* $VF was: spr╋┅ */(boolean i) {
      this.spr_u00A9_ = (boolean)i;
   }

   static {
      byte[] abyte = new byte[4];
      boolean flag = true;
      abyte[0] = 0;
      abyte[1] = 0;
      abyte[2] = -1;
      abyte[3] = -1;
      spr_u201C_ = abyte;
   }

   public sprgfn(boolean i) {
      long[] along = new long[1];
      boolean flag = true;
      this.spr_u00AE_ = along;
      this.spr_u00A9_ = true;
      this.spr_u00A9_ = (boolean)i;
   }
}
