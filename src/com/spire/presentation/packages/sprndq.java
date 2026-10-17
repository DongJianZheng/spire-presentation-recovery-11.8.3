package com.spire.presentation.packages;


import com.spire.presentation.packages.spreiq;
import com.spire.presentation.packages.sprijq;
import com.spire.presentation.packages.spriyp;
import com.spire.presentation.packages.sprrmo;
import com.spire.presentation.packages.sprssp;
import com.spire.presentation.packages.sprtbq;
import java.io.EOFException;
import java.util.Arrays;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;

public class sprndq implements Closeable {
   private static final int spr_u21C6_ = 12;
   private static final int spr_u06E9_ = 1;
   private static final int spr_u233A_ = 4;
   private static final int spr_u222C_ = 17;
   private int spr_u2326_;
   private static final int spr_u2243_ = 2;
   private static final int spr_u2327_ = 2;
   private static final int spr_u232B_ = 5;
   private final Reader spr_u2339_;
   private String[] spr_u21A0_;
   private int spr_u233B_;
   private long spr_u224C_;
   private int spr_u232D_;
   private final char[] spr_u222E_;
   private static final int spr_u232C_ = 10;
   private static final int spr_u224B_ = 14;
   private static final int spr_uFE34_ = 6;
   private static final int spr_u2042_ = 0;
   private static final int spr_u2030_ = 3;
   private static final int spr_uFE3C_ = 7;
   private static final int spr_u2023_ = 13;
   private static final int spr_u2013_ = 7;
   private int[] spr_uFEFF__u2014_;
   private static final int spr_u00AC_ = 8;
   private static final int spr_uFE3B_ = 5;
   private static final int spr_u203B_ = 3;
   private int spr_u00A7_;
   private static final int spr_u2046_ = 6;
   private static final long spr_u2122_ = -922337203685477580L;
   private String spr_u2021_;
   private boolean spr_u2022_ = false;
   public int spr_u00AE_;
   private static final int spr_u00A9_ = 1;
   private int[] spr_u2019_;
   private static final int spr_u00B6_ = 15;
   private static final int spr_u201C_ = 9;
   private static final int spr_u2018_ = 4;
   private int spr_u2020_;
   private int spr_u2026_;
   private static final int spr_u203C_ = 16;
   private static final int spr_u201D_ = 0;
   private static final int spr_u2031_ = 11;

   public String spr_u2159__u2532_/* $VF was: spr⅙┲ */() {
      int i = this.spr_u233B_ + 1;
      int j = this.spr_u2326_ - this.spr_u00A7_ + 1;
      return new StringBuilder()
         .insert(0, sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("ek1*)c+oe"))
         .append(i)
         .append(sprssp.spr_u2156__u201C_/* $VF was: spr⅖“ */("Wj\u0018e\u0002d\u0019)"))
         .append(j)
         .append(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("*5k1be"))
         .append(this.spr_u233C__u224B_/* $VF was: spr⌼≋ */())
         .toString();
   }

   public final void spr_u2102__u2533_/* $VF was: sprℂ┳ */(boolean i) {
      this.spr_u2022_ = (boolean)i;
   }

