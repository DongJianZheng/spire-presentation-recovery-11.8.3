package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdhea;
import com.spire.presentation.packages.sprhyz;
import com.spire.presentation.packages.sprsrp;
import com.spire.presentation.packages.sprtjea;
import com.spire.presentation.packages.sprulea;
import java.awt.Point;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferInt;
import java.awt.image.PixelInterleavedSampleModel;
import java.awt.image.SampleModel;
import java.awt.image.SinglePixelPackedSampleModel;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;

public final class sprhjea {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 5 << 1;
      int k1 = 4 << 4 ^ 1;
      int l1 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static WritableRaster spr_u2020__u2121_/* $VF was: spr†℡ */(WritableRaster writableraster) {
      return (WritableRaster)spr_u2506__u2121_/* $VF was: spr┆℡ */(writableraster);
   }

   public static Raster spr_u2021__u2120_/* $VF was: spr‡℠ */(Raster raster) {
      return spr_u2506__u2121_/* $VF was: spr┆℡ */(raster);
   }

   private static /* synthetic */ Raster spr_u2506__u2121_(Raster arg0) {
        switch (arg0.getTransferType()) {
            case 0: {
                return arg0;
            }
            case 3: {
                SampleModel sampleModel = arg0.getSampleModel();
                if (!(sampleModel instanceof SinglePixelPackedSampleModel)) {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = sampleModel.getClass().getSimpleName();
                    throw new IllegalArgumentException(String.format(sprhyz.spr_u2156__u201C_((String)"W!t1l6`7%\u0017l*b(`\u0014l<`(U%f/` V%h4i!H+a!ih%avdk+qdv1u4j6q!a"), objectArray));
                }
                DataBufferInt dataBufferInt = (DataBufferInt)arg0.getDataBuffer();
                Raster raster = arg0;
                int n = raster.getWidth();
                int n2 = raster.getHeight();
                int n3 = dataBufferInt.getSize();
                int n4 = n;
                return new sprulea((SampleModel)new PixelInterleavedSampleModel(0, n4, n2, 4, n4 * 4, sprhjea.spr_u2026__u2121_((SinglePixelPackedSampleModel)sampleModel)), (DataBuffer)new sprtjea(0, n3 * 4, dataBufferInt), new Point());
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = arg0.getTransferType();
        throw new IllegalArgumentException(String.format(sprsrp.spr_u2156__u201C_((String)"\u0004M%X3^vX/\\3\fsHvB9Xv_#\\&C$X3H"), objectArray));
    }

   private static int[] spr_u2026__u2121_(java.awt.image.SinglePixelPackedSampleModel arg0) {
      java.lang.String recoveredValue0 = "v%h4i!H+a!i";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprhyz.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      java.lang.Object recoveredValue2 = com.spire.presentation.packages.sprdhea.spr_u2042__u2121_((java.lang.Object)(arg0), (java.lang.String)(recoveredValue1));
      int[] recoveredValue3 = ((java.awt.image.SinglePixelPackedSampleModel)(arg0)).getBitMasks();
      int[] recoveredValue4 = recoveredValue3;
      int recoveredValue5 = recoveredValue4.length;
      int[] recoveredValue6 = new int[recoveredValue5];
      int[] recoveredValue7 = recoveredValue6;
      int recoveredValue8 = 0;
      int recoveredValue9 = (int)(recoveredValue8);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         int recoveredValue12 = recoveredValue4.length;
         if (recoveredValue10 >= recoveredValue12) {
            return (int[])(recoveredValue7);
         } else {
            int recoveredValue13 = recoveredValue4[recoveredValue9];
            int recoveredValue14 = recoveredValue13;
            int recoveredValue15 = 0;
            if (recoveredValue14 == 0) {
               int recoveredValue16 = recoveredValue9 + (1);
               recoveredValue7[recoveredValue9] = recoveredValue15;
               int recoveredValue17 = (int)(recoveredValue16);
               int recoveredValue18 = (int)(recoveredValue16);
               recoveredValue9 = recoveredValue17;
               recoveredValue10 = recoveredValue18;
               continue looprecoveredValue11;
            } else {
               int recoveredValue19 = (int)(recoveredValue14);
               int recoveredValue20 = (int)(recoveredValue15);
               int recoveredValue21 = (int)(recoveredValue14);
               looprecoveredValue22: while (true) {
                  int recoveredValue23 = (recoveredValue21 & 255);
                  if (recoveredValue23 != 0) {
                     int recoveredValue24 = recoveredValue9 + (1);
                     recoveredValue7[recoveredValue9] = recoveredValue20;
                     int recoveredValue25 = (int)(recoveredValue24);
                     int recoveredValue26 = (int)(recoveredValue24);
                     recoveredValue9 = recoveredValue25;
                     recoveredValue10 = recoveredValue26;
                     continue looprecoveredValue11;
                  } else {
                     int recoveredValue27 = recoveredValue20 + (1);
                     int recoveredValue28 = (recoveredValue19 >>> 8);
                     int recoveredValue29 = recoveredValue28;
                     int recoveredValue30 = (int)(recoveredValue29);
                     int recoveredValue31 = (int)(recoveredValue27);
                     int recoveredValue32 = (int)(recoveredValue29);
                     recoveredValue19 = recoveredValue30;
                     recoveredValue20 = recoveredValue31;
                     recoveredValue21 = recoveredValue32;
                     continue looprecoveredValue22;
                  }
               }
            }
         }
      }
   }
}
