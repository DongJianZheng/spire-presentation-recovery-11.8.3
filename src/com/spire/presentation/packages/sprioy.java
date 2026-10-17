package com.spire.presentation.packages;

import java.awt.Color;

public class sprioy extends sprtwr {
   public sprwvn spr_u203C_ = new sprwvn();
   public static final int spr_u201D_ = 4003;
   public boolean spr_u2031_ = false;

   public sprioy(Object object, int i, int j, int k, byte[] abyte, short l) {
      this.spr_u2026_ = i;
      this.spr_u2019_ = object;
      this.spr_u00A9_ = (short)(l >> 4);
      this.spr_u2031_ = k != 0;
      byte[] abyte1 = new byte[k];
      boolean flag = true;
      this.spr_u201C_ = abyte1;
      System.arraycopy(abyte, j, this.spr_u201C_, 0, k);
      this.spr_u00AC__u2544_/* $VF was: spr¬╄ */(abyte, j, k);
   }

   public sprioy() {
      this.spr_u2026_ = 4003;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return this.spr_u201C_.length;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      long j2 = 0L;
      int k = 0;
      int i2 = k + 2;
      int a = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + k);

      int ax;
      for (int k9 = ax = 0; k9 < a; k9 = ++ax) {
         sprozy sprozy = new sprozy();
         sprozy sprozyx = null;
         if (ax > 0 && this.spr_u00A9_ < sprszaa.spr_u00AE_.spr_u2540_/* $VF was: spr╀ */()) {
            sprozyx = (sprozy)this.spr_u203C_.get(ax - 1);
         }

         try {
            if (this.spr_u00A9_ >= sprszaa.spr_u00AE_.spr_u2540_/* $VF was: spr╀ */()) {
               i2 += 2;
            }

            int l9 = i + i2;
            k = i2 + 4;
            sprozy.spr_u201D_.spr_u2030_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, l9);
            sprozy sprozyxx;
            if ((sprozy.spr_u201D_.spr_u2030_ & 4294967295L & 15L) != 0L) {
               sprozyxx = sprozy;
               int i10 = k;
               k += 2;
               sprozy.spr_u201D_.spr_u2019_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + i10);
            } else {
               if (sprozyx != null) {
                  sprozy.spr_u201D_.spr_u2030_ = sprozy.spr_u201D_.spr_u2030_ | sprozyx.spr_u201D_.spr_u2030_ & 4294967295L & 15L;
                  sprozy.spr_u201D_.spr_u2019_ = sprozyx.spr_u201D_.spr_u2019_;
               }

               sprozyxx = sprozy;
            }

