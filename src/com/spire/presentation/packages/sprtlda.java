package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprcxm;
import com.spire.presentation.packages.sprgpx;
import com.spire.presentation.packages.sprhdda;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprndda;
public class sprtlda extends sprndda {
   private int spr_u2018_;
   private int spr_u2020_;
   private char[] spr_u2026_;
   private byte[] spr_u203C_;
   private sprhdda spr_u201D_ = sprhdda.spr_u224B_;
   private boolean spr_u2031_ = false;

   @Override
   public int spr_u2538__u2019_/* $VF was: spr┸’ */(byte[] abyte, int i, int j, boolean k) {
      if (abyte == null) {
         throw new sprkyja(sprcxm.spr_u2156__u201C_/* $VF was: spr⅖“ */(";[-G*"));
      }

      if (i >= 0 && i <= abyte.length) {
         if (j >= 0 && j <= abyte.length - i) {
            char[] achar1 = new char[j];
            boolean flag = true;
            char[] achar = achar1;
            return this.spr_u2533__u215C_/* $VF was: spr┳⅜ */(abyte, i, j, achar, 0, (boolean)k);
         } else {
            throw new sprawja("count");
         }
      } else {
         throw new sprawja("index");
      }
   }

   @Override
   public int spr_u2509__u2019_/* $VF was: spr┉’ */(byte[] abyte, int i, int j) {
      return this.spr_u2538__u2019_/* $VF was: spr┸’ */(abyte, i, j, false);
   }

   @Override
   public int spr_u2157__u215B_/* $VF was: spr⅗⅛ */(byte[] abyte, int i, int j, char[] achar, int k) {
      return this.spr_u2533__u215C_/* $VF was: spr┳⅜ */(abyte, i, j, achar, k, false);
   }

   public sprtlda() {
      byte[] abyte = new byte[2];
      boolean flag1 = true;
      this.spr_u203C_ = abyte;
      char[] achar = new char[2];
      boolean flag = true;
      this.spr_u2026_ = achar;
      this.spr_u2018_ = 0;
      this.spr_u2020_ = 0;
   }

   @Override
   public int spr_u2533__u215C_/* $VF was: spr┳⅜ */(byte[] abyte, int i, int j, char[] achar, int k, boolean l) {
      if (abyte == null) {
         throw new sprkyja(sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u0002\u0012\u001e\u0015"));
      }

      if (achar == null) {
         throw new sprkyja(sprcxm.spr_u2156__u201C_/* $VF was: spr⅖“ */(":J8P*"));
      }

      if (i >= 0 && i <= abyte.length) {
         if (j >= 0 && i + j <= abyte.length) {
            if (k >= 0 && k <= achar.length) {
               int i1 = k;

               while (true) {
                  int l1 = j;

                  while (true) {
                     j--;
                     if (l1 <= 0) {
                        if (l) {
                           if (this.spr_u2020_ > 0) {
                              achar[k++] = this.spr_u2026_[0];
                           }

                           this.spr_u2504_/* $VF was: spr┄ */();
                        }

                        return k - i1;
                     }

                     byte b0 = abyte[i];
                     i++;
                     if (this.spr_u2018_ != 1) {
                        if (this.spr_u2018_ == 0) {
                           if (this.spr_u2031_) {
                              if ((b0 & 255) < 32) {
                                 int j1 = k;
                                 char c1 = this.spr_u322F__u20E0__u215B_/* $VF was: spr㈯⃠⅛ */(b0);
                                 k++;
                                 achar[j1] = c1;
                              } else {
                                 this.spr_u203C_[this.spr_u2018_++] = b0;
                                 this.spr_u2026_[this.spr_u2020_++] = '?';
                              }
                           } else if (b0 == 126) {
                              this.spr_u203C_[this.spr_u2018_++] = b0;
                              this.spr_u2026_[this.spr_u2020_++] = '?';
                           } else {
                              int k1 = k;
                              char c2 = this.spr_u322F__u20E0__u215B_/* $VF was: spr㈯⃠⅛ */(b0);
                              k++;
                              achar[k1] = c2;
                           }
                        }
                        break;
                     }

                     if (this.spr_u2031_) {
                        label76: {
                           if (this.spr_u203C_[0] == 126) {
                              if (b0 != 123) {
                                 if (b0 == 10) {
                                 } else if (b0 == 125) {
                                    this.spr_u2031_ = false;
                                 } else {
                                    achar[k++] = this.spr_u2523__u215B_/* $VF was: spr┣⅛ */(this.spr_u203C_[0], b0);
                                 }
                                 break label76;
                              }
                           } else {
                              achar[k++] = this.spr_u2523__u215B_/* $VF was: spr┣⅛ */(this.spr_u203C_[0], b0);
                           }

                        }

                        this.spr_u2543__u215C_/* $VF was: spr╃⅜ */();
                        l1 = j;
                     } else {
                        label88: {
                           if (b0 != 10) {
                              if (b0 == 125) {
                                 break label88;
                              }

                              if (b0 == 123) {
                                 this.spr_u2031_ = true;
                                 break label88;
                              }

                              if (b0 == 126) {
                                 achar[k++] = '~';
                                 break label88;
                              }

                              achar[k++] = '~';
                              int i2 = k;
                              char c0 = this.spr_u322F__u20E0__u215B_/* $VF was: spr㈯⃠⅛ */(b0);
                              k++;
                              achar[i2] = c0;
                           }

                        }

                        this.spr_u2543__u215C_/* $VF was: spr╃⅜ */();
                        l1 = j;
                     }
                  }
               }
            } else {
               throw new sprawja(sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u0013\u0007\t/\u0015\u0002\u001e\u001e"));
            }
         } else {
            throw new sprawja(sprcxm.spr_u2156__u201C_/* $VF was: spr⅖“ */(";[-G\u001aM,L-"));
         }
      } else {
         throw new sprawja(sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u0002\u0012\u001e/\u0015\u0002\u001e\u001e"));
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2543__u215C_/* $VF was: spr╃⅜ */();
      this.spr_u2031_ = false;
   }

   private char spr_u322F__u20E0__u215B_(byte arg0) {
      if ((arg0 & 255) < 128 && (arg0 & 255) != 126) {
         return (char)(arg0 & 255);
      } else if ((arg0 & 255) == 128) {
         return '€';
      } else {
         return (char)((arg0 & 255) == 255 ? '\uf8f5' : '?');
      }
   }

   private /* synthetic */ char spr_u2523__u215B_(byte arg0, byte arg1) {
        int n = (arg0 & 0xFF) << 8 | arg1 & 0xFF;
        return (char)this.spr_u201D_.spr_u2042_[n];
    }

   private void spr_u2543__u215C_() {
      byte[] recoveredValue0 = new byte[2];
      this.spr_u203C_ = recoveredValue0;
      this.spr_u2018_ = 0;
      char[] recoveredValue1 = new char[2];
      this.spr_u2026_ = recoveredValue1;
      this.spr_u2020_ = 0;
      return;
   }
}
