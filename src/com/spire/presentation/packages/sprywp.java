package com.spire.presentation.packages;

import com.spire.psmodel.ai.common.okio.Deflater;
import java.io.IOException;
import java.util.zip.CRC32;

public final class sprywp implements sprwda {
   private final sprhla spr_u2020_;
   private final Deflater spr_u2026_;
   private boolean spr_u203C_;
   private final sprivp spr_u201D_;
   private final CRC32 spr_u2031_ = new CRC32();

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void close() throws IOException {
      if (!this.spr_u203C_) {
         Throwable throwable = null;

         sprywp sprywp;
         label63: {
            label62: {
               label61: {
                  Throwable throwable6;
                  label60: {
                     label59: {
                        label58: {
                           label57: {
                              label56: {
                                 label55: {
                                    try {
                                       this.spr_u201D_.spr_u2593__u2536_/* $VF was: spr▓┶ */();
                                       this.spr_u00A9__u2535_/* $VF was: spr©┵ */();
                                    } catch (Throwable throwable5) {
                                       throwable = throwable5;

                                       try {
                                          sprywp = this;
                                          break label55;
                                       } catch (Throwable throwable4) {
                                          throwable6 = throwable4;
                                          if (throwable5 != null) {
                                             break label57;
                                          }
                                          break label56;
                                       }
                                    }

                                    sprywp = this;
                                 }

                                 try {
                                    sprywp.spr_u2026_.spr_u2502__u00AE_/* $VF was: spr│® */();
                                    break label58;
                                 } catch (Throwable throwable3) {
                                    throwable6 = throwable3;
                                    if (throwable != null) {
                                       break label57;
                                    }
                                 }
                              }

                              throwable = throwable6;
                           }

                           try {
                              sprywp = this;
                              break label59;
                           } catch (Throwable throwable2) {
                              throwable6 = throwable2;
                              if (throwable != null) {
                                 break label61;
                              }
                              break label60;
                           }
                        }

                        sprywp = this;
                     }

                     try {
                        sprywp.spr_u2020_.close();
                        break label62;
                     } catch (Throwable throwable1) {
                        throwable6 = throwable1;
                        if (throwable != null) {
                           break label61;
                        }
                     }
                  }

                  throwable = throwable6;
               }

               sprywp = this;
               break label63;
            }

            sprywp = this;
         }

         sprywp.spr_u203C_ = true;
         if (throwable != null) {
            sprdtp.spr_u2505__u252B_/* $VF was: spr┅┫ */(throwable);
         }
      }
   }

