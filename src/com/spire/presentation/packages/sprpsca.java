package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Locale;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;

public final class sprpsca extends sproica {
   @Override
   public ImageReader createReaderInstance(Object object) {
      return new spratca(this);
   }

   public sprpsca() {
      super(new spreqca());
   }

   @Override
   public String getDescription(Locale locale) {
      return sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014.<&?$s\u00166#\u0003a\u0015(?$s\u0007<3> 'a{\u00166#\u0003hs\u00136 7$!");
   }

   @Override
   public boolean canDecodeInput(java.lang.Object arg0) throws java.io.IOException {
      boolean recoveredValue0 = (arg0 instanceof javax.imageio.stream.ImageInputStream);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         return ((0 & 1) != 0);
      } else {
         javax.imageio.stream.ImageInputStream recoveredValue1 = (javax.imageio.stream.ImageInputStream)(arg0);
         boolean recoveredValue2 = com.spire.presentation.packages.sprpsca.spr_u215C__u2157_((javax.imageio.stream.ImageInputStream)(recoveredValue1));
         if ((recoveredValue2 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   private static boolean spr_u215C__u2157_(javax.imageio.stream.ImageInputStream arg0) throws java.io.IOException {
      java.nio.ByteOrder recoveredValue0 = ((javax.imageio.stream.ImageInputStream)(arg0)).getByteOrder();
      java.nio.ByteOrder recoveredValue1 = recoveredValue0;
      ((javax.imageio.stream.ImageInputStream)(arg0)).mark();
      int recoveredValue10;
      tryExitrecoveredValue2: {
tryExitrecoveredValue3: {
try {
         java.nio.ByteOrder recoveredValue4 = java.nio.ByteOrder.LITTLE_ENDIAN;
         ((javax.imageio.stream.ImageInputStream)(arg0)).setByteOrder((java.nio.ByteOrder)(recoveredValue4));
         int recoveredValue5 = ((javax.imageio.stream.ImageInputStream)(arg0)).readInt();
         if (!(recoveredValue5 == 1179011410)) {
            int recoveredValue6 = 0;
            recoveredValue10 = (int)(recoveredValue6);
            break tryExitrecoveredValue2;
         }
         
         break tryExitrecoveredValue3;
      } catch (java.lang.Throwable recoveredValue9) {
         ((javax.imageio.stream.ImageInputStream)(arg0)).setByteOrder((java.nio.ByteOrder)(recoveredValue1));
         ((javax.imageio.stream.ImageInputStream)(arg0)).reset();
         throw recoveredValue9;
      }
      }
      int recoveredValue19;
      tryExitrecoveredValue11: {
tryExitrecoveredValue12: {
try {
         int recoveredValue13 = ((javax.imageio.stream.ImageInputStream)(arg0)).readInt();
         int recoveredValue14 = ((javax.imageio.stream.ImageInputStream)(arg0)).readInt();
         if (!(recoveredValue14 == 1346520407)) {
            int recoveredValue15 = 0;
            recoveredValue19 = (int)(recoveredValue15);
            break tryExitrecoveredValue11;
         }
         
         break tryExitrecoveredValue12;
      } catch (java.lang.Throwable recoveredValue18) {
         ((javax.imageio.stream.ImageInputStream)(arg0)).setByteOrder((java.nio.ByteOrder)(recoveredValue1));
         ((javax.imageio.stream.ImageInputStream)(arg0)).reset();
         throw recoveredValue18;
      }
      }
      int recoveredValue31;
      int recoveredValue32;
      int recoveredValue33;
      tryExitrecoveredValue20: {
tryExitrecoveredValue21: {
try {
         int recoveredValue22 = ((javax.imageio.stream.ImageInputStream)(arg0)).readInt();
         int recoveredValue23 = recoveredValue22;
         switch ((int)(recoveredValue22)) {
            case 540561494: case 1278758998: case 1480085590: {
            int recoveredValue24 = (int)(1);
            looprecoveredValue25: while (true) {
               if (0 != 0) {
                  int recoveredValue26 = (int)(recoveredValue24);
                  recoveredValue24 = recoveredValue26;
                  continue looprecoveredValue25;
               } else {
                  int recoveredValue27 = recoveredValue24;
                  recoveredValue31 = (int)(recoveredValue23);
recoveredValue32 = (int)(recoveredValue27);
                  break tryExitrecoveredValue20;
               }
            }
            }
            default: {
            recoveredValue33 = (int)(recoveredValue23);
            break tryExitrecoveredValue21;
            }
         }
      } catch (java.lang.Throwable recoveredValue30) {
         ((javax.imageio.stream.ImageInputStream)(arg0)).setByteOrder((java.nio.ByteOrder)(recoveredValue1));
         ((javax.imageio.stream.ImageInputStream)(arg0)).reset();
         throw recoveredValue30;
      }
      }
      int recoveredValue38;
      tryExitrecoveredValue34: {
try {
         int recoveredValue35 = 0;
         recoveredValue38 = (int)(recoveredValue35);
         break tryExitrecoveredValue34;
      } catch (java.lang.Throwable recoveredValue37) {
         ((javax.imageio.stream.ImageInputStream)(arg0)).setByteOrder((java.nio.ByteOrder)(recoveredValue1));
         ((javax.imageio.stream.ImageInputStream)(arg0)).reset();
         throw recoveredValue37;
      }
      }
      ((javax.imageio.stream.ImageInputStream)(arg0)).setByteOrder((java.nio.ByteOrder)(recoveredValue1));
      ((javax.imageio.stream.ImageInputStream)(arg0)).reset();
      return ((recoveredValue38 & 1) != 0);

      }
      ((javax.imageio.stream.ImageInputStream)(arg0)).setByteOrder((java.nio.ByteOrder)(recoveredValue1));
      ((javax.imageio.stream.ImageInputStream)(arg0)).reset();
      return ((recoveredValue32 & 1) != 0);


      }
      ((javax.imageio.stream.ImageInputStream)(arg0)).setByteOrder((java.nio.ByteOrder)(recoveredValue1));
      ((javax.imageio.stream.ImageInputStream)(arg0)).reset();
      return ((recoveredValue19 & 1) != 0);


      }
      ((javax.imageio.stream.ImageInputStream)(arg0)).setByteOrder((java.nio.ByteOrder)(recoveredValue1));
      ((javax.imageio.stream.ImageInputStream)(arg0)).reset();
      return ((recoveredValue10 & 1) != 0);

   }
}
