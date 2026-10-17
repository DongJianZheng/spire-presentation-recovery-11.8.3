package com.spire.presentation.packages;


import com.spire.presentation.packages.sprajm;
import com.spire.presentation.packages.sprcim;
import com.spire.presentation.packages.sprkfz;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sprlgm;
import com.spire.presentation.packages.sprnxe;
import com.spire.presentation.packages.sprwi;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

public class spriam extends InputStream {
   public int spr_u00A7_;
   public boolean spr_u2046_;
   public boolean spr_u2122_;
   public boolean spr_u2021_;
   public sprcim spr_u2022_;
   public InputStream spr_u00AE_;
   public boolean spr_u00A9_;
   public String spr_u2019_;
   public sprwi spr_u00B6_;
   private static final byte[] spr_u201C_;
   private boolean spr_u2018_ = false;
   public boolean spr_u2020_;
   public boolean spr_u2026_;
   public boolean spr_u203C_ = true;
   public byte[] spr_u201D_;
   public int spr_u2031_;

   @Override
   public int available() throws IOException {
      return this.spr_u00AE_.available();
   }

   public String[] spr_u06E9__u2476_/* $VF was: spr۩⑶ */() {
      return this.spr_u00B6_.size() <= 1 ? null : this.spr_u00B6_.spr_u251E__uFEFF__u2014_/* $VF was: spr┞﻿— */(1, this.spr_u00B6_.size());
   }