   @Override
   public void spr_u00A7__u2122_(com.spire.presentation.packages.sprhrp arg0, long arg1) throws java.io.IOException {
      int recoveredValue0 = (arg1 > 0L ? 1 : arg1 == 0L ? 0 : -1);
      if (!(recoveredValue0 >= 0)) {
         java.lang.IllegalArgumentException recoveredValue9 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprkfz.spr_u2156__u201C_((java.lang.String)((":R,N\u001bD-E,\u000bd\u000bh\u0011x"))))))))).append((long)(arg1))))).toString())));
         throw recoveredValue9;
      }
      int recoveredValue10 = (arg1 > 0L ? 1 : arg1 == 0L ? 0 : -1);
      if (!(recoveredValue10 != 0)) {
         return;
      }
      this.spr_u322F__u20E0__u2536_((com.spire.presentation.packages.sprhrp)(arg0), (long)(arg1));
      com.spire.presentation.packages.sprivp recoveredValue11 = ((com.spire.presentation.packages.sprywp)(this)).spr_u201D_;
      ((com.spire.presentation.packages.sprivp)(recoveredValue11)).spr_u00A7__u2122_((com.spire.presentation.packages.sprhrp)(arg0), (long)(arg1));
      return;
   }

   public sprywp(sprwda sprwda) {
      if (sprwda == null) {
         throw new IllegalArgumentException(sprizc.spr_u2156__u201C_/* $VF was: spr⅖“ */("owru<#!>rkpr"));
      }

      this.spr_u2026_ = new Deflater(-1, true);
      this.spr_u2020_ = sprvwp.spr_u2595__u252B_/* $VF was: spr▕┫ */(sprwda);
      this.spr_u201D_ = new sprivp(this.spr_u2020_, this.spr_u2026_);
      this.spr_u2120__u2506_/* $VF was: spr℠┆ */();
   }

   @Override
   public void flush() throws IOException {
      this.spr_u201D_.flush();
   }

   @Override
   public spratp spr_u2527__u00A9_/* $VF was: spr┧© */() {
      return this.spr_u2020_.spr_u2527__u00A9_/* $VF was: spr┧© */();
   }

   private void spr_u2120__u2506_() {
      com.spire.presentation.packages.sprhla recoveredValue0 = this.spr_u2020_;
      com.spire.presentation.packages.sprhrp recoveredValue1 = ((com.spire.presentation.packages.sprhla)(recoveredValue0)).spr_u2476__u00AC_();
      com.spire.presentation.packages.sprhrp recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprhrp recoveredValue3 = ((com.spire.presentation.packages.sprhrp)(recoveredValue1)).spr_u2022__u00AE_((int)(8075));
      com.spire.presentation.packages.sprhrp recoveredValue4 = ((com.spire.presentation.packages.sprhrp)(recoveredValue2)).spr_u2592__u00A9_((int)(8));
      com.spire.presentation.packages.sprhrp recoveredValue5 = ((com.spire.presentation.packages.sprhrp)(recoveredValue2)).spr_u2592__u00A9_((int)(0));
      com.spire.presentation.packages.sprhrp recoveredValue6 = ((com.spire.presentation.packages.sprhrp)(recoveredValue2)).spr_u2536__u00AE_((int)(0));
      com.spire.presentation.packages.sprhrp recoveredValue7 = ((com.spire.presentation.packages.sprhrp)(recoveredValue2)).spr_u2592__u00A9_((int)(0));
      com.spire.presentation.packages.sprhrp recoveredValue8 = ((com.spire.presentation.packages.sprhrp)(recoveredValue2)).spr_u2592__u00A9_((int)(0));
      return;
   }

   private void spr_u00A9__u2535_() throws java.io.IOException {
      com.spire.presentation.packages.sprhla recoveredValue0 = this.spr_u2020_;
      java.util.zip.CRC32 recoveredValue1 = this.spr_u2031_;
      long recoveredValue2 = ((java.util.zip.CRC32)(recoveredValue1)).getValue();
      int recoveredValue3 = (int)(recoveredValue2);
      com.spire.presentation.packages.sprhla recoveredValue4 = ((com.spire.presentation.packages.sprhla)(recoveredValue0)).spr_u2023__u00AE_((int)(recoveredValue3));
      com.spire.presentation.packages.sprhla recoveredValue5 = this.spr_u2020_;
      com.spire.psmodel.ai.common.okio.Deflater recoveredValue6 = this.spr_u2026_;
      int recoveredValue7 = ((com.spire.psmodel.ai.common.okio.Deflater)(recoveredValue6)).spr_u2521__u2504_();
      com.spire.presentation.packages.sprhla recoveredValue8 = ((com.spire.presentation.packages.sprhla)(recoveredValue5)).spr_u2023__u00AE_((int)(recoveredValue7));
      return;
   }

   private void spr_u322F__u20E0__u2536_(com.spire.presentation.packages.sprhrp arg0, long arg1) {
      com.spire.presentation.packages.sprdwp recoveredValue0 = ((com.spire.presentation.packages.sprhrp)(arg0)).spr_u201D_;
      com.spire.presentation.packages.sprdwp recoveredValue1 = recoveredValue0;
      long recoveredValue2 = (long)(arg1);
      com.spire.presentation.packages.sprdwp recoveredValue3 = (com.spire.presentation.packages.sprdwp)(recoveredValue1);
      long recoveredValue4 = (long)(arg1);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = (recoveredValue4 > 0L ? 1 : recoveredValue4 == 0L ? 0 : -1);
         if (recoveredValue6 <= 0) {
            return;
         } else {
            int recoveredValue7 = ((com.spire.presentation.packages.sprdwp)(recoveredValue3)).spr_u201C_;
            int recoveredValue8 = ((com.spire.presentation.packages.sprdwp)(recoveredValue3)).spr_u2020_;
            int recoveredValue9 = (recoveredValue7 - recoveredValue8);
            long recoveredValue10 = (long)(recoveredValue9);
            long recoveredValue11 = java.lang.Math.min((long)(recoveredValue2), (long)(recoveredValue10));
            int recoveredValue12 = (int)(recoveredValue11);
            int recoveredValue13 = recoveredValue12;
            java.util.zip.CRC32 recoveredValue14 = ((com.spire.presentation.packages.sprywp)(this)).spr_u2031_;
            byte[] recoveredValue15 = ((com.spire.presentation.packages.sprdwp)(recoveredValue3)).spr_u2026_;
            int recoveredValue16 = ((com.spire.presentation.packages.sprdwp)(recoveredValue3)).spr_u2020_;
            ((java.util.zip.CRC32)(recoveredValue14)).update((byte[])(recoveredValue15), (int)(recoveredValue16), (int)(recoveredValue13));
            long recoveredValue17 = (long)(recoveredValue13);
            long recoveredValue18 = (recoveredValue2 - recoveredValue17);
            long recoveredValue19 = recoveredValue18;
            com.spire.presentation.packages.sprdwp recoveredValue20 = ((com.spire.presentation.packages.sprdwp)(recoveredValue3)).spr_u2018_;
            com.spire.presentation.packages.sprdwp recoveredValue21 = recoveredValue20;
            long recoveredValue22 = (long)(recoveredValue19);
            com.spire.presentation.packages.sprdwp recoveredValue23 = (com.spire.presentation.packages.sprdwp)(recoveredValue21);
            long recoveredValue24 = (long)(recoveredValue19);
            recoveredValue2 = recoveredValue22;
            recoveredValue3 = recoveredValue23;
            recoveredValue4 = recoveredValue24;
            continue looprecoveredValue5;
         }
      }
   }
}
