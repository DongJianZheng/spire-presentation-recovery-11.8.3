package com.spire.presentation.packages;

public class sprulda extends sprndda {
   public int spr_u2018_;
   private sprhdda spr_u2020_ = sprhdda.spr_u2023_;
   public byte[] spr_u2026_;
   private boolean spr_u203C_ = true;
   public char[] spr_u201D_;
   public int spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      byte[] abyte = new byte[3];
      boolean flag1 = true;
      this.spr_u2026_ = abyte;
      this.spr_u2018_ = 0;
      this.spr_u2031_ = 0;
      this.spr_u203C_ = true;
      char[] achar = new char[3];
      boolean flag = true;
      this.spr_u201D_ = achar;
      super.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int spr_u2538__u2019_/* $VF was: spr┸’ */(byte[] abyte, int i, int j, boolean k) {
      if (abyte == null) {
         throw new sprkyja(sprmuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aG\f[\u000b"));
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

   public sprulda() {
      byte[] abyte = new byte[3];
      boolean flag1 = true;
      this.spr_u2026_ = abyte;
      char[] achar = new char[3];
      boolean flag = true;
      this.spr_u201D_ = achar;
      this.spr_u2018_ = 0;
      this.spr_u2031_ = 0;
   }

   @Override
   public int spr_u2533__u215C_/* $VF was: spr┳⅜ */(byte[] abyte, int i, int j, char[] achar, int k, boolean l) {
      if (abyte == null) {
         throw new sprkyja(sprfjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("LLZP]"));
      }

      if (achar == null) {
         throw new sprkyja(sprmuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bV\u0019L\u000b"));
      }

      if (i >= 0 && i <= abyte.length) {
         if (j >= 0 && i + j <= abyte.length) {
            if (k >= 0 && k <= achar.length) {
               boolean flag = false;
               int i1 = k;

               while (true) {
                  int i4 = j;

                  while (true) {
                     j--;
                     if (i4 <= 0) {
                        if (l) {
                           int j1;
                           for (int k2 = j1 = 0; k2 < this.spr_u2031_; k2 = j1) {
                              int l3 = k++;
                              char c4 = this.spr_u201D_[j1];
                              j1++;
                              achar[l3] = c4;
                           }

                           this.spr_u2504_/* $VF was: spr┄ */();
                        }

                        return k - i1;
                     }

                     byte b0;
                     byte b1;
                     label243: {
                        b0 = abyte[i];
                        i++;
                        if (this.spr_u2018_ == 3) {
                           if (this.spr_u203C_) {
                              if (this.spr_u2026_[0] == 27 && this.spr_u2026_[1] == 36 && this.spr_u2026_[2] == 41 && b0 == 67) {
                                 i4 = j;
                                 byte[] abyte20 = new byte[3];
                                 boolean flag26 = true;
                                 this.spr_u2026_ = abyte20;
                                 char[] achar20 = new char[3];
                                 boolean flag18 = true;
                                 this.spr_u201D_ = achar20;
                                 this.spr_u2018_ = 0;
                                 this.spr_u2031_ = 0;
                                 continue;
                              }

                              achar[k++] = this.spr_u201D_[0];
                              if (this.spr_u2026_[1] == 27) {
                                 byte[] abyte8 = new byte[3];
                                 boolean flag2 = true;
                                 byte[] abyte3 = abyte8;
                                 System.arraycopy(this.spr_u2026_, 1, abyte3, 0, this.spr_u2018_ - 1);
                                 char[] achar18 = new char[3];
                                 boolean flag16 = true;
                                 char[] achar3 = achar18;
                                 System.arraycopy(this.spr_u201D_, 1, achar3, 0, this.spr_u2031_ - 1);
                                 this.spr_u2026_ = abyte3;
                                 this.spr_u201D_ = achar3;
                                 this.spr_u2018_--;
                                 this.spr_u2031_--;
                              } else if (this.spr_u2026_[2] == 27) {
                                 if (this.spr_u2026_[1] != 14 && this.spr_u2026_[1] != 15) {
                                    achar[k++] = this.spr_u201D_[1];
                                    byte[] abyte10 = new byte[3];
                                    boolean flag4 = true;
                                    byte[] abyte5 = abyte10;
                                    abyte5[0] = this.spr_u2026_[2];
                                    char[] achar8 = new char[3];
                                    flag4 = true;
                                    char[] achar5 = achar8;
                                    achar8[0] = this.spr_u201D_[2];
                                    this.spr_u2026_ = abyte5;
                                    this.spr_u201D_ = achar5;
                                    this.spr_u2018_ = 1;
                                    this.spr_u2031_ = 1;
                                 } else {
                                    byte[] abyte9 = new byte[3];
                                    boolean flag3 = true;
                                    byte[] abyte4 = abyte9;
                                    abyte4[0] = this.spr_u2026_[2];
                                    char[] achar7 = new char[3];
                                    flag3 = true;
                                    char[] achar4 = achar7;
                                    achar7[0] = this.spr_u201D_[1];
                                    this.spr_u2026_ = abyte4;
                                    this.spr_u201D_ = achar4;
                                    this.spr_u2018_ = 1;
                                    this.spr_u2031_ = 1;
                                 }
                              } else {
                                 int l1;
                                 for (int j2 = l1 = 1; j2 < this.spr_u2031_; j2 = l1) {
                                    int i3 = k++;
                                    char c1 = this.spr_u201D_[l1];
                                    l1++;
                                    achar[i3] = c1;
                                 }
                                 byte[] abyte18 = new byte[3];
                                 boolean flag24 = true;
                                 this.spr_u2026_ = abyte18;
                                 char[] achar19 = new char[3];
                                 boolean flag17 = true;
                                 this.spr_u201D_ = achar19;
                                 this.spr_u2018_ = 0;
                                 this.spr_u2031_ = 0;
                              }
                              break label243;
                           }

                           if (this.spr_u2026_[2] == 14) {
                              achar[k++] = this.spr_u201D_[0];
                              if (this.spr_u2026_[1] == 27) {
                                 byte[] abyte7 = new byte[3];
                                 boolean flag1 = true;
                                 byte[] abyte2 = abyte7;
                                 abyte2[0] = this.spr_u2026_[1];
                                 abyte2[1] = this.spr_u2026_[2];
                                 char[] achar6 = new char[3];
                                 flag1 = true;
                                 char[] achar2 = achar6;
                                 achar6[0] = this.spr_u201D_[1];
                                 this.spr_u2026_ = abyte2;
                                 this.spr_u201D_ = achar2;
                                 this.spr_u2018_ = 2;
                                 this.spr_u2031_ = 1;
                              } else {
                                 int k1;
                                 for (int i2 = k1 = 1; i2 < this.spr_u2031_; i2 = k1) {
                                    int l2 = k++;
                                    char c0 = this.spr_u201D_[k1];
                                    k1++;
                                    achar[l2] = c0;
                                 }
                                 byte[] abyte17 = new byte[3];
                                 boolean flag23 = true;
                                 this.spr_u2026_ = abyte17;
                                 char[] achar17 = new char[3];
                                 boolean flag15 = true;
                                 this.spr_u201D_ = achar17;
                                 this.spr_u2018_ = 0;
                                 this.spr_u2031_ = 0;
                              }
                              break label243;
                           }

                           if (this.spr_u2026_[1] == 14) {
                              achar[k++] = this.spr_u201D_[0];
                              if (this.spr_u2026_[2] == 9 || this.spr_u2026_[2] == 10 || this.spr_u2026_[2] == 32) {
                                 achar[k++] = this.spr_u322F__u20E0__u215B_/* $VF was: spr㈯⃠⅛ */(this.spr_u2026_[2]);
                                 byte[] abyte16 = new byte[3];
                                 boolean flag22 = true;
                                 this.spr_u2026_ = abyte16;
                                 char[] achar16 = new char[3];
                                 boolean flag14 = true;
                                 this.spr_u201D_ = achar16;
                                 this.spr_u2018_ = 0;
                                 this.spr_u2031_ = 0;
                              } else if (b0 == 27) {
                                 if (this.spr_u2026_[2] == 27) {
                                    this.spr_u2031_ = 0;
                                    char[] achar9 = new char[3];
                                    boolean flag29 = true;
                                    this.spr_u201D_ = achar9;
                                    this.spr_u201D_[this.spr_u2031_++] = 27;
                                    this.spr_u201D_[this.spr_u2031_++] = '?';
                                    byte[] abyte12 = new byte[3];
                                    boolean flag6 = true;
                                    this.spr_u2026_ = abyte12;
                                    this.spr_u2018_ = 0;
                                    this.spr_u2026_[this.spr_u2018_++] = 27;
                                    this.spr_u2026_[this.spr_u2018_++] = 27;
                                    i4 = j;
                                    continue;
                                 }

                                 achar[k++] = this.spr_u322F__u20E0__u215B_/* $VF was: spr㈯⃠⅛ */(this.spr_u2026_[2]);
                                 byte[] abyte13 = new byte[3];
                                 boolean flag19 = true;
                                 this.spr_u2026_ = abyte13;
                                 char[] achar13 = new char[3];
                                 boolean flag11 = true;
                                 this.spr_u201D_ = achar13;
                                 this.spr_u2018_ = 0;
                                 this.spr_u2031_ = 0;
                              } else {
                                 if (this.spr_u2026_[2] != 27) {
                                    achar[k++] = this.spr_u2523__u215B_/* $VF was: spr┣⅛ */(this.spr_u2026_[2], b0);
                                    i4 = j;
                                    byte[] abyte15 = new byte[3];
                                    boolean flag21 = true;
                                    this.spr_u2026_ = abyte15;
                                    char[] achar15 = new char[3];
                                    boolean flag13 = true;
                                    this.spr_u201D_ = achar15;
                                    this.spr_u2018_ = 0;
                                    this.spr_u2031_ = 0;
                                    continue;
                                 }

                                 byte[] abyte14 = new byte[3];
                                 boolean flag20 = true;
                                 this.spr_u2026_ = abyte14;
                                 char[] achar14 = new char[3];
                                 boolean flag12 = true;
                                 this.spr_u201D_ = achar14;
                                 this.spr_u2018_ = 0;
                                 this.spr_u2031_ = 0;
                                 this.spr_u2026_[this.spr_u2018_++] = 27;
                                 this.spr_u201D_[this.spr_u2031_++] = '?';
                              }
                              break label243;
                           }

                           if (b0 == 27) {
                              achar[k++] = this.spr_u201D_[0];
                              sprulda sprulda;
                              if (this.spr_u2026_[2] != 9 && this.spr_u2026_[2] != 10 && this.spr_u2026_[2] != 32) {
                                 achar[k++] = '?';
                                 sprulda = this;
                              } else {
                                 achar[k++] = this.spr_u322F__u20E0__u215B_/* $VF was: spr㈯⃠⅛ */(this.spr_u2026_[2]);
                                 sprulda = this;
                              }

                              byte[] abyte11 = new byte[3];
                              boolean flag28 = true;
                              sprulda.spr_u2026_ = abyte11;
                              char[] achar12 = new char[3];
                              boolean flag10 = true;
                              this.spr_u201D_ = achar12;
                              this.spr_u2018_ = 0;
                              this.spr_u2031_ = 0;
                              break label243;
                           }

                           achar[k++] = this.spr_u201D_[0];
                           if (this.spr_u2026_[1] == 27) {
                              byte[] abyte6 = new byte[3];
                              boolean flag27 = true;
                              byte[] abyte1 = abyte6;
                              System.arraycopy(this.spr_u2026_, 1, abyte1, 0, this.spr_u2018_ - 1);
                              char[] achar11 = new char[3];
                              boolean flag9 = true;
                              char[] achar1 = achar11;
                              System.arraycopy(this.spr_u201D_, 1, achar1, 0, this.spr_u2031_ - 1);
                              this.spr_u2026_ = abyte1;
                              this.spr_u201D_ = achar1;
                              this.spr_u2018_--;
                              this.spr_u2031_--;
                              break label243;
                           }

                           if (this.spr_u2026_[2] == 9 || this.spr_u2026_[2] == 10 || this.spr_u2026_[2] == 32) {
                              achar[k++] = this.spr_u322F__u20E0__u215B_/* $VF was: spr㈯⃠⅛ */(this.spr_u2026_[2]);
                              byte[] abyte22 = new byte[3];
                              boolean flag31 = true;
                              this.spr_u2026_ = abyte22;
                              char[] achar22 = new char[3];
                              boolean flag8 = true;
                              this.spr_u201D_ = achar22;
                              this.spr_u2018_ = 0;
                              this.spr_u2031_ = 0;
                              break label243;
                           }

                           byte[] abyte21 = new byte[3];
                           boolean flag30 = true;
                           abyte21[0] = this.spr_u2026_[2];
                           abyte21[1] = 0;
                           abyte21[2] = 0;
                           this.spr_u2026_ = abyte21;
                           char[] achar21 = new char[3];
                           boolean flag7 = true;
                           achar21[0] = this.spr_u201D_[1];
                           achar21[1] = 0;
                           achar21[2] = 0;
                           this.spr_u201D_ = achar21;
                           this.spr_u2018_ = 1;
                           this.spr_u2031_ = 1;
                        }
                     }

                     label191: {
                        if (this.spr_u2018_ == 2) {
                           if (this.spr_u203C_) {
                              if (b0 != 14 && b0 != 15) {
                                 this.spr_u2026_[this.spr_u2018_++] = b0;
                                 this.spr_u201D_[this.spr_u2031_++] = this.spr_u322F__u20E0__u215B_/* $VF was: spr㈯⃠⅛ */(b0);
                                 i4 = j;
                                 continue;
                              }

                              this.spr_u2026_[this.spr_u2018_++] = b0;
                              break label191;
                           }

                           if (this.spr_u2026_[this.spr_u2018_ - 1] == 27) {
                              sprulda spruldaxxx;
                              if (b0 == 27) {
                                 this.spr_u201D_[this.spr_u2031_ - 1] = 27;
                                 this.spr_u201D_[this.spr_u2031_++] = '?';
                                 spruldaxxx = this;
                              } else {
                                 spruldaxxx = this;
                                 this.spr_u201D_[this.spr_u2031_ - 1] = this.spr_u2523__u215B_/* $VF was: spr┣⅛ */(this.spr_u2026_[this.spr_u2018_ - 1], b0);
                              }

                              spruldaxxx.spr_u2026_[this.spr_u2018_++] = b0;
                              break label191;
                           }

                           if (b0 == 27) {
                              this.spr_u201D_[this.spr_u2031_++] = '?';
                              this.spr_u2026_[this.spr_u2018_++] = b0;
                              break label191;
                           }

                           sprulda spruldax;
                           if (b0 != 9 && b0 != 10 && b0 != 32) {
                              if (b0 != 14 && b0 != 15) {
                                 this.spr_u201D_[this.spr_u2031_++] = '?';
                              }

                              spruldax = this;
                           } else {
                              this.spr_u201D_[this.spr_u2031_++] = this.spr_u322F__u20E0__u215B_/* $VF was: spr㈯⃠⅛ */(b0);
                              spruldax = this;
                           }

                           spruldax.spr_u2026_[this.spr_u2018_++] = b0;
                        }

                     }

                     label175: {
                        if (this.spr_u2018_ == 1) {
                           if (!this.spr_u203C_) {
                              if (this.spr_u2026_[0] == 27) {
                                 if (b0 == 27) {
                                    this.spr_u201D_[this.spr_u2031_ - 1] = 27;
                                    this.spr_u201D_[this.spr_u2031_++] = '?';
                                    this.spr_u2026_[this.spr_u2018_++] = b0;
                                    i4 = j;
                                 } else {
                                    this.spr_u201D_[this.spr_u2031_ - 1] = this.spr_u2523__u215B_/* $VF was: spr┣⅛ */(this.spr_u2026_[this.spr_u2018_ - 1], b0);
                                    this.spr_u2026_[this.spr_u2018_++] = b0;
                                    i4 = j;
                                 }
                              } else {
                                 achar[k++] = this.spr_u2523__u215B_/* $VF was: spr┣⅛ */(this.spr_u2026_[0], b0);
                                 i4 = j;
                                 byte[] abyte19 = new byte[3];
                                 boolean flag25 = true;
                                 this.spr_u2026_ = abyte19;
                                 this.spr_u2018_ = 0;
                                 this.spr_u2031_ = 0;
                                 char[] achar10 = new char[3];
                                 boolean flag5 = true;
                                 this.spr_u201D_ = achar10;
                              }
                              continue;
                           }

                           if (this.spr_u2026_[0] == 27) {
                              if (b0 != 14 && b0 != 15) {
                                 this.spr_u201D_[this.spr_u2031_++] = this.spr_u322F__u20E0__u215B_/* $VF was: spr㈯⃠⅛ */(b0);
                              }

                              this.spr_u2026_[this.spr_u2018_++] = b0;
                              b1 = b0;
                              break label175;
                           }
                        }

                        b1 = b0;
                     }

                     if (b1 == 14) {
                        i4 = j;
                        this.spr_u203C_ = false;
                     } else {
                        if (b0 != 15) {
                           if (this.spr_u2018_ == 0) {
                              if (b0 == 27) {
                                 this.spr_u2026_[this.spr_u2018_++] = b0;
                                 if (this.spr_u203C_) {
                                    this.spr_u201D_[this.spr_u2031_++] = this.spr_u322F__u20E0__u215B_/* $VF was: spr㈯⃠⅛ */(b0);
                                 } else {
                                    this.spr_u201D_[this.spr_u2031_++] = '?';
                                 }
                              } else if (this.spr_u203C_) {
                                 int k3 = k;
                                 char c3 = this.spr_u322F__u20E0__u215B_/* $VF was: spr㈯⃠⅛ */(b0);
                                 k++;
                                 achar[k3] = c3;
                              } else if (b0 != 9 && b0 != 10 && b0 != 32) {
                                 this.spr_u2026_[this.spr_u2018_++] = b0;
                                 this.spr_u201D_[this.spr_u2031_++] = '?';
                              } else {
                                 int j3 = k;
                                 char c2 = this.spr_u322F__u20E0__u215B_/* $VF was: spr㈯⃠⅛ */(b0);
                                 k++;
                                 achar[j3] = c2;
                              }
                           }
                           break;
                        }

                        i4 = j;
                        this.spr_u203C_ = true;
                     }
                  }
               }
            } else {
               throw new sprawja(sprfjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("M]OGg[JPV"));
            }
         } else {
            throw new sprawja(sprmuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aG\f[;Q\rP\f"));
         }
      } else {
         throw new sprawja(sprfjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("LLZPg[JPV"));
      }
   }

   @Override
   public int spr_u2157__u215B_/* $VF was: spr⅗⅛ */(byte[] abyte, int i, int j, char[] achar, int k) {
      return this.spr_u2533__u215C_/* $VF was: spr┳⅜ */(abyte, i, j, achar, k, false);
   }

   @Override
   public int spr_u2509__u2019_/* $VF was: spr┉’ */(byte[] abyte, int i, int j) {
      return this.spr_u2538__u2019_/* $VF was: spr┸’ */(abyte, i, j, false);
   }

   private char spr_u322F__u20E0__u215B_(byte arg0) {
      return (arg0 & 255) < 128 ? (char)(arg0 & 255) : '?';
   }

   private char spr_u2523__u215B_(byte arg0, byte arg1) {
      int var3 = (arg0 & 255) << 8 | arg1 & 255;
      return (char)this.spr_u2020_.spr_u2042_[var3];
   }
}