   @Override
   public int read() throws IOException {
      if (this.spr_u203C_) {
         if (this.spr_u2122_) {
            this.spr_u215F__u246B_/* $VF was: spr⅟⑫ */();
         }

         this.spr_u2022_.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u203C_ = false;
      }

      if (this.spr_u2046_) {
         int k;
         spriam spriam;
         if ((k = this.spr_u00AE_.read()) != 13 && (k != 10 || this.spr_u2031_ == 13)) {
            if (this.spr_u2026_ && k == 45) {
               if ((k = this.spr_u00AE_.read()) == 45) {
                  spriam = this;
                  this.spr_u2046_ = false;
                  this.spr_u203C_ = true;
                  this.spr_u2021_ = true;
               } else {
                  spriam = this;
                  k = this.spr_u00AE_.read();
               }

               spriam.spr_u2026_ = false;
               spriam = this;
            } else {
               if (k != 10 && this.spr_u2031_ != 13) {
                  this.spr_u2026_ = false;
               }

               spriam = this;
            }
         } else {
            spriam = this;
            this.spr_u2026_ = true;
         }

         spriam.spr_u2031_ = k;
         if (k < 0) {
            this.spr_u00A9_ = true;
         }

         return k;
      } else {
         if (this.spr_u00A7_ > 2 || this.spr_u2020_) {
            int i;
            if ((i = this.spr_u21C6__u233B_/* $VF was: spr⇆⌻ */()) == 13 || i == 10) {
               int i1 = i = this.spr_u21C6__u233B_/* $VF was: spr⇆⌻ */();

               while (i1 == 10 || i == 13) {
                  i1 = i = this.spr_u21C6__u233B_/* $VF was: spr⇆⌻ */();
               }

               if (i == 61) {
                  this.spr_u00A7_ = spr_u222B__u2476_/* $VF was: spr∫⑶ */(
                     this.spr_u21C6__u233B_/* $VF was: spr⇆⌻ */(),
                     this.spr_u21C6__u233B_/* $VF was: spr⇆⌻ */(),
                     this.spr_u21C6__u233B_/* $VF was: spr⇆⌻ */(),
                     this.spr_u21C6__u233B_/* $VF was: spr⇆⌻ */(),
                     this.spr_u201D_
                  );
                  if (this.spr_u00A7_ != 0) {
                     throw new sprlgm(sprkfz.spr_u2156__u201C_/* $VF was: spr⅖“ */("F9G>D*F=OxH*HxB6\u000b9Y5D*N<\u000b5N+X9L="));
                  }

                  this.spr_u2020_ = true;
                  if (((this.spr_u201D_[0] & 255) << 16 | (this.spr_u201D_[1] & 255) << 8 | this.spr_u201D_[2] & 255) != this.spr_u2022_.spr_u2540_/* $VF was: spr╀ */()) {
                     throw new sprlgm(
                        sprnxe.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "\u001e\u000b\u001eY\u001e\u0011\u0018\u001a\u0016Y\u001b\u0018\u0014\u0015\u0018\u001d]\u0010\u0013Y\u001c\u000b\u0010\u0016\u000f\u001c\u0019Y\u0010\u001c\u000e\n\u001c\u001e\u0018"
                        )
                     );
                  }

                  return this.read();
               }

               if (i == 45) {
                  while (true) {
                     if ((i = this.spr_u00AE_.read()) >= 0 && i != 10) {
                        if (i != 13) {
                           continue;
                        }

                        break;
                     }

                     break;
                  }

                  if (!this.spr_u2020_ && this.spr_u2018_) {
                     throw new sprlgm(sprkfz.spr_u2156__u201C_/* $VF was: spr⅖“ */(";Y;\u000b;C=H3\u000b6D,\u000b>D-E<"));
                  }

                  this.spr_u2020_ = false;
                  this.spr_u203C_ = true;
                  this.spr_u00A7_ = 3;
                  if (i < 0) {
                     this.spr_u00A9_ = true;
                  }

                  return -1;
               }
            }

            if (i < 0) {
               this.spr_u00A9_ = true;
               return -1;
            }

            this.spr_u00A7_ = spr_u222B__u2476_/* $VF was: spr∫⑶ */(
               i, this.spr_u21C6__u233B_/* $VF was: spr⇆⌻ */(), this.spr_u21C6__u233B_/* $VF was: spr⇆⌻ */(), this.spr_u21C6__u233B_/* $VF was: spr⇆⌻ */(), this.spr_u201D_
            );
            if (this.spr_u00A7_ == 0) {
               this.spr_u2022_.spr_u2243__u2476_/* $VF was: spr≃⑶ */(this.spr_u201D_, 0);
               return this.spr_u201D_[this.spr_u00A7_++] & 0xFF;
            }

            int j;
            for (int l = j = this.spr_u00A7_; l < 3; l = j) {
               byte b0 = this.spr_u201D_[j];
               j++;
               this.spr_u2022_.spr_u2586__u2476_/* $VF was: spr▆⑶ */(b0 & 255);
            }
         }

         return this.spr_u201D_[this.spr_u00A7_++] & 0xFF;
      }
   }

   public void spr_u2247__u2500_/* $VF was: spr≇─ */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   public String spr_u2520__u2476_/* $VF was: spr┠⑶ */() {
      return this.spr_u2019_;
   }

   public boolean spr_u2122__u2500_/* $VF was: spr™─ */() {
      return this.spr_u2046_;
   }

   public spriam(InputStream inputstream, boolean i) throws IOException {
      byte[] abyte = new byte[3];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      this.spr_u00A7_ = 3;
      this.spr_u2022_ = new sprajm();
      this.spr_u2020_ = false;
      this.spr_u2122_ = true;
      this.spr_u2019_ = null;
      this.spr_u2026_ = false;
      this.spr_u2046_ = false;
      this.spr_u2021_ = false;
      this.spr_u00B6_ = sprkoe.spr_u2328__u222C_/* $VF was: spr⌨∬ */();
      this.spr_u2031_ = 0;
      this.spr_u00AE_ = inputstream;
      this.spr_u2122_ = (boolean)i;
      if (i) {
         this.spr_u215F__u246B_/* $VF was: spr⅟⑫ */();
      }

      this.spr_u203C_ = false;
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      this.spr_u2516__u2476_/* $VF was: spr┖⑶ */(abyte.length, i, j);
      if (j == 0) {
         return 0;
      }

      int k;
      if ((k = this.read()) == -1) {
         return -1;
      }

      abyte[i] = (byte)k;

      int l;
      for (int i1 = l = 1; i1 < j; i1 = l) {
         if ((k = this.read()) == -1) {
            return l;
         }

         int j1 = i + l;
         byte b0 = (byte)k;
         l++;
         abyte[j1] = b0;
      }

      return l;
   }

   public boolean spr_u2023__u2476_/* $VF was: spr‣⑶ */() {
      return this.spr_u00A9_;
   }

   public spriam(InputStream inputstream) throws IOException {
      this(inputstream, true);
   }

   static {
      byte[] abyte = new byte[128];
      byte b0 = 1;
      spr_u201C_ = abyte;

      int i;
      for (int j = i = 0; j < spr_u201C_.length; j = i) {
         spr_u201C_[i++] = -1;
      }

      for (int k = i = 65; k <= 90; k = i) {
         int j1 = i;
         b0 = (byte)(i - 65);
         i++;
         spr_u201C_[j1] = b0;
      }

      for (int l = i = 97; l <= 122; l = i) {
         int k1 = i;
         b0 = (byte)(i - 97 + 26);
         i++;
         spr_u201C_[k1] = b0;
      }

      for (int i1 = i = 48; i1 <= 57; i1 = i) {
         int l1 = i;
         b0 = (byte)(i - 48 + 52);
         i++;
         spr_u201C_[l1] = b0;
      }

      spr_u201C_[43] = 62;
      spr_u201C_[47] = 63;
   }

   @Override
   public void close() throws IOException {
      this.spr_u00AE_.close();
   }

   private int spr_u21C6__u233B_() throws IOException {
      int var1;
      for(int var10000 = var1 = this.spr_u00AE_.read(); var10000 == 32 || var1 == 9 || var1 == 12 || var1 == 11; var10000 = var1 = this.spr_u00AE_.read()) {
      }

      if (var1 >= 128) {
         throw new sprlgm(sprnxe.spr_u2156__u201C_("\u0014\u0017\u000b\u0018\u0011\u0010\u0019Y\u001c\u000b\u0010\u0016\u000f"));
      } else {
         return var1;
      }
   }

   private /* synthetic */ boolean spr_u215F__u246B_() throws IOException {
        int n;
        boolean bl;
        boolean bl2;
        int n2;
        block18: {
            this.spr_u2019_ = null;
            n2 = 0;
            bl2 = false;
            this.spr_u00B6_ = sprkoe.spr_u2328__u222C_();
            if (this.spr_u2021_) {
                bl = bl2 = true;
            } else {
                spriam spriam2 = this;
                while ((n = spriam2.spr_u00AE_.read()) >= 0) {
                    if (n == 45 && (n2 == 0 || n2 == 10 || n2 == 13)) {
                        bl = bl2 = true;
                        break block18;
                    }
                    n2 = n;
                    spriam2 = this;
                }
                bl = bl2;
            }
        }
        if (bl) {
            int n3;
            boolean bl3;
            block19: {
                boolean bl4 = false;
                boolean bl5 = false;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byteArrayOutputStream.write(45);
                if (this.spr_u2021_) {
                    byteArrayOutputStream.write(45);
                }
                spriam spriam3 = this;
                while ((n = spriam3.spr_u00AE_.read()) >= 0) {
                    int n4;
                    if (n2 == 13 && n == 10) {
                        bl5 = true;
                    }
                    if (bl4 && n2 != 13 && n == 10) {
                        bl3 = bl5;
                        break block19;
                    }
                    if (bl4 && n == 13) {
                        bl3 = bl5;
                        break block19;
                    }
                    if (n == 13 || n2 != 13 && n == 10) {
                        String string = sprkoe.spr_u2102__u201D_((byte[])byteArrayOutputStream.toByteArray());
                        if (string.trim().length() == 0) {
                            bl3 = bl5;
                            break block19;
                        }
                        if (this.spr_u00B6_.size() != 0 && string.indexOf(58) < 0) {
                            throw new sprlgm(sprnxe.spr_u2156__u201C_((String)"\u0010\u0013\u000f\u001c\u0015\u0014\u001d]\u0018\u000f\u0014\u0012\u000b]\u0011\u0018\u0018\u0019\u001c\u000f"));
                        }
                        this.spr_u00B6_.spr_u2518__uFEFF__u2014_(string);
                        byteArrayOutputStream.reset();
                    }
                    if (n != 10 && n != 13) {
                        byteArrayOutputStream.write(n);
                        bl4 = false;
                        n4 = n;
                    } else {
                        if (n == 13 || n2 != 13 && n == 10) {
                            bl4 = true;
                        }
                        n4 = n;
                    }
                    n2 = n4;
                    spriam3 = this;
                }
                bl3 = bl5;
            }
            if (bl3 && (n3 = this.spr_u00AE_.read()) != 10) {
                throw new sprlgm(sprkfz.spr_u2156__u201C_((String)"B6H7E+B+_=E,\u000b4B6NxN6O1E?XxB6\u000b0N9O=Y+"));
            }
        }
        if (this.spr_u00B6_.size() > 0) {
            this.spr_u2019_ = this.spr_u00B6_.spr_u2534_(0);
        }
        this.spr_u2046_ = sprnxe.spr_u2156__u201C_((String)"TPTPT?<:03Y->-Y.0:78=]48*.8:<PTPTP").equals(this.spr_u2019_);
        this.spr_u2026_ = true;
        return bl2;
    }

   private static /* synthetic */ int spr_u222B__u2476_(int arg0, int arg1, int arg2, int arg3, byte[] arg4) throws IOException {
        if (arg3 < 0) {
            throw new EOFException(sprkfz.spr_u2156__u201C_((String)"-E=S(N;_=OxN6OxD>\u000b>B4NxB6\u000b9Y5D*N<\u000b+_*N9Fv"));
        }
        if (arg2 == 61) {
            int n = spr_u201C_[arg0] & 0xFF;
            int n2 = spr_u201C_[arg1] & 0xFF;
            if ((n | n2) < 0) {
                throw new sprlgm(sprnxe.spr_u2156__u201C_((String)"\u0014\u0017\u000b\u0018\u0011\u0010\u0019Y\u001c\u000b\u0010\u0016\u000f"));
            }
            arg4[2] = (byte)(n << 2 | n2 >> 4);
            return 2;
        }
        if (arg3 == 61) {
            byte by = spr_u201C_[arg0];
            byte by2 = spr_u201C_[arg1];
            byte by3 = spr_u201C_[arg2];
            if ((by | by2 | by3) < 0) {
                throw new sprlgm(sprkfz.spr_u2156__u201C_((String)"1E.J4B<\u000b9Y5D*"));
            }
            arg4[1] = (byte)(by << 2 | by2 >> 4);
            arg4[2] = (byte)(by2 << 4 | by3 >> 2);
            return 1;
        }
        byte by = spr_u201C_[arg0];
        byte by4 = spr_u201C_[arg1];
        byte by5 = spr_u201C_[arg2];
        byte by6 = spr_u201C_[arg3];
        if ((by | by4 | by5 | by6) < 0) {
            throw new sprlgm(sprnxe.spr_u2156__u201C_((String)"\u0014\u0017\u000b\u0018\u0011\u0010\u0019Y\u001c\u000b\u0010\u0016\u000f"));
        }
        arg4[0] = (byte)(by << 2 | by4 >> 4);
        arg4[1] = (byte)(by4 << 4 | by5 >> 2);
        arg4[2] = (byte)(by5 << 6 | by6);
        return 0;
    }

   private void spr_u2516__u2476_(int arg0, int arg1, int arg2) {
      if (arg1 < 0) {
         java.lang.IndexOutOfBoundsException recoveredValue3 = new java.lang.IndexOutOfBoundsException((java.lang.String)((com.spire.presentation.packages.sprkfz.spr_u2156__u201C_((java.lang.String)(("\u0017M>X=_xJ6OxG=E?_0\u000b;J6E7_xI=\u000b6N?J,B.Nv"))))));
         throw recoveredValue3;
      } else {
         if (!(arg2 >= 0)) {
            java.lang.IndexOutOfBoundsException recoveredValue7 = new java.lang.IndexOutOfBoundsException((java.lang.String)((com.spire.presentation.packages.sprkfz.spr_u2156__u201C_((java.lang.String)(("\u0017M>X=_xJ6OxG=E?_0\u000b;J6E7_xI=\u000b6N?J,B.Nv"))))));
            throw recoveredValue7;
         }
         int recoveredValue8 = (arg0 - arg2);
         if (!(arg1 <= recoveredValue8)) {
            java.lang.IndexOutOfBoundsException recoveredValue12 = new java.lang.IndexOutOfBoundsException((java.lang.String)((com.spire.presentation.packages.sprnxe.spr_u2156__u201C_((java.lang.String)(("0\u0013\u000f\u001c\u0015\u0014\u001d]\u0016\u001b\u001f\u000e\u001c\tY\u001c\u0017\u0019Y\u0011\u001c\u0013\u001e\t\u0011S"))))));
            throw recoveredValue12;
         }
         return;
      }
   }
}