   public void spr_u2102__u2532_/* $VF was: sprℂ┲ */() throws IOException {
      int i = this.spr_u00AE_;
      if (this.spr_u00AE_ == 0) {
         i = this.spr_u2547__u2532_/* $VF was: spr╇┲ */();
      }

      if (i == 2) {
         this.spr_u2026_--;
         this.spr_u21A0_[this.spr_u2026_] = null;
         this.spr_u2019_[this.spr_u2026_ - 1]++;
         this.spr_u00AE_ = 0;
      } else {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprssp.spr_u2156__u201C_/* $VF was: spr⅖“ */("2q\u0007l\u0014}\u0012mWL9M(F5C2J#)\u0015|\u0003)\u0000h\u0004)"))
               .append(this.spr_u2579__u2506_/* $VF was: spr╹┆ */())
               .append(this.spr_u2159__u2532_/* $VF was: spr⅙┲ */())
               .toString()
         );
      }
   }

   static {
      spreiq.spr_u2031_ = new spriyp();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public int spr_uFE3B__u2532_/* $VF was: spr︻┲ */() throws IOException {
      int i = this.spr_u00AE_;
      if (this.spr_u00AE_ == 0) {
         i = this.spr_u2547__u2532_/* $VF was: spr╇┲ */();
      }

      if (i == 15) {
         int l = (int)this.spr_u224C_;
         if (this.spr_u224C_ != l) {
            throw new NumberFormatException(
               new StringBuilder()
                  .insert(0, sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("O=z i1o!*$dec+~eh0~e}$ye"))
                  .append(this.spr_u224C_)
                  .append(this.spr_u2159__u2532_/* $VF was: spr⅙┲ */())
                  .toString()
            );
         }

         this.spr_u00AE_ = 0;
         this.spr_u2019_[this.spr_u2026_ - 1]++;
         return l;
      } else {
         sprndq sprndq;
         if (i == 16) {
            this.spr_u2021_ = new String(this.spr_u222E_, this.spr_u2326_, this.spr_u232D_);
            sprndq = this;
            this.spr_u2326_ = this.spr_u2326_ + this.spr_u232D_;
         } else {
            label60: {
               if (i != 8 && i != 9 && i != 10) {
                  throw new IllegalStateException(
                     new StringBuilder()
                        .insert(0, sprssp.spr_u2156__u201C_/* $VF was: spr⅖“ */("2q\u0007l\u0014}\u0012mWh\u0019)\u001eg\u0003)\u0015|\u0003)\u0000h\u0004)"))
                        .append(this.spr_u2579__u2506_/* $VF was: spr╹┆ */())
                        .append(this.spr_u2159__u2532_/* $VF was: spr⅙┲ */())
                        .toString()
                  );
               }

               if (i == 10) {
                  sprndq = this;
                  this.spr_u2021_ = this.spr_u322C__u20DD__u2533_/* $VF was: spr㈬⃝┳ */();
               } else {
                  this.spr_u2021_ = this.spr_u2593__u2532_/* $VF was: spr▓┲ */((char)(i == 8 ? '\'' : '"'));

                  try {
                     sprndq = this;
                  } catch (NumberFormatException numberformatexception1) {
                     sprndq = this;
                     break label60;
                  }
               }

               try {
                  int k = Integer.parseInt(sprndq.spr_u2021_);
                  this.spr_u00AE_ = 0;
                  this.spr_u2019_[this.spr_u2026_ - 1]++;
                  return k;
               } catch (NumberFormatException numberformatexception) {
                  sprndq = this;
               }
            }
         }

         sprndq.spr_u00AE_ = 11;
         int j;
         double d0;
         if ((j = (int)(d0 = Double.parseDouble(this.spr_u2021_))) != d0) {
            throw new NumberFormatException(
               new StringBuilder()
                  .insert(0, sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("O=z i1o!*$dec+~eh0~e}$ye"))
                  .append(this.spr_u2021_)
                  .append(this.spr_u2159__u2532_/* $VF was: spr⅙┲ */())
                  .toString()
            );
         }

         this.spr_u2021_ = null;
         this.spr_u00AE_ = 0;
         this.spr_u2019_[this.spr_u2026_ - 1]++;
         return j;
      }
   }

   public final boolean spr_u2157__u2532_/* $VF was: spr⅗┲ */() {
      return this.spr_u2022_;
   }

   public void spr_u2444__u2531_/* $VF was: spr⑄┱ */() throws IOException {
      int i = this.spr_u00AE_;
      if (this.spr_u00AE_ == 0) {
         i = this.spr_u2547__u2532_/* $VF was: spr╇┲ */();
      }

      if (i == 4) {
         this.spr_u2026_--;
         this.spr_u2019_[this.spr_u2026_ - 1]++;
         this.spr_u00AE_ = 0;
      } else {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprssp.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u000fy\u0012j\u0003l\u0013)2G3V6[%H.)\u0015|\u0003)\u0000h\u0004)"))
               .append(this.spr_u2579__u2506_/* $VF was: spr╹┆ */())
               .append(this.spr_u2159__u2532_/* $VF was: spr⅙┲ */())
               .toString()
         );
      }
   }

   @Override
   public void close() throws IOException {
      this.spr_u00AE_ = 0;
      this.spr_uFEFF__u2014_[0] = 8;
      this.spr_u2026_ = 1;
      this.spr_u2339_.close();
   }

   public String spr_u322F__u20E0__u2533_/* $VF was: spr㈯⃠┳ */() throws IOException {
      int i = this.spr_u00AE_;
      if (this.spr_u00AE_ == 0) {
         i = this.spr_u2547__u2532_/* $VF was: spr╇┲ */();
      }

      String s;
      sprndq sprndq;
      if (i == 14) {
         sprndq = this;
         s = this.spr_u322C__u20DD__u2533_/* $VF was: spr㈬⃝┳ */();
      } else if (i == 12) {
         sprndq = this;
         s = this.spr_u2593__u2532_/* $VF was: spr▓┲ */('\'');
      } else {
         if (i != 13) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(0, sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("O=z i1o!*$*+k(oeh0~e}$ye"))
                  .append(this.spr_u2579__u2506_/* $VF was: spr╹┆ */())
                  .append(this.spr_u2159__u2532_/* $VF was: spr⅙┲ */())
                  .toString()
            );
         }

         sprndq = this;
         s = this.spr_u2593__u2532_/* $VF was: spr▓┲ */('"');
      }

      sprndq.spr_u00AE_ = 0;
      return this.spr_u21A0_[this.spr_u2026_ - 1] = s;
   }

   public void spr_u2554__u2532_/* $VF was: spr╔┲ */() throws IOException {
      int i = this.spr_u00AE_;
      if (this.spr_u00AE_ == 0) {
         i = this.spr_u2547__u2532_/* $VF was: spr╇┲ */();
      }

      if (i == 3) {
         this.spr_u00B6__u2522_/* $VF was: spr¶┢ */(1);
         this.spr_u2019_[this.spr_u2026_ - 1] = 0;
         this.spr_u00AE_ = 0;
      } else {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000r5o&~ neH\u0000M\fD\u001aK\u0017X\u0004Seh0~e}$ye"))
               .append(this.spr_u2579__u2506_/* $VF was: spr╹┆ */())
               .append(this.spr_u2159__u2532_/* $VF was: spr⅙┲ */())
               .toString()
         );
      }
   }

   public double spr_u2532__u2532_/* $VF was: spr┲┲ */() throws IOException {
      int i = this.spr_u00AE_;
      if (this.spr_u00AE_ == 0) {
         i = this.spr_u2547__u2532_/* $VF was: spr╇┲ */();
      }

      if (i == 15) {
         this.spr_u00AE_ = 0;
         this.spr_u2019_[this.spr_u2026_ - 1]++;
         return this.spr_u224C_;
      }

      sprndq sprndq;
      if (i == 16) {
         this.spr_u2021_ = new String(this.spr_u222E_, this.spr_u2326_, this.spr_u232D_);
         sprndq = this;
         this.spr_u2326_ = this.spr_u2326_ + this.spr_u232D_;
      } else if (i == 8 || i == 9) {
         this.spr_u2021_ = this.spr_u2593__u2532_/* $VF was: spr▓┲ */((char)(i == 8 ? '\'' : '"'));
         sprndq = this;
      } else if (i == 10) {
         sprndq = this;
         this.spr_u2021_ = this.spr_u322C__u20DD__u2533_/* $VF was: spr㈬⃝┳ */();
      } else {
         if (i != 11) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(0, sprssp.spr_u2156__u201C_/* $VF was: spr⅖“ */("2q\u0007l\u0014}\u0012mWhWm\u0018|\u0015e\u0012)\u0015|\u0003)\u0000h\u0004)"))
                  .append(this.spr_u2579__u2506_/* $VF was: spr╹┆ */())
                  .append(this.spr_u2159__u2532_/* $VF was: spr⅙┲ */())
                  .toString()
            );
         }

         sprndq = this;
      }

      sprndq.spr_u00AE_ = 11;
      double d0 = Double.parseDouble(this.spr_u2021_);
      if (this.spr_u2022_ || !Double.isNaN(d0) && !Double.isInfinite(d0)) {
         this.spr_u2021_ = null;
         this.spr_u00AE_ = 0;
         this.spr_u2019_[this.spr_u2026_ - 1]++;
         return d0;
      } else {
         throw new sprtbq(
            new StringBuilder()
               .insert(0, sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fY\nDel*x'c!yeD$Dek+nec+l,d,~,o60e"))
               .append(d0)
               .append(this.spr_u2159__u2532_/* $VF was: spr⅙┲ */())
               .toString()
         );
      }
   }

   public String spr_u222E__u2532_/* $VF was: spr∮┲ */() throws IOException {
      int i = this.spr_u00AE_;
      if (this.spr_u00AE_ == 0) {
         i = this.spr_u2547__u2532_/* $VF was: spr╇┲ */();
      }

      String s;
      sprndq sprndq;
      if (i == 10) {
         sprndq = this;
         s = this.spr_u322C__u20DD__u2533_/* $VF was: spr㈬⃝┳ */();
      } else if (i == 8) {
         sprndq = this;
         s = this.spr_u2593__u2532_/* $VF was: spr▓┲ */('\'');
      } else if (i == 9) {
         sprndq = this;
         s = this.spr_u2593__u2532_/* $VF was: spr▓┲ */('"');
      } else if (i == 11) {
         sprndq = this;
         s = this.spr_u2021_;
         this.spr_u2021_ = null;
      } else if (i == 15) {
         sprndq = this;
         s = Long.toString(this.spr_u224C_);
      } else {
         if (i != 16) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(0, sprssp.spr_u2156__u201C_/* $VF was: spr⅖“ */("2q\u0007l\u0014}\u0012mWhWz\u0003{\u001eg\u0010)\u0015|\u0003)\u0000h\u0004)"))
                  .append(this.spr_u2579__u2506_/* $VF was: spr╹┆ */())
                  .append(this.spr_u2159__u2532_/* $VF was: spr⅙┲ */())
                  .toString()
            );
         }

         s = new String(this.spr_u222E_, this.spr_u2326_, this.spr_u232D_);
         sprndq = this;
         this.spr_u2326_ = this.spr_u2326_ + this.spr_u232D_;
      }

      sprndq.spr_u00AE_ = 0;
      this.spr_u2019_[this.spr_u2026_ - 1]++;
      return s;
   }

   public String spr_u233C__u224B_/* $VF was: spr⌼≋ */() {
      StringBuilder stringbuilder = new StringBuilder().append('$');
      int i = 0;
      int j = this.spr_u2026_;

      for (int k = i; k < j; k = ++i) {
         switch (this.spr_uFEFF__u2014_[i]) {
            case 1:
            case 2:

               stringbuilder.append('[').append(this.spr_u2019_[i]).append(']');
               break;
            case 3:
            case 4:
            case 5:
               stringbuilder.append('.');
               if (this.spr_u21A0_[i] != null) {
                  stringbuilder.append(this.spr_u21A0_[i]);
               }
            case 6:
            case 7:
            case 8:
         }
      }

      return stringbuilder.toString();
   }

   public int spr_u2547__u2532_/* $VF was: spr╇┲ */() throws IOException {
      int i;
      sprndq sprndq;
      if ((i = this.spr_uFEFF__u2014_[this.spr_u2026_ - 1]) == 1) {
         sprndq = this;
         this.spr_uFEFF__u2014_[this.spr_u2026_ - 1] = 2;
      } else {
         label180: {
            if (i == 2) {
               switch (this.spr_u2540__u2532_/* $VF was: spr╀┲ */(true)) {
                  case 44:
                     break;
                  case 59:

                     this.spr_u232B__u2531_/* $VF was: spr⌫┱ */();
                     break;
                  case 93:
                     return this.spr_u00AE_ = 4;
                  default:
                     throw this.spr_u2524__u2532_/* $VF was: spr┤┲ */(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("_+~ x(c+k1o!*$x7k<"));
               }
            } else {
               if (i == 3 || i == 5) {
                  this.spr_uFEFF__u2014_[this.spr_u2026_ - 1] = 4;
                  if (i == 5) {
                     switch (this.spr_u2540__u2532_/* $VF was: spr╀┲ */(true)) {
                        case 44:
                           break;
                        case 59:

                           this.spr_u232B__u2531_/* $VF was: spr⌫┱ */();
                           break;
                        case 125:
                           return this.spr_u00AE_ = 2;
                        default:
                           throw this.spr_u2524__u2532_/* $VF was: spr┤┲ */(
                              sprssp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u0019}\u0012{\u001a`\u0019h\u0003l\u0013)\u0018k\u001dl\u0014}")
                           );
                     }
                  }

                  int j;
                  switch (j = this.spr_u2540__u2532_/* $VF was: spr╀┲ */(true)) {
                     case 34:

                        return this.spr_u00AE_ = 13;
                     case 39:
                        this.spr_u232B__u2531_/* $VF was: spr⌫┱ */();
                        return this.spr_u00AE_ = 12;
                     case 125:
                        if (i != 5) {
                           return this.spr_u00AE_ = 2;
                        }

                        throw this.spr_u2524__u2532_/* $VF was: spr┤┲ */(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000r5o&~ ned$g "));
                     default:
                        this.spr_u232B__u2531_/* $VF was: spr⌫┱ */();
                        this.spr_u2326_--;
                        if (this.spr_u2539__u2532_/* $VF was: spr┹┲ */((char)j)) {
                           return this.spr_u00AE_ = 14;
                        }

                        throw this.spr_u2524__u2532_/* $VF was: spr┤┲ */(sprssp.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u000fy\u0012j\u0003l\u0013)\u0019h\u001al"));
                  }
               }

               if (i == 4) {
                  this.spr_uFEFF__u2014_[this.spr_u2026_ - 1] = 5;
                  switch (this.spr_u2540__u2532_/* $VF was: spr╀┲ */(true)) {
                     case 58:
                        break;
                     case 61:

                        this.spr_u232B__u2531_/* $VF was: spr⌫┱ */();
                        if ((this.spr_u2326_ < this.spr_u2020_ || this.spr_u2536__u2514_/* $VF was: spr┶└ */(1)) && this.spr_u222E_[this.spr_u2326_] == '>') {
                           this.spr_u2326_++;
                        }
                        break;
                     default:
                        throw this.spr_u2524__u2532_/* $VF was: spr┤┲ */(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("O=z i1o!*b0b"));
                  }
               } else {
                  if (i == 6) {
                     if (this.spr_u2022_) {
                        this.spr_u2526__u2532_/* $VF was: spr┦┲ */();
                     }

                     sprndq = this;
                     this.spr_uFEFF__u2014_[this.spr_u2026_ - 1] = 7;
                     break label180;
                  }

                  if (i == 7) {
                     if (this.spr_u2540__u2532_/* $VF was: spr╀┲ */(false) == -1) {
                        return this.spr_u00AE_ = 17;
                     }

                     sprndq = this;
                     this.spr_u232B__u2531_/* $VF was: spr⌫┱ */();
                     this.spr_u2326_--;
                     break label180;
                  }

                  if (i == 8) {
                     throw new IllegalStateException(sprssp.spr_u2156__u201C_/* $VF was: spr⅖“ */("=z\u0018g%l\u0016m\u0012{W`\u0004)\u0014e\u0018z\u0012m"));
                  }
               }
            }

            sprndq = this;
         }
      }

      switch (sprndq.spr_u2540__u2532_/* $VF was: spr╀┲ */(true)) {
         case 34:

            return this.spr_u00AE_ = 9;
         case 39:
            this.spr_u232B__u2531_/* $VF was: spr⌫┱ */();
            return this.spr_u00AE_ = 8;
         case 91:
            return this.spr_u00AE_ = 3;
         case 93:
            if (i == 1) {
               return this.spr_u00AE_ = 4;
            }
         case 44:
         case 59:
            if (i != 1 && i != 2) {
               throw this.spr_u2524__u2532_/* $VF was: spr┤┲ */(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("_+o=z i1o!*3k)\u007f "));
            }

            this.spr_u232B__u2531_/* $VF was: spr⌫┱ */();
            this.spr_u2326_--;
            return this.spr_u00AE_ = 7;
         case 123:
            return this.spr_u00AE_ = 1;
         default:
            this.spr_u2326_--;
            int k;
            if ((k = this.spr_u3020__u2532_/* $VF was: spr〠┲ */()) != 0) {
               return k;
            } else if ((k = this.spr_u2555__u2532_/* $VF was: spr╕┲ */()) != 0) {
               return k;
            } else if (!this.spr_u2539__u2532_/* $VF was: spr┹┲ */(this.spr_u222E_[this.spr_u2326_])) {
               throw this.spr_u2524__u2532_/* $VF was: spr┤┲ */(sprssp.spr_u2156__u201C_/* $VF was: spr⅖“ */("2q\u0007l\u0014}\u0012mW\u007f\u0016e\u0002l"));
            } else {
               this.spr_u232B__u2531_/* $VF was: spr⌫┱ */();
               return this.spr_u00AE_ = 10;
            }
      }
   }

   public void spr_u2122__u2532_/* $VF was: spr™┲ */() throws IOException {
      int i = 0;

      do {
         int j = this.spr_u00AE_;
         if (this.spr_u00AE_ == 0) {
            j = this.spr_u2547__u2532_/* $VF was: spr╇┲ */();
         }

         sprndq sprndq;
         if (j == 3) {
            sprndq = this;
            i++;
            this.spr_u00B6__u2522_/* $VF was: spr¶┢ */(1);
         } else if (j == 1) {
            sprndq = this;
            i++;
            this.spr_u00B6__u2522_/* $VF was: spr¶┢ */(3);
         } else if (j == 4) {
            sprndq = this;
            i--;
            this.spr_u2026_--;
         } else if (j == 2) {
            sprndq = this;
            i--;
            this.spr_u2026_--;
         } else if (j == 14 || j == 10) {
            sprndq = this;
            this.spr_u3181__u2533_/* $VF was: sprㆁ┳ */();
         } else if (j == 8 || j == 12) {
            sprndq = this;
            this.spr_u2022__u2531_/* $VF was: spr•┱ */('\'');
         } else if (j != 9 && j != 13) {
            if (j == 16) {
               this.spr_u2326_ = this.spr_u2326_ + this.spr_u232D_;
            }

            sprndq = this;
         } else {
            sprndq = this;
            this.spr_u2022__u2531_/* $VF was: spr•┱ */('"');
         }

         sprndq.spr_u00AE_ = 0;
      } while (i != 0);

      this.spr_u2019_[this.spr_u2026_ - 1]++;
      this.spr_u21A0_[this.spr_u2026_ - 1] = "null";
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public long spr_u224C__u2531_/* $VF was: spr≌┱ */() throws IOException {
      int i = this.spr_u00AE_;
      if (this.spr_u00AE_ == 0) {
         i = this.spr_u2547__u2532_/* $VF was: spr╇┲ */();
      }

      if (i == 15) {
         this.spr_u00AE_ = 0;
         this.spr_u2019_[this.spr_u2026_ - 1]++;
         return this.spr_u224C_;
      }

      sprndq sprndq;
      if (i == 16) {
         this.spr_u2021_ = new String(this.spr_u222E_, this.spr_u2326_, this.spr_u232D_);
         sprndq = this;
         this.spr_u2326_ = this.spr_u2326_ + this.spr_u232D_;
      } else {
         label56: {
            if (i != 8 && i != 9 && i != 10) {
               throw new IllegalStateException(
                  new StringBuilder()
                     .insert(0, sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("O=z i1o!*$*)e+meh0~e}$ye"))
                     .append(this.spr_u2579__u2506_/* $VF was: spr╹┆ */())
                     .append(this.spr_u2159__u2532_/* $VF was: spr⅙┲ */())
                     .toString()
               );
            }

            if (i == 10) {
               sprndq = this;
               this.spr_u2021_ = this.spr_u322C__u20DD__u2533_/* $VF was: spr㈬⃝┳ */();
            } else {
               this.spr_u2021_ = this.spr_u2593__u2532_/* $VF was: spr▓┲ */((char)(i == 8 ? '\'' : '"'));

               try {
                  sprndq = this;
               } catch (NumberFormatException numberformatexception1) {
                  sprndq = this;
                  break label56;
               }
            }

            try {
               long k = Long.parseLong(sprndq.spr_u2021_);
               this.spr_u00AE_ = 0;
               this.spr_u2019_[this.spr_u2026_ - 1]++;
               return k;
            } catch (NumberFormatException numberformatexception) {
               sprndq = this;
            }
         }
      }

      sprndq.spr_u00AE_ = 11;
      double d0;
      long j;
      if ((j = (long)(d0 = Double.parseDouble(this.spr_u2021_))) != d0) {
         throw new NumberFormatException(
            new StringBuilder()
               .insert(0, sprssp.spr_u2156__u201C_/* $VF was: spr⅖“ */("2q\u0007l\u0014}\u0012mWhWe\u0018g\u0010)\u0015|\u0003)\u0000h\u0004)"))
               .append(this.spr_u2021_)
               .append(this.spr_u2159__u2532_/* $VF was: spr⅙┲ */())
               .toString()
         );
      }

      this.spr_u2021_ = null;
      this.spr_u00AE_ = 0;
      this.spr_u2019_[this.spr_u2026_ - 1]++;
      return j;
   }

   public boolean spr_u2505__u00AC_/* $VF was: spr┅¬ */() throws IOException {
      int i = this.spr_u00AE_;
      if (this.spr_u00AE_ == 0) {
         i = this.spr_u2547__u2532_/* $VF was: spr╇┲ */();
      }

      return i != 2 && i != 4;
   }

   public boolean spr_u215B__u2532_/* $VF was: spr⅛┲ */() throws IOException {
      int i = this.spr_u00AE_;
      if (this.spr_u00AE_ == 0) {
         i = this.spr_u2547__u2532_/* $VF was: spr╇┲ */();
      }

      if (i == 5) {
         this.spr_u00AE_ = 0;
         this.spr_u2019_[this.spr_u2026_ - 1]++;
         return true;
      } else if (i == 6) {
         int j = this.spr_u00AE_ = 0;
         this.spr_u2019_[this.spr_u2026_ - 1]++;
         return 0 != j;
      } else {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprssp.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u000fy\u0012j\u0003l\u0013)\u0016)\u0015f\u0018e\u0012h\u0019)\u0015|\u0003)\u0000h\u0004)"))
               .append(this.spr_u2579__u2506_/* $VF was: spr╹┆ */())
               .append(this.spr_u2159__u2532_/* $VF was: spr⅙┲ */())
               .toString()
         );
      }
   }

   public sprijq spr_u2579__u2506_/* $VF was: spr╹┆ */() throws IOException {
      int i = this.spr_u00AE_;
      if (this.spr_u00AE_ == 0) {
         i = this.spr_u2547__u2532_/* $VF was: spr╇┲ */();
      }

      switch (i) {
         case 1:

            return sprijq.spr_u2031_;
         case 2:
            return sprijq.spr_u2019_;
         case 3:
            return sprijq.spr_u201D_;
         case 4:
            return sprijq.spr_u2020_;
         case 5:
         case 6:
            return sprijq.spr_u201C_;
         case 7:
            return sprijq.spr_u00AE_;
         case 8:
         case 9:
         case 10:
         case 11:
            return sprijq.spr_u2026_;
         case 12:
         case 13:
         case 14:
            return sprijq.spr_u2018_;
         case 15:
         case 16:
            return sprijq.spr_u00B6_;
         case 17:
            return sprijq.spr_u203C_;
         default:
            throw new AssertionError();
      }
   }

   @Override
   public String toString() {
      return new StringBuilder().insert(0, this.getClass().getSimpleName()).append(this.spr_u2159__u2532_/* $VF was: spr⅙┲ */()).toString();
   }

   public void spr_u258B__u2532_/* $VF was: spr▋┲ */() throws IOException {
      int i = this.spr_u00AE_;
      if (this.spr_u00AE_ == 0) {
         i = this.spr_u2547__u2532_/* $VF was: spr╇┲ */();
      }

      if (i == 7) {
         this.spr_u00AE_ = 0;
         this.spr_u2019_[this.spr_u2026_ - 1]++;
      } else {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("O=z i1o!*+\u007f)feh0~e}$ye"))
               .append(this.spr_u2579__u2506_/* $VF was: spr╹┆ */())
               .append(this.spr_u2159__u2532_/* $VF was: spr⅙┲ */())
               .toString()
         );
      }
   }

   public sprndq(Reader reader) {
      char[] achar = new char[1024];
      boolean flag3 = true;
      this.spr_u222E_ = achar;
      this.spr_u2326_ = 0;
      this.spr_u2020_ = 0;
      this.spr_u233B_ = 0;
      this.spr_u00A7_ = 0;
      this.spr_u00AE_ = 0;
      int[] aint1 = new int[32];
      boolean flag2 = true;
      this.spr_uFEFF__u2014_ = aint1;
      this.spr_u2026_ = 0;
      this.spr_uFEFF__u2014_[this.spr_u2026_++] = 6;
      String[] astring = new String[32];
      boolean flag1 = true;
      this.spr_u21A0_ = astring;
      int[] aint = new int[32];
      boolean flag = true;
      this.spr_u2019_ = aint;
      if (reader == null) {
         throw new NullPointerException(sprssp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001egW4J)\u0019|\u001be"));
      }

      this.spr_u2339_ = reader;
   }

   public void spr_u252D__u2532_/* $VF was: spr┭┲ */() throws IOException {
      int i = this.spr_u00AE_;
      if (this.spr_u00AE_ == 0) {
         i = this.spr_u2547__u2532_/* $VF was: spr╇┲ */();
      }

      if (i == 1) {
         this.spr_u00B6__u2522_/* $VF was: spr¶┢ */(3);
         this.spr_u00AE_ = 0;
      } else {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("O=z i1o!*\u0007O\u0002C\u000bU\nH\u000fO\u0006^eh0~e}$ye"))
               .append(this.spr_u2579__u2506_/* $VF was: spr╹┆ */())
               .append(this.spr_u2159__u2532_/* $VF was: spr⅙┲ */())
               .toString()
         );
      }
   }

   private void spr_u232B__u2531_() throws IOException {
      if (!this.spr_u2022_) {
         throw this.spr_u2524__u2532_(sprssp.spr_u2156__u201C_("\"z\u0012)=z\u0018g%l\u0016m\u0012{Yz\u0012};l\u0019`\u0012g\u0003!\u0003{\u0002l^)\u0003fWh\u0014j\u0012y\u0003)\u001ah\u001bo\u0018{\u001al\u0013)=Z8G"));
      }
   }

   private String spr_u2593__u2532_(char arg0) throws IOException {
      char[] var2 = this.spr_u222E_;
      StringBuilder var3 = null;

      do {
         int var4 = this.spr_u2326_;
         int var5 = this.spr_u2020_;
         int var6 = var4;

         while(var4 < var5) {
            char var7;
            char var10000 = var7 = var2[var4];
            ++var4;
            if (var10000 == arg0) {
               int var11 = (this.spr_u2326_ = var4) - var6 - 1;
               if (var3 == null) {
                  return new String(var2, var6, var11);
               }

               var3.append(var2, var6, var11);
               return var3.toString();
            }

            if (var7 == '\\') {
               int var8 = (this.spr_u2326_ = var4) - var6 - 1;
               if (var3 == null) {
                  int var9 = (var8 + 1) * 2;
                  var3 = new StringBuilder(Math.max(var9, 16));
               }

               var3.append(var2, var6, var8);
               var3.append(this.spr_u233C__u2532_());
               var4 = this.spr_u2326_;
               var5 = this.spr_u2020_;
               var6 = var4;
            } else if (var7 == '\n') {
               ++this.spr_u233B_;
               this.spr_u00A7_ = var4;
            }
         }

         if (var3 == null) {
            int var10 = (var4 - var6) * 2;
            var3 = new StringBuilder(Math.max(var10, 16));
         }

         var3.append(var2, var6, var4 - var6);
         this.spr_u2326_ = var4;
      } while(this.spr_u2536__u2514_(1));

      throw this.spr_u2524__u2532_(sprrmo.spr_u2156__u201C_("\u0010d1o7g,d$~ ney1x,d\""));
   }

   private IOException spr_u2524__u2532_(String arg0) throws IOException {
      throw new sprtbq((new StringBuilder()).insert(0, arg0).append(this.spr_u2159__u2532_()).toString());
   }

   private String spr_u322C__u20DD__u2533_() throws IOException {
      StringBuilder var1 = null;
      int var2 = 0;

      label51:
      while(true) {
         sprndq var10000 = this;

         while(true) {
            while(var10000.spr_u2326_ + var2 >= this.spr_u2020_) {
               if (var2 >= this.spr_u222E_.length) {
                  if (var1 == null) {
                     var1 = new StringBuilder(Math.max(var2, 16));
                  }

                  var1.append(this.spr_u222E_, this.spr_u2326_, var2);
                  this.spr_u2326_ += var2;
                  var2 = 0;
                  if (!this.spr_u2536__u2514_(1)) {
                     break label51;
                  }
                  continue label51;
               }

               if (!this.spr_u2536__u2514_(var2 + 1)) {
                  break label51;
               }

               var10000 = this;
            }

            switch (this.spr_u222E_[this.spr_u2326_ + var2]) {
               case '\t':
               case '\n':
               case '\f':
               case '\r':
               case ' ':
               case ',':
               case ':':
               case '[':
               case ']':
               case '{':
               case '}':
                  break label51;
               case '#':
               case '/':
               case ';':
               case '=':
               case '\\':

                  this.spr_u232B__u2531_();
                  break label51;
               default:
                  ++var2;
                  var10000 = this;
            }
         }
      }

      String var3 = null == var1 ? new String(this.spr_u222E_, this.spr_u2326_, var2) : var1.append(this.spr_u222E_, this.spr_u2326_, var2).toString();
      this.spr_u2326_ += var2;
      return var3;
   }

   private int spr_u2540__u2532_(boolean arg0) throws IOException {
      char[] var2 = this.spr_u222E_;
      int var3 = this.spr_u2326_;
      int var4 = this.spr_u2020_;

      while(true) {
         int var10000 = var3;

         while(true) {
            if (var10000 == var4) {
               this.spr_u2326_ = var3;
               if (!this.spr_u2536__u2514_(1)) {
                  if (arg0) {
                     throw new EOFException((new StringBuilder()).insert(0, sprrmo.spr_u2156__u201C_("O+nee#*,d5\u007f1")).append(this.spr_u2159__u2532_()).toString());
                  }

                  return -1;
               }

               var3 = this.spr_u2326_;
               var4 = this.spr_u2020_;
            }

            char var5;
            var10000 = var5 = var2[var3];
            ++var3;
            if (var10000 != 10) {
               if (var5 == ' ' || var5 == '\r') {
                  break;
               }

               if (var5 != '\t') {
                  if (var5 != '/') {
                     if (var5 != '#') {
                        this.spr_u2326_ = var3;
                        return var5;
                     }

                     this.spr_u2326_ = var3;
                     this.spr_u232B__u2531_();
                     this.spr_u203B__u2532_();
                     var3 = this.spr_u2326_;
                     var4 = this.spr_u2020_;
                     break;
                  }

                  if ((this.spr_u2326_ = var3) == var4) {
                     --this.spr_u2326_;
                     boolean var6 = this.spr_u2536__u2514_(2);
                     ++this.spr_u2326_;
                     if (!var6) {
                        return var5;
                     }
                  }

                  this.spr_u232B__u2531_();
                  switch (var2[this.spr_u2326_]) {
                     case '*':

                        ++this.spr_u2326_;
                        if (!this.spr_u00A7__u2532_(sprrmo.spr_u2156__u201C_(" j"))) {
                           throw this.spr_u2524__u2532_(sprssp.spr_u2156__u201C_("\"g\u0003l\u0005d\u001eg\u0016}\u0012mWj\u0018d\u001al\u0019}"));
                        }

                        var3 = this.spr_u2326_ + 2;
                        var4 = this.spr_u2020_;
                        var10000 = var3;
                        break;
                     case '/':
                        ++this.spr_u2326_;
                        this.spr_u203B__u2532_();
                        var3 = this.spr_u2326_;
                        var4 = this.spr_u2020_;
                        var10000 = var3;
                        break;
                     default:
                        return var5;
                  }
               } else {
                  var10000 = var3;
               }
            } else {
               var10000 = var3;
               ++this.spr_u233B_;
               this.spr_u00A7_ = var3;
            }
         }
      }
   }

   private void spr_u00B6__u2522_(int arg0) {
      if (this.spr_u2026_ == this.spr_uFEFF__u2014_.length) {
         int var2 = this.spr_u2026_ * 2;
         this.spr_uFEFF__u2014_ = Arrays.copyOf(this.spr_uFEFF__u2014_, var2);
         this.spr_u2019_ = Arrays.copyOf(this.spr_u2019_, var2);
         this.spr_u21A0_ = (String[])Arrays.copyOf(this.spr_u21A0_, var2);
      }

      this.spr_uFEFF__u2014_[this.spr_u2026_++] = arg0;
   }

   private boolean spr_u2536__u2514_(int arg0) throws IOException {
      char[] var2 = this.spr_u222E_;
      this.spr_u00A7_ -= this.spr_u2326_;
      sprndq var10000;
      if (this.spr_u2020_ != this.spr_u2326_) {
         var10000 = this;
         this.spr_u2020_ -= this.spr_u2326_;
         System.arraycopy(var2, this.spr_u2326_, var2, 0, this.spr_u2020_);
      } else {
         var10000 = this;
         this.spr_u2020_ = 0;
      }

      var10000.spr_u2326_ = 0;

      int var3;
      while((var3 = this.spr_u2339_.read(var2, this.spr_u2020_, var2.length - this.spr_u2020_)) != -1) {
         this.spr_u2020_ += var3;
         if (this.spr_u233B_ == 0 && this.spr_u00A7_ == 0 && this.spr_u2020_ > 0 && var2[0] == '\ufeff') {
            ++this.spr_u2326_;
            ++arg0;
            ++this.spr_u00A7_;
         }

         if (this.spr_u2020_ >= arg0) {
            return true;
         }
      }

      return false;
   }

   private boolean spr_u2539__u2532_(char arg0) throws IOException {
      switch (arg0) {
         case 35:
         case 47:
         case 59:
         case 61:
         case 92:
            this.spr_u232B__u2531_();
         case 9:
         case 10:
         case 12:
         case 13:
         case 32:
         case 44:
         case 58:
         case 91:
         case 93:
         case 123:
         case 125:

            return false;
         default:
            return true;
      }
   }

   private void spr_u2022__u2531_(char arg0) throws IOException {
      char[] var2 = this.spr_u222E_;

      do {
         int var3 = this.spr_u2326_;
         int var4 = this.spr_u2020_;

         while(var3 < var4) {
            char var5;
            char var10000 = var5 = var2[var3];
            ++var3;
            if (var10000 == arg0) {
               this.spr_u2326_ = var3;
               return;
            }

            if (var5 == '\\') {
               this.spr_u2326_ = var3;
               this.spr_u233C__u2532_();
               var3 = this.spr_u2326_;
               var4 = this.spr_u2020_;
            } else if (var5 == '\n') {
               ++this.spr_u233B_;
               this.spr_u00A7_ = var3;
            }
         }

         this.spr_u2326_ = var3;
      } while(this.spr_u2536__u2514_(1));

      throw this.spr_u2524__u2532_(sprssp.spr_u2156__u201C_("\\\u0019}\u0012{\u001a`\u0019h\u0003l\u0013)\u0004}\u0005`\u0019n"));
   }

   private void spr_u203B__u2532_() throws IOException {
      while(this.spr_u2326_ < this.spr_u2020_ || this.spr_u2536__u2514_(1)) {
         char var1;
         if ((var1 = this.spr_u222E_[this.spr_u2326_++]) == '\n') {
            ++this.spr_u233B_;
            this.spr_u00A7_ = this.spr_u2326_;
            return;
         }

         if (var1 == '\r') {
            return;
         }
      }

   }

   private /* synthetic */ char spr_u233C__u2532_() throws IOException {
        sprndq sprndq2 = this;
        if (sprndq2.spr_u2326_ == sprndq2.spr_u2020_ && !this.spr_u2536__u2514_(1)) {
            throw this.spr_u2524__u2532_(sprrmo.spr_u2156__u201C_((String)"_+~ x(c+k1o!* y&k5oey {0o+i "));
        }
        char c = this.spr_u222E_[this.spr_u2326_++];
        switch (c) {
            case 'u': {
                if (this.spr_u2326_ + 4 > this.spr_u2020_ && !this.spr_u2536__u2514_(4)) {
                    throw this.spr_u2524__u2532_(sprssp.spr_u2156__u201C_((String)"\"g\u0003l\u0005d\u001eg\u0016}\u0012mWl\u0004j\u0016y\u0012)\u0004l\u0006|\u0012g\u0014l"));
                }
                char c2 = '\u0000';
                int n = this.spr_u2326_;
                int n2 = n + 4;
                int n3 = n;
                while (n3 < n2) {
                    char c3 = this.spr_u222E_[n];
                    c2 = (char)(c2 << 4);
                    if (c3 >= '0' && c3 <= '9') {
                        c2 = (char)(c2 + (c3 - 48));
                    } else if (c3 >= 'a' && c3 <= 'f') {
                        c2 = (char)(c2 + (c3 - 97 + 10));
                    } else if (c3 >= 'A' && c3 <= 'F') {
                        c2 = (char)(c2 + (c3 - 65 + 10));
                    } else {
                        sprndq sprndq3 = this;
                        throw new NumberFormatException(new StringBuilder().insert(0, sprrmo.spr_u2156__u201C_((String)"V0")).append(new String(sprndq3.spr_u222E_, sprndq3.spr_u2326_, 4)).toString());
                    }
                    n3 = ++n;
                }
                this.spr_u2326_ += 4;
                return c2;
            }
            case 't': {
                return '\t';
            }
            case 'b': {
                return '\b';
            }
            case 'n': {
                return '\n';
            }
            case 'r': {
                return '\r';
            }
            case 'f': {
                return '\f';
            }
            case '\n': {
                sprndq sprndq4 = this;
                ++sprndq4.spr_u233B_;
                sprndq4.spr_u00A7_ = sprndq4.spr_u2326_;
            }
            case '\"': 
            case '\'': 
            case '/': 
            case '\\': {
                return c;
            }
        }
        throw this.spr_u2524__u2532_(sprssp.spr_u2156__u201C_((String)"@\u0019\u007f\u0016e\u001emWl\u0004j\u0016y\u0012)\u0004l\u0006|\u0012g\u0014l"));
    }

   private void spr_u2526__u2532_() throws java.io.IOException {
      int recoveredValue0 = this.spr_u2540__u2532_((boolean)(((1 & 1) != 0)));
      int recoveredValue1 = this.spr_u2326_;
      int recoveredValue2 = (recoveredValue1 - 1);
      this.spr_u2326_ = recoveredValue2;
      int recoveredValue3 = this.spr_u2326_;
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (recoveredValue4 + 5);
      int recoveredValue6 = this.spr_u2020_;
      if (recoveredValue5 <= recoveredValue6) {
         char[] recoveredValue7 = this.spr_u222E_;
         char[] recoveredValue8 = recoveredValue7;
         char recoveredValue9 = recoveredValue7[recoveredValue4];
         if (recoveredValue9 != 41) {
            return;
         } else {
            int recoveredValue10 = (recoveredValue4 + 1);
            char recoveredValue11 = recoveredValue8[recoveredValue10];
            if (recoveredValue11 != 93) {
               return;
            } else {
               int recoveredValue12 = (recoveredValue4 + 2);
               char recoveredValue13 = recoveredValue8[recoveredValue12];
               if (recoveredValue13 != 125) {
                  return;
               } else {
                  int recoveredValue14 = (recoveredValue4 + 3);
                  char recoveredValue15 = recoveredValue8[recoveredValue14];
                  if (recoveredValue15 != 39) {
                     return;
                  } else {
                     int recoveredValue16 = (recoveredValue4 + 4);
                     char recoveredValue17 = recoveredValue8[recoveredValue16];
                     if (recoveredValue17 == 10) {
                        int recoveredValue18 = this.spr_u2326_;
                        int recoveredValue19 = (recoveredValue18 + 5);
                        this.spr_u2326_ = recoveredValue19;
                        return;
                     } else {
                        return;
                     }
                  }
               }
            }
         }
      } else {
         boolean recoveredValue20 = this.spr_u2536__u2514_((int)(5));
         if ((recoveredValue20 ? 1 : 0) != 0) {
            char[] recoveredValue21 = this.spr_u222E_;
            char[] recoveredValue22 = recoveredValue21;
            char recoveredValue23 = recoveredValue21[recoveredValue4];
            if (recoveredValue23 != 41) {
               return;
            } else {
               int recoveredValue24 = (recoveredValue4 + 1);
               char recoveredValue25 = recoveredValue22[recoveredValue24];
               if (recoveredValue25 != 93) {
                  return;
               } else {
                  int recoveredValue26 = (recoveredValue4 + 2);
                  char recoveredValue27 = recoveredValue22[recoveredValue26];
                  if (recoveredValue27 != 125) {
                     return;
                  } else {
                     int recoveredValue28 = (recoveredValue4 + 3);
                     char recoveredValue29 = recoveredValue22[recoveredValue28];
                     if (recoveredValue29 != 39) {
                        return;
                     } else {
                        int recoveredValue30 = (recoveredValue4 + 4);
                        char recoveredValue31 = recoveredValue22[recoveredValue30];
                        if (recoveredValue31 == 10) {
                           int recoveredValue32 = this.spr_u2326_;
                           int recoveredValue33 = (recoveredValue32 + 5);
                           this.spr_u2326_ = recoveredValue33;
                           return;
                        } else {
                           return;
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

   private boolean spr_u00A7__u2532_(java.lang.String arg0) throws java.io.IOException {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      int recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprndq recoveredValue2 = (com.spire.presentation.packages.sprndq)(this);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprndq)(recoveredValue2)).spr_u2326_;
         int recoveredValue5 = (recoveredValue4 + recoveredValue1);
         int recoveredValue6 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2020_;
         if (recoveredValue5 <= recoveredValue6) {
            char[] recoveredValue7 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
            int recoveredValue8 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
            char recoveredValue9 = recoveredValue7[recoveredValue8];
            if (recoveredValue9 != 10) {
               int recoveredValue10 = 0;
               int recoveredValue11 = (int)(recoveredValue10);
               int recoveredValue12 = (int)(0);
               looprecoveredValue13: while (true) {
                  if (recoveredValue12 >= recoveredValue1) {
                     return ((1 & 1) != 0);
                  } else {
                     char[] recoveredValue14 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                     int recoveredValue15 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                     int recoveredValue16 = (recoveredValue15 + recoveredValue11);
                     char recoveredValue17 = recoveredValue14[recoveredValue16];
                     char recoveredValue18 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue11));
                     if (recoveredValue17 == recoveredValue18) {
                        int recoveredValue19 = recoveredValue11 + (1);
                        int recoveredValue20 = (int)(recoveredValue19);
                        int recoveredValue21 = (int)(recoveredValue19);
                        recoveredValue11 = recoveredValue20;
                        recoveredValue12 = recoveredValue21;
                        continue looprecoveredValue13;
                     } else {
                        int recoveredValue22 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                        int recoveredValue23 = (recoveredValue22 + 1);
                        ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue23;
                        com.spire.presentation.packages.sprndq recoveredValue24 = (com.spire.presentation.packages.sprndq)(this);
                        recoveredValue2 = recoveredValue24;
                        continue looprecoveredValue3;
                     }
                  }
               }
            } else {
               int recoveredValue25 = ((com.spire.presentation.packages.sprndq)(this)).spr_u233B_;
               int recoveredValue26 = (recoveredValue25 + 1);
               ((com.spire.presentation.packages.sprndq)(this)).spr_u233B_ = recoveredValue26;
               int recoveredValue27 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
               int recoveredValue28 = (recoveredValue27 + 1);
               ((com.spire.presentation.packages.sprndq)(this)).spr_u00A7_ = recoveredValue28;
               int recoveredValue29 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
               int recoveredValue30 = (recoveredValue29 + 1);
               ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue30;
               com.spire.presentation.packages.sprndq recoveredValue31 = (com.spire.presentation.packages.sprndq)(this);
               recoveredValue2 = recoveredValue31;
               continue looprecoveredValue3;
            }
         } else {
            boolean recoveredValue32 = this.spr_u2536__u2514_((int)(recoveredValue1));
            if ((recoveredValue32 ? 1 : 0) == 0) {
               return ((0 & 1) != 0);
            } else {
               char[] recoveredValue33 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
               int recoveredValue34 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
               char recoveredValue35 = recoveredValue33[recoveredValue34];
               if (recoveredValue35 != 10) {
                  int recoveredValue36 = 0;
                  int recoveredValue37 = (int)(recoveredValue36);
                  int recoveredValue38 = (int)(0);
                  looprecoveredValue39: while (true) {
                     if (recoveredValue38 >= recoveredValue1) {
                        return ((1 & 1) != 0);
                     } else {
                        char[] recoveredValue40 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                        int recoveredValue41 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                        int recoveredValue42 = (recoveredValue41 + recoveredValue37);
                        char recoveredValue43 = recoveredValue40[recoveredValue42];
                        char recoveredValue44 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue37));
                        if (recoveredValue43 == recoveredValue44) {
                           int recoveredValue45 = recoveredValue37 + (1);
                           int recoveredValue46 = (int)(recoveredValue45);
                           int recoveredValue47 = (int)(recoveredValue45);
                           recoveredValue37 = recoveredValue46;
                           recoveredValue38 = recoveredValue47;
                           continue looprecoveredValue39;
                        } else {
                           int recoveredValue48 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                           int recoveredValue49 = (recoveredValue48 + 1);
                           ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue49;
                           com.spire.presentation.packages.sprndq recoveredValue50 = (com.spire.presentation.packages.sprndq)(this);
                           recoveredValue2 = recoveredValue50;
                           continue looprecoveredValue3;
                        }
                     }
                  }
               } else {
                  int recoveredValue51 = ((com.spire.presentation.packages.sprndq)(this)).spr_u233B_;
                  int recoveredValue52 = (recoveredValue51 + 1);
                  ((com.spire.presentation.packages.sprndq)(this)).spr_u233B_ = recoveredValue52;
                  int recoveredValue53 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                  int recoveredValue54 = (recoveredValue53 + 1);
                  ((com.spire.presentation.packages.sprndq)(this)).spr_u00A7_ = recoveredValue54;
                  int recoveredValue55 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                  int recoveredValue56 = (recoveredValue55 + 1);
                  ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue56;
                  com.spire.presentation.packages.sprndq recoveredValue57 = (com.spire.presentation.packages.sprndq)(this);
                  recoveredValue2 = recoveredValue57;
                  continue looprecoveredValue3;
               }
            }
         }
      }
   }

   private void spr_u3181__u2533_() throws java.io.IOException {
      looprecoveredValue0: while (true) {
         int recoveredValue1 = 0;
         int recoveredValue2 = (int)(recoveredValue1);
         com.spire.presentation.packages.sprndq recoveredValue3 = (com.spire.presentation.packages.sprndq)(this);
         looprecoveredValue4: while (true) {
            int recoveredValue5 = ((com.spire.presentation.packages.sprndq)(recoveredValue3)).spr_u2326_;
            int recoveredValue6 = (recoveredValue5 + recoveredValue2);
            int recoveredValue7 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2020_;
            if (recoveredValue6 >= recoveredValue7) {
               int recoveredValue8 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
               int recoveredValue9 = (recoveredValue8 + recoveredValue2);
               ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue9;
               boolean recoveredValue10 = this.spr_u2536__u2514_((int)(1));
               if ((recoveredValue10 ? 1 : 0) != 0) {
                  continue looprecoveredValue0;
               } else {
                  return;
               }
            } else {
               char[] recoveredValue11 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
               int recoveredValue12 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
               int recoveredValue13 = (recoveredValue12 + recoveredValue2);
               char recoveredValue14 = recoveredValue11[recoveredValue13];
               switch (recoveredValue14) {
                  case 9: case 10: case 12: case 13: case 32: case 44: case 58: case 91: case 93: case 123: case 125: {
                  com.spire.presentation.packages.sprndq recoveredValue15 = (com.spire.presentation.packages.sprndq)(this);
                  looprecoveredValue16: while (true) {
                     if (0 != 0) {
                        com.spire.presentation.packages.sprndq recoveredValue17 = (com.spire.presentation.packages.sprndq)(recoveredValue15);
                        recoveredValue15 = recoveredValue17;
                        continue looprecoveredValue16;
                     } else {
                        int recoveredValue18 = ((com.spire.presentation.packages.sprndq)(recoveredValue15)).spr_u2326_;
                        int recoveredValue19 = (recoveredValue18 + recoveredValue2);
                        ((com.spire.presentation.packages.sprndq)(recoveredValue15)).spr_u2326_ = recoveredValue19;
                        return;
                     }
                  }
                  }
                  case 35: case 47: case 59: case 61: case 92: {
                  this.spr_u232B__u2531_();
                  com.spire.presentation.packages.sprndq recoveredValue20 = (com.spire.presentation.packages.sprndq)(this);
                  looprecoveredValue21: while (true) {
                     if (0 != 0) {
                        com.spire.presentation.packages.sprndq recoveredValue22 = (com.spire.presentation.packages.sprndq)(recoveredValue20);
                        recoveredValue20 = recoveredValue22;
                        continue looprecoveredValue21;
                     } else {
                        int recoveredValue23 = ((com.spire.presentation.packages.sprndq)(recoveredValue20)).spr_u2326_;
                        int recoveredValue24 = (recoveredValue23 + recoveredValue2);
                        ((com.spire.presentation.packages.sprndq)(recoveredValue20)).spr_u2326_ = recoveredValue24;
                        return;
                     }
                  }
                  }
                  default: {
                  int recoveredValue25 = recoveredValue2 + (1);
                  int recoveredValue26 = (int)(recoveredValue25);
                  com.spire.presentation.packages.sprndq recoveredValue27 = (com.spire.presentation.packages.sprndq)(this);
                  recoveredValue2 = recoveredValue26;
                  recoveredValue3 = recoveredValue27;
                  continue looprecoveredValue4;
                  }
               }
            }
         }
      }
   }

   private int spr_u3020__u2532_() throws java.io.IOException {
      char[] recoveredValue0 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
      char recoveredValue2 = recoveredValue0[recoveredValue1];
      char recoveredValue3 = recoveredValue2;
      if (recoveredValue2 == 116) {
         java.lang.String recoveredValue4 = "true";
         java.lang.String recoveredValue5 = recoveredValue4;
         java.lang.String recoveredValue6 = "#[\"L";
         java.lang.String recoveredValue7 = com.spire.presentation.packages.sprssp.spr_u2156__u201C_((java.lang.String)(recoveredValue6));
         java.lang.String recoveredValue8 = recoveredValue7;
         int recoveredValue9 = 5;
         int recoveredValue10 = ((java.lang.String)(recoveredValue5)).length();
         int recoveredValue11 = recoveredValue10;
         int recoveredValue12 = 1;
         int recoveredValue13 = (int)(recoveredValue3);
         int recoveredValue14 = (int)(recoveredValue12);
         int recoveredValue15 = (int)(1);
         looprecoveredValue16: while (true) {
            if (recoveredValue15 >= recoveredValue11) {
               int recoveredValue17 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
               int recoveredValue18 = (recoveredValue17 + recoveredValue11);
               int recoveredValue19 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2020_;
               if (recoveredValue18 < recoveredValue19) {
                  char[] recoveredValue20 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                  int recoveredValue21 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                  int recoveredValue22 = (recoveredValue21 + recoveredValue11);
                  char recoveredValue23 = recoveredValue20[recoveredValue22];
                  boolean recoveredValue24 = this.spr_u2539__u2532_((char)(recoveredValue23));
                  if (!((recoveredValue24 ? 1 : 0) == 0)) {
                     return (int)(0);
                  }
                  int recoveredValue25 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                  int recoveredValue26 = (recoveredValue25 + recoveredValue11);
                  ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue26;
                  ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = recoveredValue9;
                  return (int)(recoveredValue9);
               } else {
                  int recoveredValue27 = (recoveredValue11 + 1);
                  boolean recoveredValue28 = this.spr_u2536__u2514_((int)(recoveredValue27));
                  if ((recoveredValue28 ? 1 : 0) == 0) {
                     int recoveredValue29 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                     int recoveredValue30 = (recoveredValue29 + recoveredValue11);
                     ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue30;
                     ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = recoveredValue9;
                     return (int)(recoveredValue9);
                  } else {
                     char[] recoveredValue31 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                     int recoveredValue32 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                     int recoveredValue33 = (recoveredValue32 + recoveredValue11);
                     char recoveredValue34 = recoveredValue31[recoveredValue33];
                     boolean recoveredValue35 = this.spr_u2539__u2532_((char)(recoveredValue34));
                     if (!((recoveredValue35 ? 1 : 0) == 0)) {
                        return (int)(0);
                     }
                     int recoveredValue36 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                     int recoveredValue37 = (recoveredValue36 + recoveredValue11);
                     ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue37;
                     ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = recoveredValue9;
                     return (int)(recoveredValue9);
                  }
               }
            } else {
               int recoveredValue38 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
               int recoveredValue39 = (recoveredValue38 + recoveredValue14);
               int recoveredValue40 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2020_;
               if (recoveredValue39 < recoveredValue40) {
                  char[] recoveredValue41 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                  int recoveredValue42 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                  int recoveredValue43 = (recoveredValue42 + recoveredValue14);
                  char recoveredValue44 = recoveredValue41[recoveredValue43];
                  char recoveredValue45 = recoveredValue44;
                  char recoveredValue46 = ((java.lang.String)(recoveredValue5)).charAt((int)(recoveredValue14));
                  if (recoveredValue44 == recoveredValue46) {
                     int recoveredValue47 = recoveredValue14 + (1);
                     int recoveredValue48 = (int)(recoveredValue45);
                     int recoveredValue49 = (int)(recoveredValue47);
                     int recoveredValue50 = (int)(recoveredValue47);
                     recoveredValue13 = recoveredValue48;
                     recoveredValue14 = recoveredValue49;
                     recoveredValue15 = recoveredValue50;
                     continue looprecoveredValue16;
                  } else {
                     char recoveredValue51 = ((java.lang.String)(recoveredValue8)).charAt((int)(recoveredValue14));
                     if (!(recoveredValue45 == recoveredValue51)) {
                        return (int)(0);
                     }
                     int recoveredValue52 = recoveredValue14 + (1);
                     int recoveredValue53 = (int)(recoveredValue45);
                     int recoveredValue54 = (int)(recoveredValue52);
                     int recoveredValue55 = (int)(recoveredValue52);
                     recoveredValue13 = recoveredValue53;
                     recoveredValue14 = recoveredValue54;
                     recoveredValue15 = recoveredValue55;
                     continue looprecoveredValue16;
                  }
               } else {
                  int recoveredValue56 = (recoveredValue14 + 1);
                  boolean recoveredValue57 = this.spr_u2536__u2514_((int)(recoveredValue56));
                  if (!((recoveredValue57 ? 1 : 0) != 0)) {
                     return (int)(0);
                  }
                  char[] recoveredValue58 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                  int recoveredValue59 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                  int recoveredValue60 = (recoveredValue59 + recoveredValue14);
                  char recoveredValue61 = recoveredValue58[recoveredValue60];
                  char recoveredValue62 = recoveredValue61;
                  char recoveredValue63 = ((java.lang.String)(recoveredValue5)).charAt((int)(recoveredValue14));
                  if (recoveredValue61 == recoveredValue63) {
                     int recoveredValue64 = recoveredValue14 + (1);
                     int recoveredValue65 = (int)(recoveredValue62);
                     int recoveredValue66 = (int)(recoveredValue64);
                     int recoveredValue67 = (int)(recoveredValue64);
                     recoveredValue13 = recoveredValue65;
                     recoveredValue14 = recoveredValue66;
                     recoveredValue15 = recoveredValue67;
                     continue looprecoveredValue16;
                  } else {
                     char recoveredValue68 = ((java.lang.String)(recoveredValue8)).charAt((int)(recoveredValue14));
                     if (!(recoveredValue62 == recoveredValue68)) {
                        return (int)(0);
                     }
                     int recoveredValue69 = recoveredValue14 + (1);
                     int recoveredValue70 = (int)(recoveredValue62);
                     int recoveredValue71 = (int)(recoveredValue69);
                     int recoveredValue72 = (int)(recoveredValue69);
                     recoveredValue13 = recoveredValue70;
                     recoveredValue14 = recoveredValue71;
                     recoveredValue15 = recoveredValue72;
                     continue looprecoveredValue16;
                  }
               }
            }
         }
      } else {
         if (recoveredValue3 != 84) {
            if (recoveredValue3 == 102) {
               java.lang.String recoveredValue73 = "false";
               java.lang.String recoveredValue74 = recoveredValue73;
               java.lang.String recoveredValue75 = "\u0003K\tY\u0000";
               java.lang.String recoveredValue76 = com.spire.presentation.packages.sprrmo.spr_u2156__u201C_((java.lang.String)(recoveredValue75));
               java.lang.String recoveredValue77 = recoveredValue76;
               int recoveredValue78 = 6;
               int recoveredValue79 = ((java.lang.String)(recoveredValue74)).length();
               int recoveredValue80 = recoveredValue79;
               int recoveredValue81 = 1;
               int recoveredValue82 = (int)(recoveredValue3);
               int recoveredValue83 = (int)(recoveredValue81);
               int recoveredValue84 = (int)(1);
               looprecoveredValue85: while (true) {
                  if (recoveredValue84 >= recoveredValue80) {
                     int recoveredValue86 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                     int recoveredValue87 = (recoveredValue86 + recoveredValue80);
                     int recoveredValue88 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2020_;
                     if (recoveredValue87 < recoveredValue88) {
                        char[] recoveredValue89 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                        int recoveredValue90 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                        int recoveredValue91 = (recoveredValue90 + recoveredValue80);
                        char recoveredValue92 = recoveredValue89[recoveredValue91];
                        boolean recoveredValue93 = this.spr_u2539__u2532_((char)(recoveredValue92));
                        if (!((recoveredValue93 ? 1 : 0) == 0)) {
                           return (int)(0);
                        }
                        int recoveredValue94 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                        int recoveredValue95 = (recoveredValue94 + recoveredValue80);
                        ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue95;
                        ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = recoveredValue78;
                        return (int)(recoveredValue78);
                     } else {
                        int recoveredValue96 = (recoveredValue80 + 1);
                        boolean recoveredValue97 = this.spr_u2536__u2514_((int)(recoveredValue96));
                        if ((recoveredValue97 ? 1 : 0) == 0) {
                           int recoveredValue98 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                           int recoveredValue99 = (recoveredValue98 + recoveredValue80);
                           ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue99;
                           ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = recoveredValue78;
                           return (int)(recoveredValue78);
                        } else {
                           char[] recoveredValue100 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                           int recoveredValue101 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                           int recoveredValue102 = (recoveredValue101 + recoveredValue80);
                           char recoveredValue103 = recoveredValue100[recoveredValue102];
                           boolean recoveredValue104 = this.spr_u2539__u2532_((char)(recoveredValue103));
                           if (!((recoveredValue104 ? 1 : 0) == 0)) {
                              return (int)(0);
                           }
                           int recoveredValue105 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                           int recoveredValue106 = (recoveredValue105 + recoveredValue80);
                           ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue106;
                           ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = recoveredValue78;
                           return (int)(recoveredValue78);
                        }
                     }
                  } else {
                     int recoveredValue107 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                     int recoveredValue108 = (recoveredValue107 + recoveredValue83);
                     int recoveredValue109 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2020_;
                     if (recoveredValue108 < recoveredValue109) {
                        char[] recoveredValue110 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                        int recoveredValue111 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                        int recoveredValue112 = (recoveredValue111 + recoveredValue83);
                        char recoveredValue113 = recoveredValue110[recoveredValue112];
                        char recoveredValue114 = recoveredValue113;
                        char recoveredValue115 = ((java.lang.String)(recoveredValue74)).charAt((int)(recoveredValue83));
                        if (recoveredValue113 == recoveredValue115) {
                           int recoveredValue116 = recoveredValue83 + (1);
                           int recoveredValue117 = (int)(recoveredValue114);
                           int recoveredValue118 = (int)(recoveredValue116);
                           int recoveredValue119 = (int)(recoveredValue116);
                           recoveredValue82 = recoveredValue117;
                           recoveredValue83 = recoveredValue118;
                           recoveredValue84 = recoveredValue119;
                           continue looprecoveredValue85;
                        } else {
                           char recoveredValue120 = ((java.lang.String)(recoveredValue77)).charAt((int)(recoveredValue83));
                           if (!(recoveredValue114 == recoveredValue120)) {
                              return (int)(0);
                           }
                           int recoveredValue121 = recoveredValue83 + (1);
                           int recoveredValue122 = (int)(recoveredValue114);
                           int recoveredValue123 = (int)(recoveredValue121);
                           int recoveredValue124 = (int)(recoveredValue121);
                           recoveredValue82 = recoveredValue122;
                           recoveredValue83 = recoveredValue123;
                           recoveredValue84 = recoveredValue124;
                           continue looprecoveredValue85;
                        }
                     } else {
                        int recoveredValue125 = (recoveredValue83 + 1);
                        boolean recoveredValue126 = this.spr_u2536__u2514_((int)(recoveredValue125));
                        if (!((recoveredValue126 ? 1 : 0) != 0)) {
                           return (int)(0);
                        }
                        char[] recoveredValue127 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                        int recoveredValue128 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                        int recoveredValue129 = (recoveredValue128 + recoveredValue83);
                        char recoveredValue130 = recoveredValue127[recoveredValue129];
                        char recoveredValue131 = recoveredValue130;
                        char recoveredValue132 = ((java.lang.String)(recoveredValue74)).charAt((int)(recoveredValue83));
                        if (recoveredValue130 == recoveredValue132) {
                           int recoveredValue133 = recoveredValue83 + (1);
                           int recoveredValue134 = (int)(recoveredValue131);
                           int recoveredValue135 = (int)(recoveredValue133);
                           int recoveredValue136 = (int)(recoveredValue133);
                           recoveredValue82 = recoveredValue134;
                           recoveredValue83 = recoveredValue135;
                           recoveredValue84 = recoveredValue136;
                           continue looprecoveredValue85;
                        } else {
                           char recoveredValue137 = ((java.lang.String)(recoveredValue77)).charAt((int)(recoveredValue83));
                           if (!(recoveredValue131 == recoveredValue137)) {
                              return (int)(0);
                           }
                           int recoveredValue138 = recoveredValue83 + (1);
                           int recoveredValue139 = (int)(recoveredValue131);
                           int recoveredValue140 = (int)(recoveredValue138);
                           int recoveredValue141 = (int)(recoveredValue138);
                           recoveredValue82 = recoveredValue139;
                           recoveredValue83 = recoveredValue140;
                           recoveredValue84 = recoveredValue141;
                           continue looprecoveredValue85;
                        }
                     }
                  }
               }
            } else {
               if (recoveredValue3 != 70) {
                  if (recoveredValue3 == 110) {
                     java.lang.String recoveredValue142 = "null";
                     java.lang.String recoveredValue143 = recoveredValue142;
                     java.lang.String recoveredValue144 = "9\\;E";
                     java.lang.String recoveredValue145 = com.spire.presentation.packages.sprssp.spr_u2156__u201C_((java.lang.String)(recoveredValue144));
                     java.lang.String recoveredValue146 = recoveredValue145;
                     int recoveredValue147 = 7;
                     int recoveredValue148 = ((java.lang.String)(recoveredValue143)).length();
                     int recoveredValue149 = recoveredValue148;
                     int recoveredValue150 = 1;
                     int recoveredValue151 = (int)(recoveredValue3);
                     int recoveredValue152 = (int)(recoveredValue150);
                     int recoveredValue153 = (int)(1);
                     looprecoveredValue154: while (true) {
                        if (recoveredValue153 >= recoveredValue149) {
                           int recoveredValue155 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                           int recoveredValue156 = (recoveredValue155 + recoveredValue149);
                           int recoveredValue157 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2020_;
                           if (recoveredValue156 < recoveredValue157) {
                              char[] recoveredValue158 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                              int recoveredValue159 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                              int recoveredValue160 = (recoveredValue159 + recoveredValue149);
                              char recoveredValue161 = recoveredValue158[recoveredValue160];
                              boolean recoveredValue162 = this.spr_u2539__u2532_((char)(recoveredValue161));
                              if (!((recoveredValue162 ? 1 : 0) == 0)) {
                                 return (int)(0);
                              }
                              int recoveredValue163 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                              int recoveredValue164 = (recoveredValue163 + recoveredValue149);
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue164;
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = recoveredValue147;
                              return (int)(recoveredValue147);
                           } else {
                              int recoveredValue165 = (recoveredValue149 + 1);
                              boolean recoveredValue166 = this.spr_u2536__u2514_((int)(recoveredValue165));
                              if ((recoveredValue166 ? 1 : 0) == 0) {
                                 int recoveredValue167 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                 int recoveredValue168 = (recoveredValue167 + recoveredValue149);
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue168;
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = recoveredValue147;
                                 return (int)(recoveredValue147);
                              } else {
                                 char[] recoveredValue169 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                                 int recoveredValue170 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                 int recoveredValue171 = (recoveredValue170 + recoveredValue149);
                                 char recoveredValue172 = recoveredValue169[recoveredValue171];
                                 boolean recoveredValue173 = this.spr_u2539__u2532_((char)(recoveredValue172));
                                 if (!((recoveredValue173 ? 1 : 0) == 0)) {
                                    return (int)(0);
                                 }
                                 int recoveredValue174 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                 int recoveredValue175 = (recoveredValue174 + recoveredValue149);
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue175;
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = recoveredValue147;
                                 return (int)(recoveredValue147);
                              }
                           }
                        } else {
                           int recoveredValue176 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                           int recoveredValue177 = (recoveredValue176 + recoveredValue152);
                           int recoveredValue178 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2020_;
                           if (recoveredValue177 < recoveredValue178) {
                              char[] recoveredValue179 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                              int recoveredValue180 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                              int recoveredValue181 = (recoveredValue180 + recoveredValue152);
                              char recoveredValue182 = recoveredValue179[recoveredValue181];
                              char recoveredValue183 = recoveredValue182;
                              char recoveredValue184 = ((java.lang.String)(recoveredValue143)).charAt((int)(recoveredValue152));
                              if (recoveredValue182 == recoveredValue184) {
                                 int recoveredValue185 = recoveredValue152 + (1);
                                 int recoveredValue186 = (int)(recoveredValue183);
                                 int recoveredValue187 = (int)(recoveredValue185);
                                 int recoveredValue188 = (int)(recoveredValue185);
                                 recoveredValue151 = recoveredValue186;
                                 recoveredValue152 = recoveredValue187;
                                 recoveredValue153 = recoveredValue188;
                                 continue looprecoveredValue154;
                              } else {
                                 char recoveredValue189 = ((java.lang.String)(recoveredValue146)).charAt((int)(recoveredValue152));
                                 if (!(recoveredValue183 == recoveredValue189)) {
                                    return (int)(0);
                                 }
                                 int recoveredValue190 = recoveredValue152 + (1);
                                 int recoveredValue191 = (int)(recoveredValue183);
                                 int recoveredValue192 = (int)(recoveredValue190);
                                 int recoveredValue193 = (int)(recoveredValue190);
                                 recoveredValue151 = recoveredValue191;
                                 recoveredValue152 = recoveredValue192;
                                 recoveredValue153 = recoveredValue193;
                                 continue looprecoveredValue154;
                              }
                           } else {
                              int recoveredValue194 = (recoveredValue152 + 1);
                              boolean recoveredValue195 = this.spr_u2536__u2514_((int)(recoveredValue194));
                              if (!((recoveredValue195 ? 1 : 0) != 0)) {
                                 return (int)(0);
                              }
                              char[] recoveredValue196 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                              int recoveredValue197 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                              int recoveredValue198 = (recoveredValue197 + recoveredValue152);
                              char recoveredValue199 = recoveredValue196[recoveredValue198];
                              char recoveredValue200 = recoveredValue199;
                              char recoveredValue201 = ((java.lang.String)(recoveredValue143)).charAt((int)(recoveredValue152));
                              if (recoveredValue199 == recoveredValue201) {
                                 int recoveredValue202 = recoveredValue152 + (1);
                                 int recoveredValue203 = (int)(recoveredValue200);
                                 int recoveredValue204 = (int)(recoveredValue202);
                                 int recoveredValue205 = (int)(recoveredValue202);
                                 recoveredValue151 = recoveredValue203;
                                 recoveredValue152 = recoveredValue204;
                                 recoveredValue153 = recoveredValue205;
                                 continue looprecoveredValue154;
                              } else {
                                 char recoveredValue206 = ((java.lang.String)(recoveredValue146)).charAt((int)(recoveredValue152));
                                 if (!(recoveredValue200 == recoveredValue206)) {
                                    return (int)(0);
                                 }
                                 int recoveredValue207 = recoveredValue152 + (1);
                                 int recoveredValue208 = (int)(recoveredValue200);
                                 int recoveredValue209 = (int)(recoveredValue207);
                                 int recoveredValue210 = (int)(recoveredValue207);
                                 recoveredValue151 = recoveredValue208;
                                 recoveredValue152 = recoveredValue209;
                                 recoveredValue153 = recoveredValue210;
                                 continue looprecoveredValue154;
                              }
                           }
                        }
                     }
                  } else {
                     if (recoveredValue3 != 78) {
                        return (int)(0);
                     } else {
                        java.lang.String recoveredValue211 = "null";
                        java.lang.String recoveredValue212 = recoveredValue211;
                        java.lang.String recoveredValue213 = "9\\;E";
                        java.lang.String recoveredValue214 = com.spire.presentation.packages.sprssp.spr_u2156__u201C_((java.lang.String)(recoveredValue213));
                        java.lang.String recoveredValue215 = recoveredValue214;
                        int recoveredValue216 = 7;
                        int recoveredValue217 = ((java.lang.String)(recoveredValue212)).length();
                        int recoveredValue218 = recoveredValue217;
                        int recoveredValue219 = 1;
                        int recoveredValue220 = (int)(recoveredValue3);
                        int recoveredValue221 = (int)(recoveredValue219);
                        int recoveredValue222 = (int)(1);
                        looprecoveredValue223: while (true) {
                           if (recoveredValue222 >= recoveredValue218) {
                              int recoveredValue224 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                              int recoveredValue225 = (recoveredValue224 + recoveredValue218);
                              int recoveredValue226 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2020_;
                              if (recoveredValue225 < recoveredValue226) {
                                 char[] recoveredValue227 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                                 int recoveredValue228 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                 int recoveredValue229 = (recoveredValue228 + recoveredValue218);
                                 char recoveredValue230 = recoveredValue227[recoveredValue229];
                                 boolean recoveredValue231 = this.spr_u2539__u2532_((char)(recoveredValue230));
                                 if (!((recoveredValue231 ? 1 : 0) == 0)) {
                                    return (int)(0);
                                 }
                                 int recoveredValue232 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                 int recoveredValue233 = (recoveredValue232 + recoveredValue218);
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue233;
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = recoveredValue216;
                                 return (int)(recoveredValue216);
                              } else {
                                 int recoveredValue234 = (recoveredValue218 + 1);
                                 boolean recoveredValue235 = this.spr_u2536__u2514_((int)(recoveredValue234));
                                 if ((recoveredValue235 ? 1 : 0) == 0) {
                                    int recoveredValue236 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                    int recoveredValue237 = (recoveredValue236 + recoveredValue218);
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue237;
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = recoveredValue216;
                                    return (int)(recoveredValue216);
                                 } else {
                                    char[] recoveredValue238 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                                    int recoveredValue239 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                    int recoveredValue240 = (recoveredValue239 + recoveredValue218);
                                    char recoveredValue241 = recoveredValue238[recoveredValue240];
                                    boolean recoveredValue242 = this.spr_u2539__u2532_((char)(recoveredValue241));
                                    if (!((recoveredValue242 ? 1 : 0) == 0)) {
                                       return (int)(0);
                                    }
                                    int recoveredValue243 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                    int recoveredValue244 = (recoveredValue243 + recoveredValue218);
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue244;
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = recoveredValue216;
                                    return (int)(recoveredValue216);
                                 }
                              }
                           } else {
                              int recoveredValue245 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                              int recoveredValue246 = (recoveredValue245 + recoveredValue221);
                              int recoveredValue247 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2020_;
                              if (recoveredValue246 < recoveredValue247) {
                                 char[] recoveredValue248 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                                 int recoveredValue249 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                 int recoveredValue250 = (recoveredValue249 + recoveredValue221);
                                 char recoveredValue251 = recoveredValue248[recoveredValue250];
                                 char recoveredValue252 = recoveredValue251;
                                 char recoveredValue253 = ((java.lang.String)(recoveredValue212)).charAt((int)(recoveredValue221));
                                 if (recoveredValue251 == recoveredValue253) {
                                    int recoveredValue254 = recoveredValue221 + (1);
                                    int recoveredValue255 = (int)(recoveredValue252);
                                    int recoveredValue256 = (int)(recoveredValue254);
                                    int recoveredValue257 = (int)(recoveredValue254);
                                    recoveredValue220 = recoveredValue255;
                                    recoveredValue221 = recoveredValue256;
                                    recoveredValue222 = recoveredValue257;
                                    continue looprecoveredValue223;
                                 } else {
                                    char recoveredValue258 = ((java.lang.String)(recoveredValue215)).charAt((int)(recoveredValue221));
                                    if (!(recoveredValue252 == recoveredValue258)) {
                                       return (int)(0);
                                    }
                                    int recoveredValue259 = recoveredValue221 + (1);
                                    int recoveredValue260 = (int)(recoveredValue252);
                                    int recoveredValue261 = (int)(recoveredValue259);
                                    int recoveredValue262 = (int)(recoveredValue259);
                                    recoveredValue220 = recoveredValue260;
                                    recoveredValue221 = recoveredValue261;
                                    recoveredValue222 = recoveredValue262;
                                    continue looprecoveredValue223;
                                 }
                              } else {
                                 int recoveredValue263 = (recoveredValue221 + 1);
                                 boolean recoveredValue264 = this.spr_u2536__u2514_((int)(recoveredValue263));
                                 if (!((recoveredValue264 ? 1 : 0) != 0)) {
                                    return (int)(0);
                                 }
                                 char[] recoveredValue265 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                                 int recoveredValue266 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                 int recoveredValue267 = (recoveredValue266 + recoveredValue221);
                                 char recoveredValue268 = recoveredValue265[recoveredValue267];
                                 char recoveredValue269 = recoveredValue268;
                                 char recoveredValue270 = ((java.lang.String)(recoveredValue212)).charAt((int)(recoveredValue221));
                                 if (recoveredValue268 == recoveredValue270) {
                                    int recoveredValue271 = recoveredValue221 + (1);
                                    int recoveredValue272 = (int)(recoveredValue269);
                                    int recoveredValue273 = (int)(recoveredValue271);
                                    int recoveredValue274 = (int)(recoveredValue271);
                                    recoveredValue220 = recoveredValue272;
                                    recoveredValue221 = recoveredValue273;
                                    recoveredValue222 = recoveredValue274;
                                    continue looprecoveredValue223;
                                 } else {
                                    char recoveredValue275 = ((java.lang.String)(recoveredValue215)).charAt((int)(recoveredValue221));
                                    if (!(recoveredValue269 == recoveredValue275)) {
                                       return (int)(0);
                                    }
                                    int recoveredValue276 = recoveredValue221 + (1);
                                    int recoveredValue277 = (int)(recoveredValue269);
                                    int recoveredValue278 = (int)(recoveredValue276);
                                    int recoveredValue279 = (int)(recoveredValue276);
                                    recoveredValue220 = recoveredValue277;
                                    recoveredValue221 = recoveredValue278;
                                    recoveredValue222 = recoveredValue279;
                                    continue looprecoveredValue223;
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  java.lang.String recoveredValue280 = "false";
                  java.lang.String recoveredValue281 = recoveredValue280;
                  java.lang.String recoveredValue282 = "\u0003K\tY\u0000";
                  java.lang.String recoveredValue283 = com.spire.presentation.packages.sprrmo.spr_u2156__u201C_((java.lang.String)(recoveredValue282));
                  java.lang.String recoveredValue284 = recoveredValue283;
                  int recoveredValue285 = 6;
                  int recoveredValue286 = ((java.lang.String)(recoveredValue281)).length();
                  int recoveredValue287 = recoveredValue286;
                  int recoveredValue288 = 1;
                  int recoveredValue289 = (int)(recoveredValue3);
                  int recoveredValue290 = (int)(recoveredValue288);
                  int recoveredValue291 = (int)(1);
                  looprecoveredValue292: while (true) {
                     if (recoveredValue291 >= recoveredValue287) {
                        int recoveredValue293 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                        int recoveredValue294 = (recoveredValue293 + recoveredValue287);
                        int recoveredValue295 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2020_;
                        if (recoveredValue294 < recoveredValue295) {
                           char[] recoveredValue296 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                           int recoveredValue297 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                           int recoveredValue298 = (recoveredValue297 + recoveredValue287);
                           char recoveredValue299 = recoveredValue296[recoveredValue298];
                           boolean recoveredValue300 = this.spr_u2539__u2532_((char)(recoveredValue299));
                           if (!((recoveredValue300 ? 1 : 0) == 0)) {
                              return (int)(0);
                           }
                           int recoveredValue301 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                           int recoveredValue302 = (recoveredValue301 + recoveredValue287);
                           ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue302;
                           ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = recoveredValue285;
                           return (int)(recoveredValue285);
                        } else {
                           int recoveredValue303 = (recoveredValue287 + 1);
                           boolean recoveredValue304 = this.spr_u2536__u2514_((int)(recoveredValue303));
                           if ((recoveredValue304 ? 1 : 0) == 0) {
                              int recoveredValue305 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                              int recoveredValue306 = (recoveredValue305 + recoveredValue287);
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue306;
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = recoveredValue285;
                              return (int)(recoveredValue285);
                           } else {
                              char[] recoveredValue307 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                              int recoveredValue308 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                              int recoveredValue309 = (recoveredValue308 + recoveredValue287);
                              char recoveredValue310 = recoveredValue307[recoveredValue309];
                              boolean recoveredValue311 = this.spr_u2539__u2532_((char)(recoveredValue310));
                              if (!((recoveredValue311 ? 1 : 0) == 0)) {
                                 return (int)(0);
                              }
                              int recoveredValue312 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                              int recoveredValue313 = (recoveredValue312 + recoveredValue287);
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue313;
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = recoveredValue285;
                              return (int)(recoveredValue285);
                           }
                        }
                     } else {
                        int recoveredValue314 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                        int recoveredValue315 = (recoveredValue314 + recoveredValue290);
                        int recoveredValue316 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2020_;
                        if (recoveredValue315 < recoveredValue316) {
                           char[] recoveredValue317 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                           int recoveredValue318 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                           int recoveredValue319 = (recoveredValue318 + recoveredValue290);
                           char recoveredValue320 = recoveredValue317[recoveredValue319];
                           char recoveredValue321 = recoveredValue320;
                           char recoveredValue322 = ((java.lang.String)(recoveredValue281)).charAt((int)(recoveredValue290));
                           if (recoveredValue320 == recoveredValue322) {
                              int recoveredValue323 = recoveredValue290 + (1);
                              int recoveredValue324 = (int)(recoveredValue321);
                              int recoveredValue325 = (int)(recoveredValue323);
                              int recoveredValue326 = (int)(recoveredValue323);
                              recoveredValue289 = recoveredValue324;
                              recoveredValue290 = recoveredValue325;
                              recoveredValue291 = recoveredValue326;
                              continue looprecoveredValue292;
                           } else {
                              char recoveredValue327 = ((java.lang.String)(recoveredValue284)).charAt((int)(recoveredValue290));
                              if (!(recoveredValue321 == recoveredValue327)) {
                                 return (int)(0);
                              }
                              int recoveredValue328 = recoveredValue290 + (1);
                              int recoveredValue329 = (int)(recoveredValue321);
                              int recoveredValue330 = (int)(recoveredValue328);
                              int recoveredValue331 = (int)(recoveredValue328);
                              recoveredValue289 = recoveredValue329;
                              recoveredValue290 = recoveredValue330;
                              recoveredValue291 = recoveredValue331;
                              continue looprecoveredValue292;
                           }
                        } else {
                           int recoveredValue332 = (recoveredValue290 + 1);
                           boolean recoveredValue333 = this.spr_u2536__u2514_((int)(recoveredValue332));
                           if (!((recoveredValue333 ? 1 : 0) != 0)) {
                              return (int)(0);
                           }
                           char[] recoveredValue334 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                           int recoveredValue335 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                           int recoveredValue336 = (recoveredValue335 + recoveredValue290);
                           char recoveredValue337 = recoveredValue334[recoveredValue336];
                           char recoveredValue338 = recoveredValue337;
                           char recoveredValue339 = ((java.lang.String)(recoveredValue281)).charAt((int)(recoveredValue290));
                           if (recoveredValue337 == recoveredValue339) {
                              int recoveredValue340 = recoveredValue290 + (1);
                              int recoveredValue341 = (int)(recoveredValue338);
                              int recoveredValue342 = (int)(recoveredValue340);
                              int recoveredValue343 = (int)(recoveredValue340);
                              recoveredValue289 = recoveredValue341;
                              recoveredValue290 = recoveredValue342;
                              recoveredValue291 = recoveredValue343;
                              continue looprecoveredValue292;
                           } else {
                              char recoveredValue344 = ((java.lang.String)(recoveredValue284)).charAt((int)(recoveredValue290));
                              if (!(recoveredValue338 == recoveredValue344)) {
                                 return (int)(0);
                              }
                              int recoveredValue345 = recoveredValue290 + (1);
                              int recoveredValue346 = (int)(recoveredValue338);
                              int recoveredValue347 = (int)(recoveredValue345);
                              int recoveredValue348 = (int)(recoveredValue345);
                              recoveredValue289 = recoveredValue346;
                              recoveredValue290 = recoveredValue347;
                              recoveredValue291 = recoveredValue348;
                              continue looprecoveredValue292;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            java.lang.String recoveredValue349 = "true";
            java.lang.String recoveredValue350 = recoveredValue349;
            java.lang.String recoveredValue351 = "#[\"L";
            java.lang.String recoveredValue352 = com.spire.presentation.packages.sprssp.spr_u2156__u201C_((java.lang.String)(recoveredValue351));
            java.lang.String recoveredValue353 = recoveredValue352;
            int recoveredValue354 = 5;
            int recoveredValue355 = ((java.lang.String)(recoveredValue350)).length();
            int recoveredValue356 = recoveredValue355;
            int recoveredValue357 = 1;
            int recoveredValue358 = (int)(recoveredValue3);
            int recoveredValue359 = (int)(recoveredValue357);
            int recoveredValue360 = (int)(1);
            looprecoveredValue361: while (true) {
               if (recoveredValue360 >= recoveredValue356) {
                  int recoveredValue362 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                  int recoveredValue363 = (recoveredValue362 + recoveredValue356);
                  int recoveredValue364 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2020_;
                  if (recoveredValue363 < recoveredValue364) {
                     char[] recoveredValue365 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                     int recoveredValue366 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                     int recoveredValue367 = (recoveredValue366 + recoveredValue356);
                     char recoveredValue368 = recoveredValue365[recoveredValue367];
                     boolean recoveredValue369 = this.spr_u2539__u2532_((char)(recoveredValue368));
                     if (!((recoveredValue369 ? 1 : 0) == 0)) {
                        return (int)(0);
                     }
                     int recoveredValue370 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                     int recoveredValue371 = (recoveredValue370 + recoveredValue356);
                     ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue371;
                     ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = recoveredValue354;
                     return (int)(recoveredValue354);
                  } else {
                     int recoveredValue372 = (recoveredValue356 + 1);
                     boolean recoveredValue373 = this.spr_u2536__u2514_((int)(recoveredValue372));
                     if ((recoveredValue373 ? 1 : 0) == 0) {
                        int recoveredValue374 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                        int recoveredValue375 = (recoveredValue374 + recoveredValue356);
                        ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue375;
                        ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = recoveredValue354;
                        return (int)(recoveredValue354);
                     } else {
                        char[] recoveredValue376 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                        int recoveredValue377 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                        int recoveredValue378 = (recoveredValue377 + recoveredValue356);
                        char recoveredValue379 = recoveredValue376[recoveredValue378];
                        boolean recoveredValue380 = this.spr_u2539__u2532_((char)(recoveredValue379));
                        if (!((recoveredValue380 ? 1 : 0) == 0)) {
                           return (int)(0);
                        }
                        int recoveredValue381 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                        int recoveredValue382 = (recoveredValue381 + recoveredValue356);
                        ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue382;
                        ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = recoveredValue354;
                        return (int)(recoveredValue354);
                     }
                  }
               } else {
                  int recoveredValue383 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                  int recoveredValue384 = (recoveredValue383 + recoveredValue359);
                  int recoveredValue385 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2020_;
                  if (recoveredValue384 < recoveredValue385) {
                     char[] recoveredValue386 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                     int recoveredValue387 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                     int recoveredValue388 = (recoveredValue387 + recoveredValue359);
                     char recoveredValue389 = recoveredValue386[recoveredValue388];
                     char recoveredValue390 = recoveredValue389;
                     char recoveredValue391 = ((java.lang.String)(recoveredValue350)).charAt((int)(recoveredValue359));
                     if (recoveredValue389 == recoveredValue391) {
                        int recoveredValue392 = recoveredValue359 + (1);
                        int recoveredValue393 = (int)(recoveredValue390);
                        int recoveredValue394 = (int)(recoveredValue392);
                        int recoveredValue395 = (int)(recoveredValue392);
                        recoveredValue358 = recoveredValue393;
                        recoveredValue359 = recoveredValue394;
                        recoveredValue360 = recoveredValue395;
                        continue looprecoveredValue361;
                     } else {
                        char recoveredValue396 = ((java.lang.String)(recoveredValue353)).charAt((int)(recoveredValue359));
                        if (!(recoveredValue390 == recoveredValue396)) {
                           return (int)(0);
                        }
                        int recoveredValue397 = recoveredValue359 + (1);
                        int recoveredValue398 = (int)(recoveredValue390);
                        int recoveredValue399 = (int)(recoveredValue397);
                        int recoveredValue400 = (int)(recoveredValue397);
                        recoveredValue358 = recoveredValue398;
                        recoveredValue359 = recoveredValue399;
                        recoveredValue360 = recoveredValue400;
                        continue looprecoveredValue361;
                     }
                  } else {
                     int recoveredValue401 = (recoveredValue359 + 1);
                     boolean recoveredValue402 = this.spr_u2536__u2514_((int)(recoveredValue401));
                     if (!((recoveredValue402 ? 1 : 0) != 0)) {
                        return (int)(0);
                     }
                     char[] recoveredValue403 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
                     int recoveredValue404 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                     int recoveredValue405 = (recoveredValue404 + recoveredValue359);
                     char recoveredValue406 = recoveredValue403[recoveredValue405];
                     char recoveredValue407 = recoveredValue406;
                     char recoveredValue408 = ((java.lang.String)(recoveredValue350)).charAt((int)(recoveredValue359));
                     if (recoveredValue406 == recoveredValue408) {
                        int recoveredValue409 = recoveredValue359 + (1);
                        int recoveredValue410 = (int)(recoveredValue407);
                        int recoveredValue411 = (int)(recoveredValue409);
                        int recoveredValue412 = (int)(recoveredValue409);
                        recoveredValue358 = recoveredValue410;
                        recoveredValue359 = recoveredValue411;
                        recoveredValue360 = recoveredValue412;
                        continue looprecoveredValue361;
                     } else {
                        char recoveredValue413 = ((java.lang.String)(recoveredValue353)).charAt((int)(recoveredValue359));
                        if (!(recoveredValue407 == recoveredValue413)) {
                           return (int)(0);
                        }
                        int recoveredValue414 = recoveredValue359 + (1);
                        int recoveredValue415 = (int)(recoveredValue407);
                        int recoveredValue416 = (int)(recoveredValue414);
                        int recoveredValue417 = (int)(recoveredValue414);
                        recoveredValue358 = recoveredValue415;
                        recoveredValue359 = recoveredValue416;
                        recoveredValue360 = recoveredValue417;
                        continue looprecoveredValue361;
                     }
                  }
               }
            }
         }
      }
   }

   private int spr_u2555__u2532_() throws java.io.IOException {
      char[] recoveredValue0 = ((com.spire.presentation.packages.sprndq)(this)).spr_u222E_;
      char[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2020_;
      int recoveredValue5 = recoveredValue4;
      long recoveredValue6 = 0L;
      int recoveredValue7 = 0;
      int recoveredValue8 = 1;
      int recoveredValue9 = 0;
      int recoveredValue10 = 0;
      int recoveredValue11 = (int)(recoveredValue3);
      int recoveredValue12 = (int)(recoveredValue5);
      long recoveredValue13 = (long)(recoveredValue6);
      int recoveredValue14 = (int)(recoveredValue7);
      int recoveredValue15 = (int)(recoveredValue8);
      int recoveredValue16 = (int)(recoveredValue9);
      int recoveredValue17 = (int)(recoveredValue10);
      int recoveredValue18 = (int)(recoveredValue3);
      looprecoveredValue19: while (true) {
         int recoveredValue20 = (recoveredValue18 + recoveredValue17);
         if (recoveredValue20 != recoveredValue12) {
            int recoveredValue21 = (recoveredValue11 + recoveredValue17);
            char recoveredValue22 = recoveredValue1[recoveredValue21];
            char recoveredValue23 = recoveredValue22;
            switch (recoveredValue22) {
               case 43: {
               int recoveredValue24 = (int)(recoveredValue16);
               int recoveredValue25 = (int)(recoveredValue16);
               looprecoveredValue26: while (true) {
                  if (0 != 0) {
                     int recoveredValue27 = (int)(recoveredValue24);
                     int recoveredValue28 = (int)(recoveredValue25);
                     recoveredValue24 = recoveredValue27;
                     recoveredValue25 = recoveredValue28;
                     continue looprecoveredValue26;
                  } else {
                     if (recoveredValue25 != 5) {
                        return (int)(0);
                     } else {
                        int recoveredValue29 = 6;
                        int recoveredValue30 = recoveredValue17 + (1);
                        int recoveredValue31 = (int)(recoveredValue11);
                        int recoveredValue32 = (int)(recoveredValue12);
                        long recoveredValue33 = (long)(recoveredValue13);
                        int recoveredValue34 = (int)(recoveredValue14);
                        int recoveredValue35 = (int)(recoveredValue15);
                        int recoveredValue36 = (int)(recoveredValue29);
                        int recoveredValue37 = (int)(recoveredValue30);
                        int recoveredValue38 = (int)(recoveredValue11);
                        recoveredValue11 = recoveredValue31;
                        recoveredValue12 = recoveredValue32;
                        recoveredValue13 = recoveredValue33;
                        recoveredValue14 = recoveredValue34;
                        recoveredValue15 = recoveredValue35;
                        recoveredValue16 = recoveredValue36;
                        recoveredValue17 = recoveredValue37;
                        recoveredValue18 = recoveredValue38;
                        continue looprecoveredValue19;
                     }
                  }
               }
               }
               case 45: {
               if (recoveredValue16 != 0) {
                  if (recoveredValue16 != 5) {
                     return (int)(0);
                  } else {
                     int recoveredValue39 = 6;
                     int recoveredValue40 = recoveredValue17 + (1);
                     int recoveredValue41 = (int)(recoveredValue11);
                     int recoveredValue42 = (int)(recoveredValue12);
                     long recoveredValue43 = (long)(recoveredValue13);
                     int recoveredValue44 = (int)(recoveredValue14);
                     int recoveredValue45 = (int)(recoveredValue15);
                     int recoveredValue46 = (int)(recoveredValue39);
                     int recoveredValue47 = (int)(recoveredValue40);
                     int recoveredValue48 = (int)(recoveredValue11);
                     recoveredValue11 = recoveredValue41;
                     recoveredValue12 = recoveredValue42;
                     recoveredValue13 = recoveredValue43;
                     recoveredValue14 = recoveredValue44;
                     recoveredValue15 = recoveredValue45;
                     recoveredValue16 = recoveredValue46;
                     recoveredValue17 = recoveredValue47;
                     recoveredValue18 = recoveredValue48;
                     continue looprecoveredValue19;
                  }
               } else {
                  int recoveredValue49 = 1;
                  int recoveredValue50 = 1;
                  int recoveredValue51 = recoveredValue17 + (1);
                  int recoveredValue52 = (int)(recoveredValue11);
                  int recoveredValue53 = (int)(recoveredValue12);
                  long recoveredValue54 = (long)(recoveredValue13);
                  int recoveredValue55 = (int)(recoveredValue49);
                  int recoveredValue56 = (int)(recoveredValue15);
                  int recoveredValue57 = (int)(recoveredValue50);
                  int recoveredValue58 = (int)(recoveredValue51);
                  int recoveredValue59 = (int)(recoveredValue11);
                  recoveredValue11 = recoveredValue52;
                  recoveredValue12 = recoveredValue53;
                  recoveredValue13 = recoveredValue54;
                  recoveredValue14 = recoveredValue55;
                  recoveredValue15 = recoveredValue56;
                  recoveredValue16 = recoveredValue57;
                  recoveredValue17 = recoveredValue58;
                  recoveredValue18 = recoveredValue59;
                  continue looprecoveredValue19;
               }
               }
               case 46: {
               if (recoveredValue16 != 2) {
                  return (int)(0);
               } else {
                  int recoveredValue60 = 3;
                  int recoveredValue61 = recoveredValue17 + (1);
                  int recoveredValue62 = (int)(recoveredValue11);
                  int recoveredValue63 = (int)(recoveredValue12);
                  long recoveredValue64 = (long)(recoveredValue13);
                  int recoveredValue65 = (int)(recoveredValue14);
                  int recoveredValue66 = (int)(recoveredValue15);
                  int recoveredValue67 = (int)(recoveredValue60);
                  int recoveredValue68 = (int)(recoveredValue61);
                  int recoveredValue69 = (int)(recoveredValue11);
                  recoveredValue11 = recoveredValue62;
                  recoveredValue12 = recoveredValue63;
                  recoveredValue13 = recoveredValue64;
                  recoveredValue14 = recoveredValue65;
                  recoveredValue15 = recoveredValue66;
                  recoveredValue16 = recoveredValue67;
                  recoveredValue17 = recoveredValue68;
                  recoveredValue18 = recoveredValue69;
                  continue looprecoveredValue19;
               }
               }
               case 69: case 101: {
               if (recoveredValue16 == 2) {
                  int recoveredValue70 = 5;
                  int recoveredValue71 = recoveredValue17 + (1);
                  int recoveredValue72 = (int)(recoveredValue11);
                  int recoveredValue73 = (int)(recoveredValue12);
                  long recoveredValue74 = (long)(recoveredValue13);
                  int recoveredValue75 = (int)(recoveredValue14);
                  int recoveredValue76 = (int)(recoveredValue15);
                  int recoveredValue77 = (int)(recoveredValue70);
                  int recoveredValue78 = (int)(recoveredValue71);
                  int recoveredValue79 = (int)(recoveredValue11);
                  recoveredValue11 = recoveredValue72;
                  recoveredValue12 = recoveredValue73;
                  recoveredValue13 = recoveredValue74;
                  recoveredValue14 = recoveredValue75;
                  recoveredValue15 = recoveredValue76;
                  recoveredValue16 = recoveredValue77;
                  recoveredValue17 = recoveredValue78;
                  recoveredValue18 = recoveredValue79;
                  continue looprecoveredValue19;
               } else {
                  if (recoveredValue16 != 4) {
                     return (int)(0);
                  } else {
                     int recoveredValue80 = 5;
                     int recoveredValue81 = recoveredValue17 + (1);
                     int recoveredValue82 = (int)(recoveredValue11);
                     int recoveredValue83 = (int)(recoveredValue12);
                     long recoveredValue84 = (long)(recoveredValue13);
                     int recoveredValue85 = (int)(recoveredValue14);
                     int recoveredValue86 = (int)(recoveredValue15);
                     int recoveredValue87 = (int)(recoveredValue80);
                     int recoveredValue88 = (int)(recoveredValue81);
                     int recoveredValue89 = (int)(recoveredValue11);
                     recoveredValue11 = recoveredValue82;
                     recoveredValue12 = recoveredValue83;
                     recoveredValue13 = recoveredValue84;
                     recoveredValue14 = recoveredValue85;
                     recoveredValue15 = recoveredValue86;
                     recoveredValue16 = recoveredValue87;
                     recoveredValue17 = recoveredValue88;
                     recoveredValue18 = recoveredValue89;
                     continue looprecoveredValue19;
                  }
               }
               }
               default: {
               if (recoveredValue23 < 48) {
                  boolean recoveredValue90 = this.spr_u2539__u2532_((char)(recoveredValue23));
                  if ((recoveredValue90 ? 1 : 0) != 0) {
                     return (int)(0);
                  } else {
                     if (recoveredValue16 != 2) {
                        if (recoveredValue16 == 2) {
                           ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                           ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                           return (int)(16);
                        } else {
                           if (recoveredValue16 == 4) {
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                              return (int)(16);
                           } else {
                              if (!(recoveredValue16 != 7)) {
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                 return (int)(16);
                              }
                              return (int)(0);
                           }
                        }
                     } else {
                        if (recoveredValue15 == 0) {
                           if (recoveredValue16 == 2) {
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                              return (int)(16);
                           } else {
                              if (recoveredValue16 == 4) {
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                 return (int)(16);
                              } else {
                                 if (!(recoveredValue16 != 7)) {
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                    return (int)(16);
                                 }
                                 return (int)(0);
                              }
                           }
                        } else {
                           int recoveredValue91 = (recoveredValue13 > -9223372036854775808L ? 1 : recoveredValue13 == -9223372036854775808L ? 0 : -1);
                           if (recoveredValue91 != 0) {
                              int recoveredValue92 = (recoveredValue13 > 0L ? 1 : recoveredValue13 == 0L ? 0 : -1);
                              if (recoveredValue92 != 0) {
                                 long recoveredValue97;
                                 joinrecoveredValue93: {
                           if (recoveredValue14 == 0) {
                                    long recoveredValue94 = -(recoveredValue13);
                                    recoveredValue97 = (long)(recoveredValue94);
                                    break joinrecoveredValue93;
                                 } else {
                                    recoveredValue97 = (long)(recoveredValue13);
                                    break joinrecoveredValue93;
                                 }
                                 }
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u224C_ = recoveredValue97;
                                 int recoveredValue98 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                 int recoveredValue99 = (recoveredValue98 + recoveredValue17);
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue99;
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 15;
                                 return (int)(15);
                              } else {
                                 if (!(0 != recoveredValue14)) {
                                    long recoveredValue104;
                                    joinrecoveredValue100: {
                              if (recoveredValue14 == 0) {
                                       long recoveredValue101 = -(recoveredValue13);
                                       recoveredValue104 = (long)(recoveredValue101);
                                       break joinrecoveredValue100;
                                    } else {
                                       recoveredValue104 = (long)(recoveredValue13);
                                       break joinrecoveredValue100;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u224C_ = recoveredValue104;
                                    int recoveredValue105 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                    int recoveredValue106 = (recoveredValue105 + recoveredValue17);
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue106;
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 15;
                                    return (int)(15);
                                 }
                                 if (recoveredValue16 == 2) {
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                    return (int)(16);
                                 } else {
                                    if (recoveredValue16 == 4) {
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                       return (int)(16);
                                    } else {
                                       if (!(recoveredValue16 != 7)) {
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                          return (int)(16);
                                       }
                                       return (int)(0);
                                    }
                                 }
                              }
                           } else {
                              if (recoveredValue14 == 0) {
                                 if (recoveredValue16 == 2) {
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                    return (int)(16);
                                 } else {
                                    if (recoveredValue16 == 4) {
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                       return (int)(16);
                                    } else {
                                       if (!(recoveredValue16 != 7)) {
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                          return (int)(16);
                                       }
                                       return (int)(0);
                                    }
                                 }
                              } else {
                                 int recoveredValue107 = (recoveredValue13 > 0L ? 1 : recoveredValue13 == 0L ? 0 : -1);
                                 if (recoveredValue107 != 0) {
                                    long recoveredValue112;
                                    joinrecoveredValue108: {
                              if (recoveredValue14 == 0) {
                                       long recoveredValue109 = -(recoveredValue13);
                                       recoveredValue112 = (long)(recoveredValue109);
                                       break joinrecoveredValue108;
                                    } else {
                                       recoveredValue112 = (long)(recoveredValue13);
                                       break joinrecoveredValue108;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u224C_ = recoveredValue112;
                                    int recoveredValue113 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                    int recoveredValue114 = (recoveredValue113 + recoveredValue17);
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue114;
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 15;
                                    return (int)(15);
                                 } else {
                                    if (!(0 != recoveredValue14)) {
                                       long recoveredValue119;
                                       joinrecoveredValue115: {
                                 if (recoveredValue14 == 0) {
                                          long recoveredValue116 = -(recoveredValue13);
                                          recoveredValue119 = (long)(recoveredValue116);
                                          break joinrecoveredValue115;
                                       } else {
                                          recoveredValue119 = (long)(recoveredValue13);
                                          break joinrecoveredValue115;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u224C_ = recoveredValue119;
                                       int recoveredValue120 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                       int recoveredValue121 = (recoveredValue120 + recoveredValue17);
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue121;
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 15;
                                       return (int)(15);
                                    }
                                    if (recoveredValue16 == 2) {
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                       return (int)(16);
                                    } else {
                                       if (recoveredValue16 == 4) {
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                          return (int)(16);
                                       } else {
                                          if (!(recoveredValue16 != 7)) {
                                             ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                             ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                             return (int)(16);
                                          }
                                          return (int)(0);
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  if (recoveredValue23 <= 57) {
                     if (recoveredValue16 == 1) {
                        int recoveredValue122 = (recoveredValue23 - 48);
                        int recoveredValue123 = -(recoveredValue122);
                        long recoveredValue124 = (long)(recoveredValue123);
                        long recoveredValue125 = recoveredValue124;
                        int recoveredValue126 = 2;
                        int recoveredValue127 = recoveredValue17 + (1);
                        int recoveredValue128 = (int)(recoveredValue11);
                        int recoveredValue129 = (int)(recoveredValue12);
                        long recoveredValue130 = (long)(recoveredValue125);
                        int recoveredValue131 = (int)(recoveredValue14);
                        int recoveredValue132 = (int)(recoveredValue15);
                        int recoveredValue133 = (int)(recoveredValue126);
                        int recoveredValue134 = (int)(recoveredValue127);
                        int recoveredValue135 = (int)(recoveredValue11);
                        recoveredValue11 = recoveredValue128;
                        recoveredValue12 = recoveredValue129;
                        recoveredValue13 = recoveredValue130;
                        recoveredValue14 = recoveredValue131;
                        recoveredValue15 = recoveredValue132;
                        recoveredValue16 = recoveredValue133;
                        recoveredValue17 = recoveredValue134;
                        recoveredValue18 = recoveredValue135;
                        continue looprecoveredValue19;
                     } else {
                        if (recoveredValue16 != 0) {
                           if (recoveredValue16 != 2) {
                              int recoveredValue144;
                              joinrecoveredValue136: {
                        if (recoveredValue16 != 3) {
                                 if (recoveredValue16 == 5) {
                                    int recoveredValue137 = 7;
                                    recoveredValue144 = (int)(recoveredValue137);
                                    break joinrecoveredValue136;
                                 } else {
                                    if (recoveredValue16 != 6) {
                                       recoveredValue144 = (int)(recoveredValue16);
                                       break joinrecoveredValue136;
                                    } else {
                                       int recoveredValue140 = 7;
                                       recoveredValue144 = (int)(recoveredValue140);
                                       break joinrecoveredValue136;
                                    }
                                 }
                              } else {
                                 int recoveredValue142 = 4;
                                 recoveredValue144 = (int)(recoveredValue142);
                                 break joinrecoveredValue136;
                              }
                              }
                              int recoveredValue145 = recoveredValue17 + (1);
                              int recoveredValue146 = (int)(recoveredValue11);
                              int recoveredValue147 = (int)(recoveredValue12);
                              long recoveredValue148 = (long)(recoveredValue13);
                              int recoveredValue149 = (int)(recoveredValue14);
                              int recoveredValue150 = (int)(recoveredValue15);
                              int recoveredValue151 = (int)(recoveredValue144);
                              int recoveredValue152 = (int)(recoveredValue145);
                              int recoveredValue153 = (int)(recoveredValue11);
                              recoveredValue11 = recoveredValue146;
                              recoveredValue12 = recoveredValue147;
                              recoveredValue13 = recoveredValue148;
                              recoveredValue14 = recoveredValue149;
                              recoveredValue15 = recoveredValue150;
                              recoveredValue16 = recoveredValue151;
                              recoveredValue17 = recoveredValue152;
                              recoveredValue18 = recoveredValue153;
                              continue looprecoveredValue19;
                           } else {
                              int recoveredValue154 = (recoveredValue13 > 0L ? 1 : recoveredValue13 == 0L ? 0 : -1);
                              if (!(recoveredValue154 != 0)) {
                                 return (int)(0);
                              }
                              long recoveredValue155 = (recoveredValue13 * 10L);
                              int recoveredValue156 = (recoveredValue23 - 48);
                              long recoveredValue157 = (long)(recoveredValue156);
                              long recoveredValue158 = (recoveredValue155 - recoveredValue157);
                              long recoveredValue159 = recoveredValue158;
                              int recoveredValue160 = (recoveredValue13 > -922337203685477580L ? 1 : recoveredValue13 == -922337203685477580L ? 0 : -1);
                              int recoveredValue168;
                              joinrecoveredValue161: {
                        if (recoveredValue160 > 0) {
                                 recoveredValue168 = (int)(1);
                                 break joinrecoveredValue161;
                              } else {
                                 int recoveredValue163 = (recoveredValue13 > -922337203685477580L ? 1 : recoveredValue13 == -922337203685477580L ? 0 : -1);
                                 if (recoveredValue163 != 0) {
                                    recoveredValue168 = (int)(0);
                                    break joinrecoveredValue161;
                                 } else {
                                    int recoveredValue165 = (recoveredValue159 > recoveredValue13 ? 1 : recoveredValue159 == recoveredValue13 ? 0 : -1);
                                    if (recoveredValue165 >= 0) {
                                       recoveredValue168 = (int)(0);
                                       break joinrecoveredValue161;
                                    } else {
                                       recoveredValue168 = (int)(1);
                                       break joinrecoveredValue161;
                                    }
                                 }
                              }
                              }
                              int recoveredValue169 = (recoveredValue15 & recoveredValue168);
                              int recoveredValue170 = recoveredValue169;
                              long recoveredValue171 = recoveredValue159;
                              int recoveredValue172 = recoveredValue17 + (1);
                              int recoveredValue173 = (int)(recoveredValue11);
                              int recoveredValue174 = (int)(recoveredValue12);
                              long recoveredValue175 = (long)(recoveredValue171);
                              int recoveredValue176 = (int)(recoveredValue14);
                              int recoveredValue177 = (int)(recoveredValue170);
                              int recoveredValue178 = (int)(recoveredValue16);
                              int recoveredValue179 = (int)(recoveredValue172);
                              int recoveredValue180 = (int)(recoveredValue11);
                              recoveredValue11 = recoveredValue173;
                              recoveredValue12 = recoveredValue174;
                              recoveredValue13 = recoveredValue175;
                              recoveredValue14 = recoveredValue176;
                              recoveredValue15 = recoveredValue177;
                              recoveredValue16 = recoveredValue178;
                              recoveredValue17 = recoveredValue179;
                              recoveredValue18 = recoveredValue180;
                              continue looprecoveredValue19;
                           }
                        } else {
                           int recoveredValue181 = (recoveredValue23 - 48);
                           int recoveredValue182 = -(recoveredValue181);
                           long recoveredValue183 = (long)(recoveredValue182);
                           long recoveredValue184 = recoveredValue183;
                           int recoveredValue185 = 2;
                           int recoveredValue186 = recoveredValue17 + (1);
                           int recoveredValue187 = (int)(recoveredValue11);
                           int recoveredValue188 = (int)(recoveredValue12);
                           long recoveredValue189 = (long)(recoveredValue184);
                           int recoveredValue190 = (int)(recoveredValue14);
                           int recoveredValue191 = (int)(recoveredValue15);
                           int recoveredValue192 = (int)(recoveredValue185);
                           int recoveredValue193 = (int)(recoveredValue186);
                           int recoveredValue194 = (int)(recoveredValue11);
                           recoveredValue11 = recoveredValue187;
                           recoveredValue12 = recoveredValue188;
                           recoveredValue13 = recoveredValue189;
                           recoveredValue14 = recoveredValue190;
                           recoveredValue15 = recoveredValue191;
                           recoveredValue16 = recoveredValue192;
                           recoveredValue17 = recoveredValue193;
                           recoveredValue18 = recoveredValue194;
                           continue looprecoveredValue19;
                        }
                     }
                  } else {
                     boolean recoveredValue195 = this.spr_u2539__u2532_((char)(recoveredValue23));
                     if ((recoveredValue195 ? 1 : 0) != 0) {
                        return (int)(0);
                     } else {
                        if (recoveredValue16 != 2) {
                           if (recoveredValue16 == 2) {
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                              return (int)(16);
                           } else {
                              if (recoveredValue16 == 4) {
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                 return (int)(16);
                              } else {
                                 if (!(recoveredValue16 != 7)) {
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                    return (int)(16);
                                 }
                                 return (int)(0);
                              }
                           }
                        } else {
                           if (recoveredValue15 == 0) {
                              if (recoveredValue16 == 2) {
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                 return (int)(16);
                              } else {
                                 if (recoveredValue16 == 4) {
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                    return (int)(16);
                                 } else {
                                    if (!(recoveredValue16 != 7)) {
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                       return (int)(16);
                                    }
                                    return (int)(0);
                                 }
                              }
                           } else {
                              int recoveredValue196 = (recoveredValue13 > -9223372036854775808L ? 1 : recoveredValue13 == -9223372036854775808L ? 0 : -1);
                              if (recoveredValue196 != 0) {
                                 int recoveredValue197 = (recoveredValue13 > 0L ? 1 : recoveredValue13 == 0L ? 0 : -1);
                                 if (recoveredValue197 != 0) {
                                    long recoveredValue202;
                                    joinrecoveredValue198: {
                              if (recoveredValue14 == 0) {
                                       long recoveredValue199 = -(recoveredValue13);
                                       recoveredValue202 = (long)(recoveredValue199);
                                       break joinrecoveredValue198;
                                    } else {
                                       recoveredValue202 = (long)(recoveredValue13);
                                       break joinrecoveredValue198;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u224C_ = recoveredValue202;
                                    int recoveredValue203 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                    int recoveredValue204 = (recoveredValue203 + recoveredValue17);
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue204;
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 15;
                                    return (int)(15);
                                 } else {
                                    if (!(0 != recoveredValue14)) {
                                       long recoveredValue209;
                                       joinrecoveredValue205: {
                                 if (recoveredValue14 == 0) {
                                          long recoveredValue206 = -(recoveredValue13);
                                          recoveredValue209 = (long)(recoveredValue206);
                                          break joinrecoveredValue205;
                                       } else {
                                          recoveredValue209 = (long)(recoveredValue13);
                                          break joinrecoveredValue205;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u224C_ = recoveredValue209;
                                       int recoveredValue210 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                       int recoveredValue211 = (recoveredValue210 + recoveredValue17);
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue211;
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 15;
                                       return (int)(15);
                                    }
                                    if (recoveredValue16 == 2) {
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                       return (int)(16);
                                    } else {
                                       if (recoveredValue16 == 4) {
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                          return (int)(16);
                                       } else {
                                          if (!(recoveredValue16 != 7)) {
                                             ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                             ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                             return (int)(16);
                                          }
                                          return (int)(0);
                                       }
                                    }
                                 }
                              } else {
                                 if (recoveredValue14 == 0) {
                                    if (recoveredValue16 == 2) {
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                       return (int)(16);
                                    } else {
                                       if (recoveredValue16 == 4) {
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                          return (int)(16);
                                       } else {
                                          if (!(recoveredValue16 != 7)) {
                                             ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                             ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                             return (int)(16);
                                          }
                                          return (int)(0);
                                       }
                                    }
                                 } else {
                                    int recoveredValue212 = (recoveredValue13 > 0L ? 1 : recoveredValue13 == 0L ? 0 : -1);
                                    if (recoveredValue212 != 0) {
                                       long recoveredValue217;
                                       joinrecoveredValue213: {
                                 if (recoveredValue14 == 0) {
                                          long recoveredValue214 = -(recoveredValue13);
                                          recoveredValue217 = (long)(recoveredValue214);
                                          break joinrecoveredValue213;
                                       } else {
                                          recoveredValue217 = (long)(recoveredValue13);
                                          break joinrecoveredValue213;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u224C_ = recoveredValue217;
                                       int recoveredValue218 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                       int recoveredValue219 = (recoveredValue218 + recoveredValue17);
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue219;
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 15;
                                       return (int)(15);
                                    } else {
                                       if (!(0 != recoveredValue14)) {
                                          long recoveredValue224;
                                          joinrecoveredValue220: {
                                    if (recoveredValue14 == 0) {
                                             long recoveredValue221 = -(recoveredValue13);
                                             recoveredValue224 = (long)(recoveredValue221);
                                             break joinrecoveredValue220;
                                          } else {
                                             recoveredValue224 = (long)(recoveredValue13);
                                             break joinrecoveredValue220;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u224C_ = recoveredValue224;
                                          int recoveredValue225 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                          int recoveredValue226 = (recoveredValue225 + recoveredValue17);
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue226;
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 15;
                                          return (int)(15);
                                       }
                                       if (recoveredValue16 == 2) {
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                          return (int)(16);
                                       } else {
                                          if (recoveredValue16 == 4) {
                                             ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                             ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                             return (int)(16);
                                          } else {
                                             if (!(recoveredValue16 != 7)) {
                                                ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                                ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                                return (int)(16);
                                             }
                                             return (int)(0);
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
               }
            }
         } else {
            int recoveredValue227 = recoveredValue1.length;
            if (!(recoveredValue17 != recoveredValue227)) {
               return (int)(0);
            }
            int recoveredValue228 = (recoveredValue17 + 1);
            boolean recoveredValue229 = this.spr_u2536__u2514_((int)(recoveredValue228));
            if ((recoveredValue229 ? 1 : 0) != 0) {
               int recoveredValue230 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
               int recoveredValue231 = recoveredValue230;
               int recoveredValue232 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2020_;
               int recoveredValue233 = recoveredValue232;
               int recoveredValue234 = (recoveredValue231 + recoveredValue17);
               char recoveredValue235 = recoveredValue1[recoveredValue234];
               char recoveredValue236 = recoveredValue235;
               switch (recoveredValue235) {
                  case 43: {
                  int recoveredValue237 = (int)(recoveredValue16);
                  int recoveredValue238 = (int)(recoveredValue16);
                  looprecoveredValue239: while (true) {
                     if (0 != 0) {
                        int recoveredValue240 = (int)(recoveredValue237);
                        int recoveredValue241 = (int)(recoveredValue238);
                        recoveredValue237 = recoveredValue240;
                        recoveredValue238 = recoveredValue241;
                        continue looprecoveredValue239;
                     } else {
                        if (recoveredValue238 != 5) {
                           return (int)(0);
                        } else {
                           int recoveredValue242 = 6;
                           int recoveredValue243 = recoveredValue17 + (1);
                           int recoveredValue244 = (int)(recoveredValue231);
                           int recoveredValue245 = (int)(recoveredValue233);
                           long recoveredValue246 = (long)(recoveredValue13);
                           int recoveredValue247 = (int)(recoveredValue14);
                           int recoveredValue248 = (int)(recoveredValue15);
                           int recoveredValue249 = (int)(recoveredValue242);
                           int recoveredValue250 = (int)(recoveredValue243);
                           int recoveredValue251 = (int)(recoveredValue231);
                           recoveredValue11 = recoveredValue244;
                           recoveredValue12 = recoveredValue245;
                           recoveredValue13 = recoveredValue246;
                           recoveredValue14 = recoveredValue247;
                           recoveredValue15 = recoveredValue248;
                           recoveredValue16 = recoveredValue249;
                           recoveredValue17 = recoveredValue250;
                           recoveredValue18 = recoveredValue251;
                           continue looprecoveredValue19;
                        }
                     }
                  }
                  }
                  case 45: {
                  if (recoveredValue16 != 0) {
                     if (recoveredValue16 != 5) {
                        return (int)(0);
                     } else {
                        int recoveredValue252 = 6;
                        int recoveredValue253 = recoveredValue17 + (1);
                        int recoveredValue254 = (int)(recoveredValue231);
                        int recoveredValue255 = (int)(recoveredValue233);
                        long recoveredValue256 = (long)(recoveredValue13);
                        int recoveredValue257 = (int)(recoveredValue14);
                        int recoveredValue258 = (int)(recoveredValue15);
                        int recoveredValue259 = (int)(recoveredValue252);
                        int recoveredValue260 = (int)(recoveredValue253);
                        int recoveredValue261 = (int)(recoveredValue231);
                        recoveredValue11 = recoveredValue254;
                        recoveredValue12 = recoveredValue255;
                        recoveredValue13 = recoveredValue256;
                        recoveredValue14 = recoveredValue257;
                        recoveredValue15 = recoveredValue258;
                        recoveredValue16 = recoveredValue259;
                        recoveredValue17 = recoveredValue260;
                        recoveredValue18 = recoveredValue261;
                        continue looprecoveredValue19;
                     }
                  } else {
                     int recoveredValue262 = 1;
                     int recoveredValue263 = 1;
                     int recoveredValue264 = recoveredValue17 + (1);
                     int recoveredValue265 = (int)(recoveredValue231);
                     int recoveredValue266 = (int)(recoveredValue233);
                     long recoveredValue267 = (long)(recoveredValue13);
                     int recoveredValue268 = (int)(recoveredValue262);
                     int recoveredValue269 = (int)(recoveredValue15);
                     int recoveredValue270 = (int)(recoveredValue263);
                     int recoveredValue271 = (int)(recoveredValue264);
                     int recoveredValue272 = (int)(recoveredValue231);
                     recoveredValue11 = recoveredValue265;
                     recoveredValue12 = recoveredValue266;
                     recoveredValue13 = recoveredValue267;
                     recoveredValue14 = recoveredValue268;
                     recoveredValue15 = recoveredValue269;
                     recoveredValue16 = recoveredValue270;
                     recoveredValue17 = recoveredValue271;
                     recoveredValue18 = recoveredValue272;
                     continue looprecoveredValue19;
                  }
                  }
                  case 46: {
                  if (recoveredValue16 != 2) {
                     return (int)(0);
                  } else {
                     int recoveredValue273 = 3;
                     int recoveredValue274 = recoveredValue17 + (1);
                     int recoveredValue275 = (int)(recoveredValue231);
                     int recoveredValue276 = (int)(recoveredValue233);
                     long recoveredValue277 = (long)(recoveredValue13);
                     int recoveredValue278 = (int)(recoveredValue14);
                     int recoveredValue279 = (int)(recoveredValue15);
                     int recoveredValue280 = (int)(recoveredValue273);
                     int recoveredValue281 = (int)(recoveredValue274);
                     int recoveredValue282 = (int)(recoveredValue231);
                     recoveredValue11 = recoveredValue275;
                     recoveredValue12 = recoveredValue276;
                     recoveredValue13 = recoveredValue277;
                     recoveredValue14 = recoveredValue278;
                     recoveredValue15 = recoveredValue279;
                     recoveredValue16 = recoveredValue280;
                     recoveredValue17 = recoveredValue281;
                     recoveredValue18 = recoveredValue282;
                     continue looprecoveredValue19;
                  }
                  }
                  case 69: case 101: {
                  if (recoveredValue16 == 2) {
                     int recoveredValue283 = 5;
                     int recoveredValue284 = recoveredValue17 + (1);
                     int recoveredValue285 = (int)(recoveredValue231);
                     int recoveredValue286 = (int)(recoveredValue233);
                     long recoveredValue287 = (long)(recoveredValue13);
                     int recoveredValue288 = (int)(recoveredValue14);
                     int recoveredValue289 = (int)(recoveredValue15);
                     int recoveredValue290 = (int)(recoveredValue283);
                     int recoveredValue291 = (int)(recoveredValue284);
                     int recoveredValue292 = (int)(recoveredValue231);
                     recoveredValue11 = recoveredValue285;
                     recoveredValue12 = recoveredValue286;
                     recoveredValue13 = recoveredValue287;
                     recoveredValue14 = recoveredValue288;
                     recoveredValue15 = recoveredValue289;
                     recoveredValue16 = recoveredValue290;
                     recoveredValue17 = recoveredValue291;
                     recoveredValue18 = recoveredValue292;
                     continue looprecoveredValue19;
                  } else {
                     if (recoveredValue16 != 4) {
                        return (int)(0);
                     } else {
                        int recoveredValue293 = 5;
                        int recoveredValue294 = recoveredValue17 + (1);
                        int recoveredValue295 = (int)(recoveredValue231);
                        int recoveredValue296 = (int)(recoveredValue233);
                        long recoveredValue297 = (long)(recoveredValue13);
                        int recoveredValue298 = (int)(recoveredValue14);
                        int recoveredValue299 = (int)(recoveredValue15);
                        int recoveredValue300 = (int)(recoveredValue293);
                        int recoveredValue301 = (int)(recoveredValue294);
                        int recoveredValue302 = (int)(recoveredValue231);
                        recoveredValue11 = recoveredValue295;
                        recoveredValue12 = recoveredValue296;
                        recoveredValue13 = recoveredValue297;
                        recoveredValue14 = recoveredValue298;
                        recoveredValue15 = recoveredValue299;
                        recoveredValue16 = recoveredValue300;
                        recoveredValue17 = recoveredValue301;
                        recoveredValue18 = recoveredValue302;
                        continue looprecoveredValue19;
                     }
                  }
                  }
                  default: {
                  if (recoveredValue236 < 48) {
                     boolean recoveredValue303 = this.spr_u2539__u2532_((char)(recoveredValue236));
                     if ((recoveredValue303 ? 1 : 0) != 0) {
                        return (int)(0);
                     } else {
                        if (recoveredValue16 != 2) {
                           if (recoveredValue16 == 2) {
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                              return (int)(16);
                           } else {
                              if (recoveredValue16 == 4) {
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                 return (int)(16);
                              } else {
                                 if (!(recoveredValue16 != 7)) {
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                    return (int)(16);
                                 }
                                 return (int)(0);
                              }
                           }
                        } else {
                           if (recoveredValue15 == 0) {
                              if (recoveredValue16 == 2) {
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                 return (int)(16);
                              } else {
                                 if (recoveredValue16 == 4) {
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                    return (int)(16);
                                 } else {
                                    if (!(recoveredValue16 != 7)) {
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                       return (int)(16);
                                    }
                                    return (int)(0);
                                 }
                              }
                           } else {
                              int recoveredValue304 = (recoveredValue13 > -9223372036854775808L ? 1 : recoveredValue13 == -9223372036854775808L ? 0 : -1);
                              if (recoveredValue304 != 0) {
                                 int recoveredValue305 = (recoveredValue13 > 0L ? 1 : recoveredValue13 == 0L ? 0 : -1);
                                 if (recoveredValue305 != 0) {
                                    long recoveredValue310;
                                    joinrecoveredValue306: {
                              if (recoveredValue14 == 0) {
                                       long recoveredValue307 = -(recoveredValue13);
                                       recoveredValue310 = (long)(recoveredValue307);
                                       break joinrecoveredValue306;
                                    } else {
                                       recoveredValue310 = (long)(recoveredValue13);
                                       break joinrecoveredValue306;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u224C_ = recoveredValue310;
                                    int recoveredValue311 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                    int recoveredValue312 = (recoveredValue311 + recoveredValue17);
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue312;
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 15;
                                    return (int)(15);
                                 } else {
                                    if (!(0 != recoveredValue14)) {
                                       long recoveredValue317;
                                       joinrecoveredValue313: {
                                 if (recoveredValue14 == 0) {
                                          long recoveredValue314 = -(recoveredValue13);
                                          recoveredValue317 = (long)(recoveredValue314);
                                          break joinrecoveredValue313;
                                       } else {
                                          recoveredValue317 = (long)(recoveredValue13);
                                          break joinrecoveredValue313;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u224C_ = recoveredValue317;
                                       int recoveredValue318 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                       int recoveredValue319 = (recoveredValue318 + recoveredValue17);
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue319;
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 15;
                                       return (int)(15);
                                    }
                                    if (recoveredValue16 == 2) {
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                       return (int)(16);
                                    } else {
                                       if (recoveredValue16 == 4) {
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                          return (int)(16);
                                       } else {
                                          if (!(recoveredValue16 != 7)) {
                                             ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                             ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                             return (int)(16);
                                          }
                                          return (int)(0);
                                       }
                                    }
                                 }
                              } else {
                                 if (recoveredValue14 == 0) {
                                    if (recoveredValue16 == 2) {
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                       return (int)(16);
                                    } else {
                                       if (recoveredValue16 == 4) {
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                          return (int)(16);
                                       } else {
                                          if (!(recoveredValue16 != 7)) {
                                             ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                             ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                             return (int)(16);
                                          }
                                          return (int)(0);
                                       }
                                    }
                                 } else {
                                    int recoveredValue320 = (recoveredValue13 > 0L ? 1 : recoveredValue13 == 0L ? 0 : -1);
                                    if (recoveredValue320 != 0) {
                                       long recoveredValue325;
                                       joinrecoveredValue321: {
                                 if (recoveredValue14 == 0) {
                                          long recoveredValue322 = -(recoveredValue13);
                                          recoveredValue325 = (long)(recoveredValue322);
                                          break joinrecoveredValue321;
                                       } else {
                                          recoveredValue325 = (long)(recoveredValue13);
                                          break joinrecoveredValue321;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u224C_ = recoveredValue325;
                                       int recoveredValue326 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                       int recoveredValue327 = (recoveredValue326 + recoveredValue17);
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue327;
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 15;
                                       return (int)(15);
                                    } else {
                                       if (!(0 != recoveredValue14)) {
                                          long recoveredValue332;
                                          joinrecoveredValue328: {
                                    if (recoveredValue14 == 0) {
                                             long recoveredValue329 = -(recoveredValue13);
                                             recoveredValue332 = (long)(recoveredValue329);
                                             break joinrecoveredValue328;
                                          } else {
                                             recoveredValue332 = (long)(recoveredValue13);
                                             break joinrecoveredValue328;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u224C_ = recoveredValue332;
                                          int recoveredValue333 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                          int recoveredValue334 = (recoveredValue333 + recoveredValue17);
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue334;
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 15;
                                          return (int)(15);
                                       }
                                       if (recoveredValue16 == 2) {
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                          return (int)(16);
                                       } else {
                                          if (recoveredValue16 == 4) {
                                             ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                             ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                             return (int)(16);
                                          } else {
                                             if (!(recoveredValue16 != 7)) {
                                                ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                                ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                                return (int)(16);
                                             }
                                             return (int)(0);
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     if (recoveredValue236 <= 57) {
                        if (recoveredValue16 == 1) {
                           int recoveredValue335 = (recoveredValue236 - 48);
                           int recoveredValue336 = -(recoveredValue335);
                           long recoveredValue337 = (long)(recoveredValue336);
                           long recoveredValue338 = recoveredValue337;
                           int recoveredValue339 = 2;
                           int recoveredValue340 = recoveredValue17 + (1);
                           int recoveredValue341 = (int)(recoveredValue231);
                           int recoveredValue342 = (int)(recoveredValue233);
                           long recoveredValue343 = (long)(recoveredValue338);
                           int recoveredValue344 = (int)(recoveredValue14);
                           int recoveredValue345 = (int)(recoveredValue15);
                           int recoveredValue346 = (int)(recoveredValue339);
                           int recoveredValue347 = (int)(recoveredValue340);
                           int recoveredValue348 = (int)(recoveredValue231);
                           recoveredValue11 = recoveredValue341;
                           recoveredValue12 = recoveredValue342;
                           recoveredValue13 = recoveredValue343;
                           recoveredValue14 = recoveredValue344;
                           recoveredValue15 = recoveredValue345;
                           recoveredValue16 = recoveredValue346;
                           recoveredValue17 = recoveredValue347;
                           recoveredValue18 = recoveredValue348;
                           continue looprecoveredValue19;
                        } else {
                           if (recoveredValue16 != 0) {
                              if (recoveredValue16 != 2) {
                                 int recoveredValue357;
                                 joinrecoveredValue349: {
                           if (recoveredValue16 != 3) {
                                    if (recoveredValue16 == 5) {
                                       int recoveredValue350 = 7;
                                       recoveredValue357 = (int)(recoveredValue350);
                                       break joinrecoveredValue349;
                                    } else {
                                       if (recoveredValue16 != 6) {
                                          recoveredValue357 = (int)(recoveredValue16);
                                          break joinrecoveredValue349;
                                       } else {
                                          int recoveredValue353 = 7;
                                          recoveredValue357 = (int)(recoveredValue353);
                                          break joinrecoveredValue349;
                                       }
                                    }
                                 } else {
                                    int recoveredValue355 = 4;
                                    recoveredValue357 = (int)(recoveredValue355);
                                    break joinrecoveredValue349;
                                 }
                                 }
                                 int recoveredValue358 = recoveredValue17 + (1);
                                 int recoveredValue359 = (int)(recoveredValue231);
                                 int recoveredValue360 = (int)(recoveredValue233);
                                 long recoveredValue361 = (long)(recoveredValue13);
                                 int recoveredValue362 = (int)(recoveredValue14);
                                 int recoveredValue363 = (int)(recoveredValue15);
                                 int recoveredValue364 = (int)(recoveredValue357);
                                 int recoveredValue365 = (int)(recoveredValue358);
                                 int recoveredValue366 = (int)(recoveredValue231);
                                 recoveredValue11 = recoveredValue359;
                                 recoveredValue12 = recoveredValue360;
                                 recoveredValue13 = recoveredValue361;
                                 recoveredValue14 = recoveredValue362;
                                 recoveredValue15 = recoveredValue363;
                                 recoveredValue16 = recoveredValue364;
                                 recoveredValue17 = recoveredValue365;
                                 recoveredValue18 = recoveredValue366;
                                 continue looprecoveredValue19;
                              } else {
                                 int recoveredValue367 = (recoveredValue13 > 0L ? 1 : recoveredValue13 == 0L ? 0 : -1);
                                 if (!(recoveredValue367 != 0)) {
                                    return (int)(0);
                                 }
                                 long recoveredValue368 = (recoveredValue13 * 10L);
                                 int recoveredValue369 = (recoveredValue236 - 48);
                                 long recoveredValue370 = (long)(recoveredValue369);
                                 long recoveredValue371 = (recoveredValue368 - recoveredValue370);
                                 long recoveredValue372 = recoveredValue371;
                                 int recoveredValue373 = (recoveredValue13 > -922337203685477580L ? 1 : recoveredValue13 == -922337203685477580L ? 0 : -1);
                                 int recoveredValue381;
                                 joinrecoveredValue374: {
                           if (recoveredValue373 > 0) {
                                    recoveredValue381 = (int)(1);
                                    break joinrecoveredValue374;
                                 } else {
                                    int recoveredValue376 = (recoveredValue13 > -922337203685477580L ? 1 : recoveredValue13 == -922337203685477580L ? 0 : -1);
                                    if (recoveredValue376 != 0) {
                                       recoveredValue381 = (int)(0);
                                       break joinrecoveredValue374;
                                    } else {
                                       int recoveredValue378 = (recoveredValue372 > recoveredValue13 ? 1 : recoveredValue372 == recoveredValue13 ? 0 : -1);
                                       if (recoveredValue378 >= 0) {
                                          recoveredValue381 = (int)(0);
                                          break joinrecoveredValue374;
                                       } else {
                                          recoveredValue381 = (int)(1);
                                          break joinrecoveredValue374;
                                       }
                                    }
                                 }
                                 }
                                 int recoveredValue382 = (recoveredValue15 & recoveredValue381);
                                 int recoveredValue383 = recoveredValue382;
                                 long recoveredValue384 = recoveredValue372;
                                 int recoveredValue385 = recoveredValue17 + (1);
                                 int recoveredValue386 = (int)(recoveredValue231);
                                 int recoveredValue387 = (int)(recoveredValue233);
                                 long recoveredValue388 = (long)(recoveredValue384);
                                 int recoveredValue389 = (int)(recoveredValue14);
                                 int recoveredValue390 = (int)(recoveredValue383);
                                 int recoveredValue391 = (int)(recoveredValue16);
                                 int recoveredValue392 = (int)(recoveredValue385);
                                 int recoveredValue393 = (int)(recoveredValue231);
                                 recoveredValue11 = recoveredValue386;
                                 recoveredValue12 = recoveredValue387;
                                 recoveredValue13 = recoveredValue388;
                                 recoveredValue14 = recoveredValue389;
                                 recoveredValue15 = recoveredValue390;
                                 recoveredValue16 = recoveredValue391;
                                 recoveredValue17 = recoveredValue392;
                                 recoveredValue18 = recoveredValue393;
                                 continue looprecoveredValue19;
                              }
                           } else {
                              int recoveredValue394 = (recoveredValue236 - 48);
                              int recoveredValue395 = -(recoveredValue394);
                              long recoveredValue396 = (long)(recoveredValue395);
                              long recoveredValue397 = recoveredValue396;
                              int recoveredValue398 = 2;
                              int recoveredValue399 = recoveredValue17 + (1);
                              int recoveredValue400 = (int)(recoveredValue231);
                              int recoveredValue401 = (int)(recoveredValue233);
                              long recoveredValue402 = (long)(recoveredValue397);
                              int recoveredValue403 = (int)(recoveredValue14);
                              int recoveredValue404 = (int)(recoveredValue15);
                              int recoveredValue405 = (int)(recoveredValue398);
                              int recoveredValue406 = (int)(recoveredValue399);
                              int recoveredValue407 = (int)(recoveredValue231);
                              recoveredValue11 = recoveredValue400;
                              recoveredValue12 = recoveredValue401;
                              recoveredValue13 = recoveredValue402;
                              recoveredValue14 = recoveredValue403;
                              recoveredValue15 = recoveredValue404;
                              recoveredValue16 = recoveredValue405;
                              recoveredValue17 = recoveredValue406;
                              recoveredValue18 = recoveredValue407;
                              continue looprecoveredValue19;
                           }
                        }
                     } else {
                        boolean recoveredValue408 = this.spr_u2539__u2532_((char)(recoveredValue236));
                        if ((recoveredValue408 ? 1 : 0) != 0) {
                           return (int)(0);
                        } else {
                           if (recoveredValue16 != 2) {
                              if (recoveredValue16 == 2) {
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                 return (int)(16);
                              } else {
                                 if (recoveredValue16 == 4) {
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                    return (int)(16);
                                 } else {
                                    if (!(recoveredValue16 != 7)) {
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                       return (int)(16);
                                    }
                                    return (int)(0);
                                 }
                              }
                           } else {
                              if (recoveredValue15 == 0) {
                                 if (recoveredValue16 == 2) {
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                    return (int)(16);
                                 } else {
                                    if (recoveredValue16 == 4) {
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                       return (int)(16);
                                    } else {
                                       if (!(recoveredValue16 != 7)) {
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                          return (int)(16);
                                       }
                                       return (int)(0);
                                    }
                                 }
                              } else {
                                 int recoveredValue409 = (recoveredValue13 > -9223372036854775808L ? 1 : recoveredValue13 == -9223372036854775808L ? 0 : -1);
                                 if (recoveredValue409 != 0) {
                                    int recoveredValue410 = (recoveredValue13 > 0L ? 1 : recoveredValue13 == 0L ? 0 : -1);
                                    if (recoveredValue410 != 0) {
                                       long recoveredValue415;
                                       joinrecoveredValue411: {
                                 if (recoveredValue14 == 0) {
                                          long recoveredValue412 = -(recoveredValue13);
                                          recoveredValue415 = (long)(recoveredValue412);
                                          break joinrecoveredValue411;
                                       } else {
                                          recoveredValue415 = (long)(recoveredValue13);
                                          break joinrecoveredValue411;
                                       }
                                       }
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u224C_ = recoveredValue415;
                                       int recoveredValue416 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                       int recoveredValue417 = (recoveredValue416 + recoveredValue17);
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue417;
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 15;
                                       return (int)(15);
                                    } else {
                                       if (!(0 != recoveredValue14)) {
                                          long recoveredValue422;
                                          joinrecoveredValue418: {
                                    if (recoveredValue14 == 0) {
                                             long recoveredValue419 = -(recoveredValue13);
                                             recoveredValue422 = (long)(recoveredValue419);
                                             break joinrecoveredValue418;
                                          } else {
                                             recoveredValue422 = (long)(recoveredValue13);
                                             break joinrecoveredValue418;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u224C_ = recoveredValue422;
                                          int recoveredValue423 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                          int recoveredValue424 = (recoveredValue423 + recoveredValue17);
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue424;
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 15;
                                          return (int)(15);
                                       }
                                       if (recoveredValue16 == 2) {
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                          return (int)(16);
                                       } else {
                                          if (recoveredValue16 == 4) {
                                             ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                             ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                             return (int)(16);
                                          } else {
                                             if (!(recoveredValue16 != 7)) {
                                                ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                                ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                                return (int)(16);
                                             }
                                             return (int)(0);
                                          }
                                       }
                                    }
                                 } else {
                                    if (recoveredValue14 == 0) {
                                       if (recoveredValue16 == 2) {
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                          return (int)(16);
                                       } else {
                                          if (recoveredValue16 == 4) {
                                             ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                             ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                             return (int)(16);
                                          } else {
                                             if (!(recoveredValue16 != 7)) {
                                                ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                                ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                                return (int)(16);
                                             }
                                             return (int)(0);
                                          }
                                       }
                                    } else {
                                       int recoveredValue425 = (recoveredValue13 > 0L ? 1 : recoveredValue13 == 0L ? 0 : -1);
                                       if (recoveredValue425 != 0) {
                                          long recoveredValue430;
                                          joinrecoveredValue426: {
                                    if (recoveredValue14 == 0) {
                                             long recoveredValue427 = -(recoveredValue13);
                                             recoveredValue430 = (long)(recoveredValue427);
                                             break joinrecoveredValue426;
                                          } else {
                                             recoveredValue430 = (long)(recoveredValue13);
                                             break joinrecoveredValue426;
                                          }
                                          }
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u224C_ = recoveredValue430;
                                          int recoveredValue431 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                          int recoveredValue432 = (recoveredValue431 + recoveredValue17);
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue432;
                                          ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 15;
                                          return (int)(15);
                                       } else {
                                          if (!(0 != recoveredValue14)) {
                                             long recoveredValue437;
                                             joinrecoveredValue433: {
                                       if (recoveredValue14 == 0) {
                                                long recoveredValue434 = -(recoveredValue13);
                                                recoveredValue437 = (long)(recoveredValue434);
                                                break joinrecoveredValue433;
                                             } else {
                                                recoveredValue437 = (long)(recoveredValue13);
                                                break joinrecoveredValue433;
                                             }
                                             }
                                             ((com.spire.presentation.packages.sprndq)(this)).spr_u224C_ = recoveredValue437;
                                             int recoveredValue438 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                             int recoveredValue439 = (recoveredValue438 + recoveredValue17);
                                             ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue439;
                                             ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 15;
                                             return (int)(15);
                                          }
                                          if (recoveredValue16 == 2) {
                                             ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                             ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                             return (int)(16);
                                          } else {
                                             if (recoveredValue16 == 4) {
                                                ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                                ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                                return (int)(16);
                                             } else {
                                                if (!(recoveredValue16 != 7)) {
                                                   ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                                   ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                                   return (int)(16);
                                                }
                                                return (int)(0);
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
                  }
               }
            } else {
               if (recoveredValue16 != 2) {
                  if (recoveredValue16 == 2) {
                     ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                     ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                     return (int)(16);
                  } else {
                     if (recoveredValue16 == 4) {
                        ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                        ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                        return (int)(16);
                     } else {
                        if (!(recoveredValue16 != 7)) {
                           ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                           ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                           return (int)(16);
                        }
                        return (int)(0);
                     }
                  }
               } else {
                  if (recoveredValue15 == 0) {
                     if (recoveredValue16 == 2) {
                        ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                        ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                        return (int)(16);
                     } else {
                        if (recoveredValue16 == 4) {
                           ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                           ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                           return (int)(16);
                        } else {
                           if (!(recoveredValue16 != 7)) {
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                              return (int)(16);
                           }
                           return (int)(0);
                        }
                     }
                  } else {
                     int recoveredValue440 = (recoveredValue13 > -9223372036854775808L ? 1 : recoveredValue13 == -9223372036854775808L ? 0 : -1);
                     if (recoveredValue440 != 0) {
                        int recoveredValue441 = (recoveredValue13 > 0L ? 1 : recoveredValue13 == 0L ? 0 : -1);
                        if (recoveredValue441 != 0) {
                           long recoveredValue446;
                           joinrecoveredValue442: {
                     if (recoveredValue14 == 0) {
                              long recoveredValue443 = -(recoveredValue13);
                              recoveredValue446 = (long)(recoveredValue443);
                              break joinrecoveredValue442;
                           } else {
                              recoveredValue446 = (long)(recoveredValue13);
                              break joinrecoveredValue442;
                           }
                           }
                           ((com.spire.presentation.packages.sprndq)(this)).spr_u224C_ = recoveredValue446;
                           int recoveredValue447 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                           int recoveredValue448 = (recoveredValue447 + recoveredValue17);
                           ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue448;
                           ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 15;
                           return (int)(15);
                        } else {
                           if (!(0 != recoveredValue14)) {
                              long recoveredValue453;
                              joinrecoveredValue449: {
                        if (recoveredValue14 == 0) {
                                 long recoveredValue450 = -(recoveredValue13);
                                 recoveredValue453 = (long)(recoveredValue450);
                                 break joinrecoveredValue449;
                              } else {
                                 recoveredValue453 = (long)(recoveredValue13);
                                 break joinrecoveredValue449;
                              }
                              }
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u224C_ = recoveredValue453;
                              int recoveredValue454 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                              int recoveredValue455 = (recoveredValue454 + recoveredValue17);
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue455;
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 15;
                              return (int)(15);
                           }
                           if (recoveredValue16 == 2) {
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                              return (int)(16);
                           } else {
                              if (recoveredValue16 == 4) {
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                 return (int)(16);
                              } else {
                                 if (!(recoveredValue16 != 7)) {
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                    return (int)(16);
                                 }
                                 return (int)(0);
                              }
                           }
                        }
                     } else {
                        if (recoveredValue14 == 0) {
                           if (recoveredValue16 == 2) {
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                              return (int)(16);
                           } else {
                              if (recoveredValue16 == 4) {
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                 return (int)(16);
                              } else {
                                 if (!(recoveredValue16 != 7)) {
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                    return (int)(16);
                                 }
                                 return (int)(0);
                              }
                           }
                        } else {
                           int recoveredValue456 = (recoveredValue13 > 0L ? 1 : recoveredValue13 == 0L ? 0 : -1);
                           if (recoveredValue456 != 0) {
                              long recoveredValue461;
                              joinrecoveredValue457: {
                        if (recoveredValue14 == 0) {
                                 long recoveredValue458 = -(recoveredValue13);
                                 recoveredValue461 = (long)(recoveredValue458);
                                 break joinrecoveredValue457;
                              } else {
                                 recoveredValue461 = (long)(recoveredValue13);
                                 break joinrecoveredValue457;
                              }
                              }
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u224C_ = recoveredValue461;
                              int recoveredValue462 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                              int recoveredValue463 = (recoveredValue462 + recoveredValue17);
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue463;
                              ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 15;
                              return (int)(15);
                           } else {
                              if (!(0 != recoveredValue14)) {
                                 long recoveredValue468;
                                 joinrecoveredValue464: {
                           if (recoveredValue14 == 0) {
                                    long recoveredValue465 = -(recoveredValue13);
                                    recoveredValue468 = (long)(recoveredValue465);
                                    break joinrecoveredValue464;
                                 } else {
                                    recoveredValue468 = (long)(recoveredValue13);
                                    break joinrecoveredValue464;
                                 }
                                 }
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u224C_ = recoveredValue468;
                                 int recoveredValue469 = ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_;
                                 int recoveredValue470 = (recoveredValue469 + recoveredValue17);
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u2326_ = recoveredValue470;
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 15;
                                 return (int)(15);
                              }
                              if (recoveredValue16 == 2) {
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                 ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                 return (int)(16);
                              } else {
                                 if (recoveredValue16 == 4) {
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                    ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                    return (int)(16);
                                 } else {
                                    if (!(recoveredValue16 != 7)) {
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u232D_ = recoveredValue17;
                                       ((com.spire.presentation.packages.sprndq)(this)).spr_u00AE_ = 16;
                                       return (int)(16);
                                    }
                                    return (int)(0);
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
