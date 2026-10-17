package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

public class sprjdi {
   public static sprbj spr_u257E__u2031_/* $VF was: spr╾‱ */(PBEKeySpec pbekeyspec, int i, int j, int k, int l) {
      sprkuh sprkuh = spr_u252F__u2030_/* $VF was: spr┯‰ */(i, j);
      byte[] abyte = spr_u203B__u2022_/* $VF was: spr※• */(i, pbekeyspec);
      sprkuh.spr_u2508__u2031_/* $VF was: spr┈‱ */(abyte, pbekeyspec.getSalt(), pbekeyspec.getIterationCount());
      sprbj sprbj;
      if (l != 0) {
         sprbj = sprkuh.spr_u222F__u2030_/* $VF was: spr∯‰ */(k, l);
      } else {
         sprbj = sprkuh.spr_u2122__u2031_/* $VF was: spr™‱ */(k);
      }

      int i1;
      for (int j1 = i1 = 0; j1 != abyte.length; j1 = i1) {
         abyte[i1++] = 0;
      }

      return sprbj;
   }

   public static sprbj spr_u233C__u233E_/* $VF was: spr⌼⌾ */(byte[] abyte, int i, int j, int k, int l, AlgorithmParameterSpec algorithmparameterspec, String s) throws InvalidAlgorithmParameterException {
      if (algorithmparameterspec != null && algorithmparameterspec instanceof PBEParameterSpec) {
         PBEParameterSpec pbeparameterspec = (PBEParameterSpec)algorithmparameterspec;
         sprkuh sprkuh = spr_u252F__u2030_/* $VF was: spr┯‰ */(i, j);
         byte[] abyte1 = abyte;
         sprkuh.spr_u2508__u2031_/* $VF was: spr┈‱ */(abyte1, pbeparameterspec.getSalt(), pbeparameterspec.getIterationCount());
         sprbj sprbj;
         String s1;
         if (l != 0) {
            sprbj = sprkuh.spr_u222F__u2030_/* $VF was: spr∯‰ */(k, l);
            s1 = s;
         } else {
            sprbj = sprkuh.spr_u2122__u2031_/* $VF was: spr™‱ */(k);
            s1 = s;
         }

         if (s1.startsWith("DES")) {
            if (sprbj instanceof sprkpk) {
               sprtpk sprtpk = (sprtpk)((sprkpk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
               sproal.spr_u2509__u2030_/* $VF was: spr┉‰ */(sprtpk.spr_u2447_/* $VF was: spr⑇ */());
               return sprbj;
            }

            sprtpk sprtpkx;
            sproal.spr_u2509__u2030_/* $VF was: spr┉‰ */((sprtpkx = (sprtpk)sprbj).spr_u2447_/* $VF was: spr⑇ */());
         }

         return sprbj;
      } else {
         throw new InvalidAlgorithmParameterException(sprbgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z<q=484\tv<D8f8y<`<fyg)q:4.}-|yuyD\u001bQy\u007f<mw"));
      }
   }

   public static sprbj spr_u21A1__u233E_/* $VF was: spr↡⌾ */(sprgbi sprgbi, AlgorithmParameterSpec algorithmparameterspec, String s) {
      if (algorithmparameterspec != null && algorithmparameterspec instanceof PBEParameterSpec) {
         PBEParameterSpec pbeparameterspec = (PBEParameterSpec)algorithmparameterspec;
         sprkuh sprkuh = spr_u252F__u2030_/* $VF was: spr┯‰ */(sprgbi.spr_u2583_/* $VF was: spr▃ */(), sprgbi.spr_u2525_/* $VF was: spr┥ */());
         byte[] abyte = sprgbi.getEncoded();
         if (sprgbi.spr_u2440__u2022_/* $VF was: spr⑀• */()) {
            byte[] abyte1 = new byte[2];
            boolean flag = true;
            abyte = abyte1;
         }

         sprkuh.spr_u2508__u2031_/* $VF was: spr┈‱ */(abyte, pbeparameterspec.getSalt(), pbeparameterspec.getIterationCount());
         sprbj sprbj;
         String s1;
         if (sprgbi.spr_u215C__u2031_/* $VF was: spr⅜‱ */() != 0) {
            sprbj = sprkuh.spr_u222F__u2030_/* $VF was: spr∯‰ */(sprgbi.spr_u251B__u2022_/* $VF was: spr┛• */(), sprgbi.spr_u215C__u2031_/* $VF was: spr⅜‱ */());
            s1 = s;
         } else {
            sprbj = sprkuh.spr_u2122__u2031_/* $VF was: spr™‱ */(sprgbi.spr_u251B__u2022_/* $VF was: spr┛• */());
            s1 = s;
         }

         if (s1.startsWith("DES")) {
            if (sprbj instanceof sprkpk) {
               sprtpk sprtpk = (sprtpk)((sprkpk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
               sproal.spr_u2509__u2030_/* $VF was: spr┉‰ */(sprtpk.spr_u2447_/* $VF was: spr⑇ */());
               return sprbj;
            }

            sprtpk sprtpkx;
            sproal.spr_u2509__u2030_/* $VF was: spr┉‰ */((sprtpkx = (sprtpk)sprbj).spr_u2447_/* $VF was: spr⑇ */());
         }

         return sprbj;
      } else {
         throw new IllegalArgumentException(sprhep.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\fi\r,\b,9n\f\\\b~\ba\fx\f~I\u007f\u0019i\n,\u001ee\u001ddImI\\+IIg\fuG"));
      }
   }

   public static sprbj spr_u00A9__u2022_/* $VF was: spr©• */(PBEKeySpec pbekeyspec, int i, int j, int k) {
      sprkuh sprkuh = spr_u252F__u2030_/* $VF was: spr┯‰ */(i, j);
      byte[] abyte = spr_u203B__u2022_/* $VF was: spr※• */(i, pbekeyspec);
      sprkuh.spr_u2508__u2031_/* $VF was: spr┈‱ */(abyte, pbekeyspec.getSalt(), pbekeyspec.getIterationCount());
      sprbj sprbj = sprkuh.spr_u257D__u2030_/* $VF was: spr╽‰ */(k);

      int l;
      for (int i1 = l = 0; i1 != abyte.length; i1 = l) {
         abyte[l++] = 0;
      }

      return sprbj;
   }

   public static sprbj spr_u2339__u233E_/* $VF was: spr⌹⌾ */(SecretKey secretkey, int i, int j, int k, PBEParameterSpec pbeparameterspec) {
      sprkuh sprkuh = spr_u252F__u2030_/* $VF was: spr┯‰ */(i, j);
      byte[] abyte = secretkey.getEncoded();
      sprkuh.spr_u2508__u2031_/* $VF was: spr┈‱ */(secretkey.getEncoded(), pbeparameterspec.getSalt(), pbeparameterspec.getIterationCount());
      sprbj sprbj = sprkuh.spr_u257D__u2030_/* $VF was: spr╽‰ */(k);

      int l;
      for (int i1 = l = 0; i1 != abyte.length; i1 = l) {
         abyte[l++] = 0;
      }

      return sprbj;
   }

   public static sprbj spr_u322E__u20DE__u233E_/* $VF was: spr㈮⃞⌾ */(sprgbi sprgbi, AlgorithmParameterSpec algorithmparameterspec) {
      if (algorithmparameterspec != null && algorithmparameterspec instanceof PBEParameterSpec) {
         PBEParameterSpec pbeparameterspec = (PBEParameterSpec)algorithmparameterspec;
         sprkuh sprkuh = spr_u252F__u2030_/* $VF was: spr┯‰ */(sprgbi.spr_u2583_/* $VF was: spr▃ */(), sprgbi.spr_u2525_/* $VF was: spr┥ */());
         byte[] abyte = sprgbi.getEncoded();
         sprkuh.spr_u2508__u2031_/* $VF was: spr┈‱ */(abyte, pbeparameterspec.getSalt(), pbeparameterspec.getIterationCount());
         return sprkuh.spr_u257D__u2030_/* $VF was: spr╽‰ */(sprgbi.spr_u251B__u2022_/* $VF was: spr┛• */());
      } else {
         throw new IllegalArgumentException(sprhep.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\fi\r,\b,9n\f\\\b~\ba\fx\f~I\u007f\u0019i\n,\u001ee\u001ddImI\\+IIg\fuG"));
      }
   }

   private static sprkuh spr_u252F__u2030_(int arg0, int arg1) {
      if (arg0 != 0 && arg0 != 4) {
         if (arg0 != 1 && arg0 != 5) {
            if (arg0 == 2) {
               switch (arg1) {
                  case 0:
                     return new sprbvk(sprkkk.spr_u2530__u2446_());
                  case 1:
                     return new sprbvk(sprkkk.spr_u21C6__u2446_());
                  case 2:
                     return new sprbvk(new sprhfl(spriil.spr_u00B6_));
                  case 3:
                     return new sprbvk(new sprtfl(spriil.spr_u00B6_));
                  case 4:
                     return new sprbvk(sprkkk.spr_u2544__u2444_());
                  case 5:
                     return new sprbvk(new sprpbl(spriil.spr_u00B6_));
                  case 6:
                     return new sprbvk(new sprcil(spriil.spr_u00B6_));
                  case 7:
                     return new sprbvk(sprkkk.spr_u250F__u2444_());
                  case 8:
                     return new sprbvk(sprkkk.spr_u252F__u2446_());
                  case 9:
                     return new sprbvk(sprkkk.spr_u252F__u2444_());
                  default:
                     throw new IllegalStateException(sprbgaa.spr_u2156__u201C_(",z2z6c74=}>q*`yg:|<y<4?{+4\tV\u001c4<z:f d-}6zw"));
               }
            } else {
               return new sprrqk();
            }
         } else {
            switch (arg1) {
               case 0:
                  return new sprnrk(sprkkk.spr_u2530__u2446_());
               case 1:
                  return new sprnrk(sprkkk.spr_u21C6__u2446_());
               case 2:
                  return new sprnrk(new sprhfl(spriil.spr_u00B6_));
               case 3:
                  return new sprnrk(new sprtfl(spriil.spr_u00B6_));
               case 4:
                  return new sprnrk(sprkkk.spr_u2544__u2444_());
               case 5:
                  return new sprnrk(new sprpbl(spriil.spr_u00B6_));
               case 6:
                  return new sprnrk(new sprcil(spriil.spr_u00B6_));
               case 7:
                  return new sprnrk(sprkkk.spr_u250F__u2444_());
               case 8:
                  return new sprnrk(sprkkk.spr_u252F__u2446_());
               case 9:
                  return new sprnrk(sprkkk.spr_u252F__u2444_());
               case 10:
                  return new sprnrk(sprkkk.spr_u2589__u2444_());
               case 11:
                  return new sprnrk(sprkkk.spr_u233A__u2446_());
               case 12:
                  return new sprnrk(sprkkk.spr_u2536__u2446_());
               case 13:
                  return new sprnrk(sprkkk.spr_u251B__u2444_());
               case 14:
                  return new sprnrk(new sprkll(spriil.spr_u00B6_));
               default:
                  throw new IllegalStateException(sprhep.spr_u2156__u201C_("\u001cb\u0002b\u0006{\u0007,\re\u000ei\u001axI\u007f\nd\fa\f,\u000fc\u001b,9N,,9G*_\\_[,\fb\n~\u0010|\u001de\u0006bG"));
            }
         }
      } else {
         switch (arg1) {
            case 0:
               return new sprvqk(sprkkk.spr_u222B__u2446_());
            case 1:
               return new sprvqk(sprkkk.spr_u2500__u2446_());
            case 5:
               return new sprvqk(new sprpbl());
            default:
               throw new IllegalStateException(sprbgaa.spr_u2156__u201C_("\t_\u001aGl4*w1q4qy%y{7x 4*a)d6f-gyY\u001d&u4\u0014Pl48z=4\n\\\u0018%w"));
         }
      }
   }


    private static  byte[] spr_u203B__u2022_(int arg0, PBEKeySpec arg1) {
        if (arg0 == 2) {
            byte[] byArray = sprkuh.spr_u2042__u2030_(arg1.getPassword());
            return byArray;
        }
        if (arg0 == 5 || arg0 == 4) {
            byte[] byArray = sprkuh.spr_uFEFF__u2014__u2031_(arg1.getPassword());
            return byArray;
        }
        byte[] byArray = sprkuh.spr_u2444__u2031_(arg1.getPassword());
        return byArray;
    }
}