            sprozy sprozyxxx;
            if ((sprozyxx.spr_u201D_.spr_u2030_ & 4294967295L & 128L) != 0L) {
               sprozyxxx = sprozy;
               int i5 = k;
               k += 2;
               sprozy.spr_u201D_.spr_u203C_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + i5);
            } else {
               if (sprozyx != null) {
                  sprozy.spr_u201D_.spr_u203C_ = sprozyx.spr_u201D_.spr_u203C_;
                  sprozy.spr_u201D_.spr_u2030_ |= 128L;
               }

               sprozyxxx = sprozy;
            }

            sprozy sprozyxx2;
            if ((sprozyxxx.spr_u201D_.spr_u2030_ & 4294967295L & 16L) != 0L) {
               sprozyxx2 = sprozy;
               int j5 = k;
               k += 2;
               sprozy.spr_u201D_.spr_u2031_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + j5);
            } else {
               if (sprozyx != null) {
                  sprozy.spr_u201D_.spr_u2031_ = sprozyx.spr_u201D_.spr_u2031_;
                  sprozy.spr_u201D_.spr_u2030_ |= 16L;
               }

               sprozyxx2 = sprozy;
            }

            sprozy sprozyxxxxx;
            if ((sprozyxx2.spr_u201D_.spr_u2030_ & 4294967295L & 64L) != 0L) {
               sprozyxxxxx = sprozy;
               int k5 = k;
               k += 2;
               sprozy.spr_u201D_.spr_u2013_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + k5);
            } else {
               if (sprozyx != null) {
                  sprozy.spr_u201D_.spr_u2013_ = sprozyx.spr_u201D_.spr_u2013_;
                  sprozy.spr_u201D_.spr_u2030_ |= 64L;
               }

               sprozyxxxxx = sprozy;
            }

            if ((sprozyxxxxx.spr_u201D_.spr_u2030_ & 4294967295L & 32L) != 0L) {
               long axx = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + k);
               k += 4;
               sprozy.spr_u201D_.spr_u00A9_ = axx;
               if ((axx & 4294967295L) == 4294967295L) {
                  sprozy.spr_u201D_.spr_u2042_ = sprmqja.spr_u2031__u233E__uFEFF__u2014_/* $VF was: spr‱⌾﻿— */(Color.BLACK);
                  sprozy.spr_u201D_.spr_u2018_ = 3;
                  sprozy.spr_u201D_.spr_u00A7_ = true;
               } else {
                  sprozy.spr_u201D_.spr_u00A7_ = false;
                  sprozy.spr_u201D_.spr_u2018_ = -1;
                  if ((axx & 4294967295L & 4261412864L) == 4261412864L) {
                     axx &= 16777215L;
                     sprozy.spr_u201D_.spr_u2042_ = spraqaa.spr_u252D__u25A5_/* $VF was: spr┭▥ */(axx);
                  } else {
                     int k1 = (byte)((axx & 4294967295L) >> 24);
                     sprozy.spr_u201D_.spr_u2018_ = (k1 & 0xFF & 8) != 0 ? (int)(axx & 4294967295L & 65535L) : k1 & 0xFF;
                     sprozy.spr_u201D_.spr_u2042_ = sprmqja.spr_u2031__u233E__uFEFF__u2014_/* $VF was: spr‱⌾﻿— */(Color.BLACK);
                  }
               }
            } else if (sprozyx != null) {
               sprozy.spr_u201D_.spr_u2042_ = sprozyx.spr_u201D_.spr_u2042_;
               sprozy.spr_u201D_.spr_u2018_ = sprozyx.spr_u201D_.spr_u2018_;
               sprozy.spr_u201D_.spr_u00A7_ = sprozyx.spr_u201D_.spr_u00A7_;
               sprozy.spr_u201D_.spr_u2030_ |= 32L;
            }

            label378: {
               if (ax == 0 && this.spr_u00A9_ < sprszaa.spr_u00AE_.spr_u2540_/* $VF was: spr╀ */()) {
                  if ((sprozy.spr_u201D_.spr_u2030_ & 4294967295L & 3840L) != 0L) {
                     l9 = k;
                     k += 2;
                     sprozy.spr_u201D_.spr_uFE3B_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + l9);
                  }

                  if ((sprozy.spr_u201D_.spr_u2030_ & 4294967295L & 4096L) != 0L) {
                     l9 = k;
                     k += 2;
                     sprozy.spr_u201D_.spr_u00AE_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + l9);
                  }

                  if ((sprozy.spr_u201D_.spr_u2030_ & 4294967295L & 8192L) != 0L) {
                     l9 = k;
                     k += 2;
                     sprozy.spr_u201D_.spr_u201C_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + l9);
                  }

                  if ((sprozy.spr_u201D_.spr_u2030_ & 4294967295L & 16384L) != 0L) {
                     l9 = k;
                     k += 2;
                     sprozy.spr_u201D_.spr_uFEFF__u2014_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + l9);
                  }

                  if ((sprozy.spr_u201D_.spr_u2030_ & 4294967295L & 32768L) != 0L) {
                     l9 = k;
                     k += 2;
                     sprozy.spr_u201D_.spr_u2020_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + l9);
                  }

                  if ((sprozy.spr_u201D_.spr_u2030_ & 4294967295L & 65536L) != 0L) {
                     l9 = k;
                     k += 2;
                     sprozy.spr_u201D_.spr_u2023_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + l9);
                  }

                  if ((sprozy.spr_u201D_.spr_u2030_ & 4294967295L & 131072L) != 0L) {
                     l9 = k;
                     k += 2;
                     sprozy.spr_u201D_.spr_u201D_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + l9);
                  }

                  if ((sprozy.spr_u201D_.spr_u2030_ & 4294967295L & 2097152L) != 0L) {
                     int k4 = k;
                     k += 2;
                     int short4 = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + k4);

                     int k2;
                     for (int k3 = k2 = 0; k3 < short4; k += 4) {
                        k3 = ++k2;
                     }
                  }

                  if ((sprozy.spr_u201D_.spr_u2030_ & 4294967295L & 262144L) != 0L) {
                     k += 2;
                  }

                  if ((sprozy.spr_u201D_.spr_u2030_ & 4294967295L & 524288L) != 0L) {
                     int l4 = k;
                     k += 2;
                     int short5 = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + l4);
                     sprozy.spr_u201D_.spr_u2021_ = (short)(short5 & 1);
                     sprozy.spr_u201D_.spr_u2022_ = (short)(short5 >> 1 & 1);
                     sprozy.spr_u201D_.spr_u00AC_ = (short)(short5 >> 2 & 1);
                  }

                  if ((sprozy.spr_u201D_.spr_u2030_ & 4294967295L & 1048576L) != 0L) {
                     sprozyxxx = sprozy;
                     int k7 = k;
                     k += 2;
                     sprozy.spr_u201D_.spr_u2046_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + k7);
                     break label378;
                  }
               } else {
                  sprozy sprozyxxxxxx;
                  if ((sprozy.spr_u201D_.spr_u2030_ & 4294967295L & 2048L) != 0L) {
                     sprozyxxxxxx = sprozy;
                     int l5 = k;
                     k += 2;
                     sprozy.spr_u201D_.spr_uFE3B_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + l5);
                  } else {
                     if (sprozyx != null) {
                        sprozy.spr_u201D_.spr_uFE3B_ = sprozyx.spr_u201D_.spr_uFE3B_;
                        sprozy.spr_u201D_.spr_u2030_ |= 2048L;
                     }

                     sprozyxxxxxx = sprozy;
                  }

                  sprozy sprozyxxxxxxx;
                  if ((sprozyxxxxxx.spr_u201D_.spr_u2030_ & 4294967295L & 4096L) != 0L) {
                     sprozyxxxxxxx = sprozy;
                     int i6 = k;
                     k += 2;
                     sprozy.spr_u201D_.spr_u00AE_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + i6);
                  } else {
                     if (sprozyx != null) {
                        sprozy.spr_u201D_.spr_u00AE_ = sprozyx.spr_u201D_.spr_u00AE_;
                        sprozy.spr_u201D_.spr_u2030_ |= 4096L;
                     }

                     sprozyxxxxxxx = sprozy;
                  }

                  sprozy sprozyxxxxxxxx;
                  if ((sprozyxxxxxxx.spr_u201D_.spr_u2030_ & 4294967295L & 8192L) != 0L) {
                     sprozyxxxxxxxx = sprozy;
                     int j6 = k;
                     k += 2;
                     sprozy.spr_u201D_.spr_u201C_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + j6);
                  } else {
                     if (sprozyx != null) {
                        sprozy.spr_u201D_.spr_u201C_ = sprozyx.spr_u201D_.spr_u201C_;
                        sprozy.spr_u201D_.spr_u2030_ |= 8192L;
                     }

                     sprozyxxxxxxxx = sprozy;
                  }

                  sprozy sprozyxxxxxxxxx;
                  if ((sprozyxxxxxxxx.spr_u201D_.spr_u2030_ & 4294967295L & 16384L) != 0L) {
                     sprozyxxxxxxxxx = sprozy;
                     int k6 = k;
                     k += 2;
                     sprozy.spr_u201D_.spr_uFEFF__u2014_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + k6);
                  } else {
                     if (sprozyx != null) {
                        sprozy.spr_u201D_.spr_uFEFF__u2014_ = sprozyx.spr_u201D_.spr_uFEFF__u2014_;
                        sprozy.spr_u201D_.spr_u2030_ |= 16384L;
                     }

                     sprozyxxxxxxxxx = sprozy;
                  }

                  if ((sprozyxxxxxxxxx.spr_u201D_.spr_u2030_ & 4294967295L & 32768L) != 0L) {
                     k += 2;
                  }

                  sprozy sprozyxxxxxxxxxx;
                  if ((sprozy.spr_u201D_.spr_u2030_ & 4294967295L & 256L) != 0L) {
                     sprozyxxxxxxxxxx = sprozy;
                     int l6 = k;
                     k += 2;
                     sprozy.spr_u201D_.spr_u2020_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + l6);
                  } else {
                     if (sprozyx != null) {
                        sprozy.spr_u201D_.spr_u2020_ = sprozyx.spr_u201D_.spr_u2020_;
                        sprozy.spr_u201D_.spr_u2030_ |= 256L;
                     }

                     sprozyxxxxxxxxxx = sprozy;
                  }

                  if ((sprozyxxxxxxxxxx.spr_u201D_.spr_u2030_ & 4294967295L & 512L) != 0L) {
                     k += 2;
                  }

                  sprozy sprozyxxxxxxxxxxx;
                  if ((sprozy.spr_u201D_.spr_u2030_ & 4294967295L & 1024L) != 0L) {
                     sprozyxxxxxxxxxxx = sprozy;
                     int i7 = k;
                     k += 2;
                     sprozy.spr_u201D_.spr_u2023_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + i7);
                  } else {
                     if (sprozyx != null) {
                        sprozy.spr_u201D_.spr_u2023_ = sprozyx.spr_u201D_.spr_u2023_;
                        sprozy.spr_u201D_.spr_u2030_ |= 1024L;
                     }

                     sprozyxxxxxxxxxxx = sprozy;
                  }

                  if ((sprozyxxxxxxxxxxx.spr_u201D_.spr_u2030_ & 4294967295L & 65536L) != 0L) {
                     k += 2;
                  }

                  if ((sprozy.spr_u201D_.spr_u2030_ & 4294967295L & 917504L) != 0L) {
                     l9 = k;
                     k += 2;
                     int short2 = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + l9);
                     if ((sprozy.spr_u201D_.spr_u2030_ & 4294967295L & 131072L) != 0L) {
                        sprozy.spr_u201D_.spr_u2021_ = (short)(short2 & 1);
                     }

                     if ((sprozy.spr_u201D_.spr_u2030_ & 4294967295L & 262144L) != 0L) {
                        sprozy.spr_u201D_.spr_u2022_ = (short)(short2 >> 1 & 1);
                     }

                     if ((sprozy.spr_u201D_.spr_u2030_ & 4294967295L & 524288L) != 0L) {
                        sprozy.spr_u201D_.spr_u00AC_ = (short)(short2 >> 2 & 1);
                     }
                  } else if (sprozyx != null) {
                     sprozy.spr_u201D_.spr_u2021_ = sprozyx.spr_u201D_.spr_u2021_;
                     sprozy.spr_u201D_.spr_u2022_ = sprozyx.spr_u201D_.spr_u2022_;
                     sprozy.spr_u201D_.spr_u00AC_ = sprozyx.spr_u201D_.spr_u00AC_;
                     sprozy.spr_u201D_.spr_u2030_ = sprozy.spr_u201D_.spr_u2030_ | sprozyx.spr_u201D_.spr_u2030_ & 4294967295L & 917504L;
                  }

                  if ((sprozy.spr_u201D_.spr_u2030_ & 4294967295L & 1048576L) != 0L) {
                     int j4 = k;
                     k += 2;
                     int short3 = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + j4);

                     int axx;
                     for (int j3 = axx = 0; j3 < short3; k += 4) {
                        j3 = ++axx;
                     }
                  }

                  if ((sprozy.spr_u201D_.spr_u2030_ & 4294967295L & 2097152L) != 0L) {
                     sprozyxxx = sprozy;
                     int j7 = k;
                     k += 2;
                     sprozy.spr_u201D_.spr_u2046_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + j7);
                     break label378;
                  }

                  if (sprozyx != null) {
                     sprozy.spr_u201D_.spr_u2046_ = sprozyx.spr_u201D_.spr_u2046_;
                     sprozy.spr_u201D_.spr_u2030_ |= 2097152L;
                  }
               }

               sprozyxxx = sprozy;
            }

            for (long l3 = j2 = (sprozyxxx.spr_u201D_.spr_u2030_ & 4294967295L) >> 22; (l3 & 4294967295L) > 0L; l3 = j2 = (j2 & 4294967295L) >> 1) {
               if ((j2 & 4294967295L & 1L) != 0L) {
                  k += 2;
               }
            }

            l9 = i + k;
            i2 = k + 4;
            sprozy.spr_u2031_.spr_u00B6_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, l9);
            sprozy sprozyxxxxxx;
            if ((sprozy.spr_u2031_.spr_u00B6_ & 4294967295L & 65535L) != 0L) {
               sprozyxxxxxx = sprozy;
               sprozy.spr_u2031_.spr_u2019_ = false;
               int l7 = i2;
               i2 += 2;
               sprozy.spr_u2031_.spr_u2020_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + l7);
            } else {
               if (sprozyx != null) {
                  sprozy.spr_u2031_.spr_u2019_ = sprozyx.spr_u2031_.spr_u2019_;
                  sprozy.spr_u2031_.spr_u2020_ = sprozyx.spr_u2031_.spr_u2020_;
                  sprozy.spr_u2031_.spr_u00B6_ = sprozy.spr_u2031_.spr_u00B6_ | sprozyx.spr_u2031_.spr_u00B6_ & 4294967295L & 65535L;
               }

               sprozyxxxxxx = sprozy;
            }

            sprozy sprozyxxx2;
            if ((sprozyxxxxxx.spr_u2031_.spr_u00B6_ & 4294967295L & 65536L) != 0L) {
               sprozyxxx2 = sprozy;
               int i8 = i2;
               i2 += 2;
               sprozy.spr_u2031_.spr_u2022_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + i8);
            } else {
               if (sprozyx != null) {
                  sprozy.spr_u2031_.spr_u2022_ = sprozyx.spr_u2031_.spr_u2022_;
                  sprozy.spr_u2031_.spr_u00B6_ |= 65536L;
               }

               sprozyxxx2 = sprozy;
            }

            sprozy sprozyxxxxxxxx;
            if ((sprozyxxx2.spr_u2031_.spr_u00B6_ & 4294967295L & 2097152L) != 0L) {
               sprozyxxxxxxxx = sprozy;
               int j8 = i2;
               i2 += 2;
               sprozy.spr_u2031_.spr_u201D_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + j8);
            } else {
               if (sprozyx != null) {
                  sprozy.spr_u2031_.spr_u201D_ = sprozyx.spr_u2031_.spr_u201D_;
                  sprozy.spr_u2031_.spr_u00B6_ |= 2097152L;
               }

               sprozyxxxxxxxx = sprozy;
            }

            sprozy sprozyxxxxxxxxx;
            if ((sprozyxxxxxxxx.spr_u2031_.spr_u00B6_ & 4294967295L & 4194304L) != 0L) {
               sprozyxxxxxxxxx = sprozy;
               int k8 = i2;
               i2 += 2;
               sprozy.spr_u2031_.spr_u201C_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + k8);
            } else {
               if (sprozyx != null) {
                  sprozy.spr_u2031_.spr_u201C_ = sprozyx.spr_u2031_.spr_u201C_;
                  sprozy.spr_u2031_.spr_u00B6_ |= 4194304L;
               }

               sprozyxxxxxxxxx = sprozy;
            }

            sprozy sprozyxxxxxxxxxx;
            if ((sprozyxxxxxxxxx.spr_u2031_.spr_u00B6_ & 4294967295L & 8388608L) != 0L) {
               sprozyxxxxxxxxxx = sprozy;
               int l8 = i2;
               i2 += 2;
               sprozy.spr_u2031_.spr_u2026_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + l8);
            } else {
               if (sprozyx != null) {
                  sprozy.spr_u2031_.spr_u2026_ = sprozyx.spr_u2031_.spr_u2026_;
                  sprozy.spr_u2031_.spr_u00B6_ |= 8388608L;
               }

               sprozyxxxxxxxxxx = sprozy;
            }

            sprozy sprozyxxxx;
            if ((sprozyxxxxxxxxxx.spr_u2031_.spr_u00B6_ & 4294967295L & 131072L) != 0L) {
               sprozyxxxx = sprozy;
               int i9 = i2;
               i2 += 2;
               sprozy.spr_u2031_.spr_u203C_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + i9);
            } else {
               if (sprozyx != null) {
                  sprozy.spr_u2031_.spr_u203C_ = sprozyx.spr_u2031_.spr_u203C_;
                  sprozy.spr_u2031_.spr_u00B6_ |= 131072L;
               }

               sprozyxxxx = sprozy;
            }

            if ((sprozyxxxx.spr_u2031_.spr_u00B6_ & 4294967295L & 262144L) != 0L) {
               long l2 = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + i2);
               i2 += 4;
               sprozy.spr_u2031_.spr_u2018_ = l2;
               if ((l2 & 4294967295L) == 4294967295L) {
                  sprozy.spr_u2031_.spr_u00A9_ = sprmqja.spr_u2031__u233E__uFEFF__u2014_/* $VF was: spr‱⌾﻿— */(Color.BLACK);
                  sprozy.spr_u2031_.spr_u2021_ = 3;
                  sprozy.spr_u2031_.spr_u2031_ = true;
               } else {
                  sprozy.spr_u2031_.spr_u2031_ = false;
                  sprozy.spr_u2031_.spr_u2021_ = -1;
                  if ((l2 & 4294967295L & 4261412864L) == 4261412864L) {
                     l2 &= 16777215L;
                     sprozy.spr_u2031_.spr_u00A9_ = spraqaa.spr_u252D__u25A5_/* $VF was: spr┭▥ */(l2);
                  } else {
                     int l1 = (byte)((l2 & 4294967295L) >> 24);
                     sprozy.spr_u2031_.spr_u2021_ = (l1 & 0xFF & 8) != 0 ? (int)(l2 & 4294967295L & 65535L) : l1 & 0xFF;
                     sprozy.spr_u2031_.spr_u00A9_ = sprmqja.spr_u2031__u233E__uFEFF__u2014_/* $VF was: spr‱⌾﻿— */(Color.BLACK);
                  }
               }
            } else if (sprozyx != null) {
               sprozy.spr_u2031_.spr_u00A9_ = sprozyx.spr_u2031_.spr_u00A9_;
               sprozy.spr_u2031_.spr_u2018_ = sprozyx.spr_u2031_.spr_u2018_;
               sprozy.spr_u2031_.spr_u2021_ = sprozyx.spr_u2031_.spr_u2021_;
               sprozy.spr_u2031_.spr_u2031_ = sprozyx.spr_u2031_.spr_u2031_;
               sprozy.spr_u2031_.spr_u00B6_ |= 262144L;
            }

            sprozy sprozyxxxxxxxxxxxx;
            if ((sprozy.spr_u2031_.spr_u00B6_ & 4294967295L & 524288L) != 0L) {
               sprozyxxxxxxxxxxxx = sprozy;
               int j9 = i2;
               i2 += 2;
               sprozy.spr_u2031_.spr_u00AE_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + j9);
            } else {
               if (sprozyx != null) {
                  sprozy.spr_u2031_.spr_u00AE_ = sprozyx.spr_u2031_.spr_u00AE_;
                  sprozy.spr_u2031_.spr_u00B6_ |= 524288L;
               }

               sprozyxxxxxxxxxxxx = sprozy;
            }

            if ((sprozyxxxxxxxxxxxx.spr_u2031_.spr_u00B6_ & 4294967295L & 1048576L) != 0L) {
               i2 += 2;
            }

            long i3;
            for (long i4 = i3 = (sprozy.spr_u2031_.spr_u00B6_ & 4294967295L) >> 24; (i4 & 4294967295L) > 0L; i4 = i3 = (i3 & 4294967295L) >> 1) {
               if ((i3 & 4294967295L & 1L) != 0L) {
                  i2 += 2;
               }
            }

            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u203C_, sprozy);
         } catch (Exception exception) {
            spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception);
            this.spr_u2031_ = true;
            return;
         }
      }
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      System.arraycopy(this.spr_u201C_, 0, abyte, i, this.spr_u201C_.length);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4003;
   }

   public void spr_u2524__u2586_/* $VF was: spr┤▆ */(spragp spragp) {
      if (!this.spr_u2031_) {
         int i = 0;
         short a = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(this.spr_u201C_, i);
         int ax;
         int l2 = ax = 0;
         i += 2;

         while (l2 < a) {
            try {
               if (this.spr_u00A9_ >= sprszaa.spr_u00AE_.spr_u2540_/* $VF was: spr╀ */()) {
                  i += 2;
               }

               int j1 = i + 4;
               long axx = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(this.spr_u201C_, i);
               if ((axx & 4294967295L & 15L) != 0L) {
                  j1 += 2;
               }

               if ((axx & 4294967295L & 128L) != 0L) {
                  j1 += 2;
               }

               if ((axx & 4294967295L & 16L) != 0L) {
                  short axxx;
                  if (spragp.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(Integer.valueOf(axxx = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(this.spr_u201C_, j1)))) {
                     sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(this.spr_u201C_, j1, (Short)spragp.spr_u2447__u00A9_/* $VF was: spr⑇© */(Integer.valueOf(axxx)));
                  }

                  j1 += 2;
               }

               if ((axx & 4294967295L & 64L) != 0L) {
                  j1 += 2;
               }

               if ((axx & 4294967295L & 32L) != 0L) {
                  j1 += 4;
               }

               long j2local = 0L;
               label260: {
                  if (ax == 0 && this.spr_u00A9_ < sprszaa.spr_u00AE_.spr_u2540_/* $VF was: spr╀ */()) {
                     if ((axx & 4294967295L & 3840L) != 0L) {
                        j1 += 2;
                     }

                     if ((axx & 4294967295L & 4096L) != 0L) {
                        j1 += 2;
                     }

                     if ((axx & 4294967295L & 8192L) != 0L) {
                        j1 += 2;
                     }

                     if ((axx & 4294967295L & 16384L) != 0L) {
                        j1 += 2;
                     }

                     if ((axx & 4294967295L & 32768L) != 0L) {
                        j1 += 2;
                     }

                     if ((axx & 4294967295L & 65536L) != 0L) {
                        j1 += 2;
                     }

                     if ((axx & 4294967295L & 131072L) != 0L) {
                        j1 += 2;
                     }

                     if ((axx & 4294967295L & 2097152L) != 0L) {
                        short short5 = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(this.spr_u201C_, j1);
                        int l1;
                        l2 = l1 = 0;

                        for (j1 += 2; l2 < short5; j1 += 4) {
                           l2 = ++l1;
                        }
                     }

                     if ((axx & 4294967295L & 262144L) != 0L) {
                        j1 += 2;
                     }

                     if ((axx & 4294967295L & 524288L) != 0L) {
                        j1 += 2;
                     }

                     if ((axx & 4294967295L & 1048576L) != 0L) {
                        j2local = axx;
                        j1 += 2;
                        break label260;
                     }
                  } else {
                     if ((axx & 4294967295L & 2048L) != 0L) {
                        j1 += 2;
                     }

                     if ((axx & 4294967295L & 4096L) != 0L) {
                        j1 += 2;
                     }

                     if ((axx & 4294967295L & 8192L) != 0L) {
                        j1 += 2;
                     }

                     if ((axx & 4294967295L & 16384L) != 0L) {
                        j1 += 2;
                     }

                     if ((axx & 4294967295L & 32768L) != 0L) {
                        j1 += 2;
                     }

                     if ((axx & 4294967295L & 256L) != 0L) {
                        j1 += 2;
                     }

                     if ((axx & 4294967295L & 512L) != 0L) {
                        j1 += 2;
                     }

                     if ((axx & 4294967295L & 1024L) != 0L) {
                        j1 += 2;
                     }

                     if ((axx & 4294967295L & 65536L) != 0L) {
                        j1 += 2;
                     }

                     if ((axx & 4294967295L & 917504L) != 0L) {
                        j1 += 2;
                     }

                     if ((axx & 4294967295L & 1048576L) != 0L) {
                        short short4 = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(this.spr_u201C_, j1);
                        int axxx;
                        l2 = axxx = 0;

                        for (j1 += 2; l2 < short4; j1 += 4) {
                           l2 = ++axxx;
                        }
                     }

                     if ((axx & 4294967295L & 2097152L) != 0L) {
                        j1 += 2;
                     }
                  }

                  j2local = axx;
               }

               long k1;
               for (long k2 = k1 = (j2local & 4294967295L) >> 22; (k2 & 4294967295L) > 0L; k2 = k1 = (k1 & 4294967295L) >> 1) {
                  if ((k1 & 4294967295L & 1L) != 0L) {
                     j1 += 2;
                  }
               }

               i = j1 + 4;
               long axxx = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(this.spr_u201C_, j1);
               if ((axxx & 4294967295L & 65535L) != 0L) {
                  i += 2;
               }

               if ((axxx & 4294967295L & 65536L) != 0L) {
                  short axxxx;
                  if (spragp.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(Integer.valueOf(axxxx = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(this.spr_u201C_, i)))) {
                     sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(this.spr_u201C_, i, (Short)spragp.spr_u2447__u00A9_/* $VF was: spr⑇© */(Integer.valueOf(axxxx)));
                  }

                  i += 2;
               }

               if ((axxx & 4294967295L & 2097152L) != 0L) {
                  short short6;
                  if (spragp.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(Integer.valueOf(short6 = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(this.spr_u201C_, i)))) {
                     sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(this.spr_u201C_, i, (Short)spragp.spr_u2447__u00A9_/* $VF was: spr⑇© */(Integer.valueOf(short6)));
                  }

                  i += 2;
               }

               if ((axxx & 4294967295L & 4194304L) != 0L) {
                  short short7;
                  if (spragp.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(Integer.valueOf(short7 = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(this.spr_u201C_, i)))) {
                     sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(this.spr_u201C_, i, (Short)spragp.spr_u2447__u00A9_/* $VF was: spr⑇© */(Integer.valueOf(short7)));
                  }

                  i += 2;
               }

               if ((axxx & 4294967295L & 8388608L) != 0L) {
                  short short8;
                  if (spragp.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(Integer.valueOf(short8 = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(this.spr_u201C_, i)))) {
                     sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(this.spr_u201C_, i, (Short)spragp.spr_u2447__u00A9_/* $VF was: spr⑇© */(Integer.valueOf(short8)));
                  }

                  i += 2;
               }

               if ((axxx & 4294967295L & 131072L) != 0L) {
                  i += 2;
               }

               if ((axxx & 4294967295L & 262144L) != 0L) {
                  i += 4;
               }

               if ((axxx & 4294967295L & 524288L) != 0L) {
                  i += 2;
               }

               if ((axxx & 4294967295L & 1048576L) != 0L) {
                  i += 2;
               }

               for (long i2 = (axxx & 4294967295L) >> 24; (i2 & 4294967295L) > 0L; i2 = (i2 & 4294967295L) >> 1) {
                  if ((i2 & 4294967295L & 1L) != 0L) {
                     i += 2;
                  }
               }
            } catch (Exception exception) {
               spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception);
               return;
            }

            l2 = ++ax;
         }
      }
   }
}
