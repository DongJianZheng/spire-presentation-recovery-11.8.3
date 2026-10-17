package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

public class sprvqb {
   public static sprt spr_u06E9__u2022_/* $VF was: spr۩• */(sprmpb sprmpb, AlgorithmParameterSpec algorithmparameterspec, String s) {
      if (algorithmparameterspec != null && algorithmparameterspec instanceof PBEParameterSpec) {
         PBEParameterSpec pbeparameterspec = (PBEParameterSpec)algorithmparameterspec;
         sprxsb sprxsb = spr_u252F__u2030_/* $VF was: spr┯‰ */(sprmpb.spr_u2583_/* $VF was: spr▃ */(), sprmpb.spr_u2525_/* $VF was: spr┥ */());
         byte[] abyte = sprmpb.getEncoded();
         if (sprmpb.spr_u2440__u2022_/* $VF was: spr⑀• */()) {
            byte[] abyte1 = new byte[2];
            boolean flag = true;
            abyte = abyte1;
         }

         sprxsb.spr_u2508__u2031_/* $VF was: spr┈‱ */(abyte, pbeparameterspec.getSalt(), pbeparameterspec.getIterationCount());
         sprt sprt;
         String s1;
         if (sprmpb.spr_u215C__u2031_/* $VF was: spr⅜‱ */() != 0) {
            sprt = sprxsb.spr_u222F__u2030_/* $VF was: spr∯‰ */(sprmpb.spr_u251B__u2022_/* $VF was: spr┛• */(), sprmpb.spr_u215C__u2031_/* $VF was: spr⅜‱ */());
            s1 = s;
         } else {
            sprt = sprxsb.spr_u2122__u2031_/* $VF was: spr™‱ */(sprmpb.spr_u251B__u2022_/* $VF was: spr┛• */());
            s1 = s;
         }

         if (s1.startsWith("DES")) {
            if (sprt instanceof sprnjd) {
               sprtdd.spr_u2509__u2030_/* $VF was: spr┉‰ */(((sprnld)((sprnjd)sprt).spr_u25D1_/* $VF was: spr◑ */()).spr_u2447_/* $VF was: spr⑇ */());
            } else {
               sprnld sprnld;
               sprtdd.spr_u2509__u2030_/* $VF was: spr┉‰ */((sprnld = (sprnld)sprt).spr_u2447_/* $VF was: spr⑇ */());
            }
         }

         int i;
         for (int j = i = 0; j != abyte.length; j = i) {
            abyte[i++] = 0;
         }

         return sprt;
      } else {
         throw new IllegalArgumentException(sprljg.spr_u2156__u201C_/* $VF was: spr⅖“ */("r}Y|\u001cy\u001cH~]lyNyQ}H}N8OhY{\u001coUlT8]8lZy8W}E6"));
      }
   }

   public static sprt spr_u00A9__u2022_/* $VF was: spr©• */(PBEKeySpec pbekeyspec, int i, int j, int k) {
      sprxsb sprxsb = spr_u252F__u2030_/* $VF was: spr┯‰ */(i, j);
      byte[] abyte = spr_u203B__u2022_/* $VF was: spr※• */(i, pbekeyspec);
      sprxsb.spr_u2508__u2031_/* $VF was: spr┈‱ */(abyte, pbekeyspec.getSalt(), pbekeyspec.getIterationCount());
      sprt sprt = sprxsb.spr_u257D__u2030_/* $VF was: spr╽‰ */(k);

      int l;
      for (int i1 = l = 0; i1 != abyte.length; i1 = l) {
         abyte[l++] = 0;
      }

      return sprt;
   }

   public static sprt spr_u257E__u2031_/* $VF was: spr╾‱ */(PBEKeySpec pbekeyspec, int i, int j, int k, int l) {
      sprxsb sprxsb = spr_u252F__u2030_/* $VF was: spr┯‰ */(i, j);
      byte[] abyte = spr_u203B__u2022_/* $VF was: spr※• */(i, pbekeyspec);
      sprxsb.spr_u2508__u2031_/* $VF was: spr┈‱ */(abyte, pbekeyspec.getSalt(), pbekeyspec.getIterationCount());
      sprt sprt;
      if (l != 0) {
         sprt = sprxsb.spr_u222F__u2030_/* $VF was: spr∯‰ */(k, l);
      } else {
         sprt = sprxsb.spr_u2122__u2031_/* $VF was: spr™‱ */(k);
      }

      int i1;
      for (int j1 = i1 = 0; j1 != abyte.length; j1 = i1) {
         abyte[i1++] = 0;
      }

      return sprt;
   }

   public static sprt spr_u201D__u2022_/* $VF was: spr”• */(sprmpb sprmpb, AlgorithmParameterSpec algorithmparameterspec) {
      if (algorithmparameterspec != null && algorithmparameterspec instanceof PBEParameterSpec) {
         PBEParameterSpec pbeparameterspec = (PBEParameterSpec)algorithmparameterspec;
         sprxsb sprxsb = spr_u252F__u2030_/* $VF was: spr┯‰ */(sprmpb.spr_u2583_/* $VF was: spr▃ */(), sprmpb.spr_u2525_/* $VF was: spr┥ */());
         byte[] abyte = sprmpb.getEncoded();
         if (sprmpb.spr_u2440__u2022_/* $VF was: spr⑀• */()) {
            byte[] abyte1 = new byte[2];
            boolean flag = true;
            abyte = abyte1;
         }

         sprxsb.spr_u2508__u2031_/* $VF was: spr┈‱ */(abyte, pbeparameterspec.getSalt(), pbeparameterspec.getIterationCount());
         sprt sprt = sprxsb.spr_u257D__u2030_/* $VF was: spr╽‰ */(sprmpb.spr_u251B__u2022_/* $VF was: spr┛• */());

         int i;
         for (int j = i = 0; j != abyte.length; j = i) {
            abyte[i++] = 0;
         }

         return sprt;
      } else {
         throw new IllegalArgumentException(
            sprfvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("2H\u0019I\\L\\}>h,L\u000eL\u0011H\bH\u000e\r\u000f]\u0019N\\Z\u0015Y\u0014\r\u001d\r,o9\r\u0017H\u0005\u0003")
         );
      }
   }

   private static sprxsb spr_u252F__u2030_(int arg0, int arg1) {
      if (arg0 != 0 && arg0 != 4) {
         if (arg0 != 1 && arg0 != 5) {
            if (arg0 == 2) {
               switch (arg1) {
                  case 0:
                     return new sprbyca(new sprfmd());
                  case 1:
                     return new sprbyca(new sprlid());
                  case 2:
                     return new sprbyca(new sprand());
                  case 3:
                     return new sprbyca(new sprxgd());
                  case 4:
                     return new sprbyca(new sprtfd());
                  case 5:
                     return new sprbyca(new sprlgd());
                  case 6:
                     return new sprbyca(new sprzld());
                  default:
                     throw new IllegalStateException(sprfvo.spr_u2156__u201C_("X\u0012F\u0012B\u000bC\\I\u0015J\u0019^\b\r\u000fN\u0014H\u0011H\\K\u0013_\\}>h\\H\u0012N\u000eT\fY\u0015B\u0012\u0003"));
               }
            } else {
               return new sprcuca();
            }
         } else {
            switch (arg1) {
               case 0:
                  return new sprryca(new sprfmd());
               case 1:
                  return new sprryca(new sprlid());
               case 2:
                  return new sprryca(new sprand());
               case 3:
                  return new sprryca(new sprxgd());
               case 4:
                  return new sprryca(new sprtfd());
               case 5:
                  return new sprryca(new sprlgd());
               case 6:
                  return new sprryca(new sprzld());
               default:
                  throw new IllegalStateException(sprljg.spr_u2156__u201C_("mRsRwKv\u001c|U\u007fYkH8O{T}Q}\u001c~Sj\u001cH~]\u001cHw[o-o*\u001c}R{NaLlUwR6"));
            }
         }
      } else {
         switch (arg1) {
            case 0:
               return new sproeda(new sprfmd());
            case 1:
               return new sproeda(new sprlid());
            case 5:
               return new sproeda(new sprlgd());
            default:
               throw new IllegalStateException(sprfvo.spr_u2156__u201C_("}7n/\u0018\\^\u001fE\u0019@\u0019\rM\r\u0013C\u0010T\\^\t]\fB\u000eY\u000f\r1iN\u0001\\`8\u0018\\L\u0012I\\~4lM\u0003"));
         }
      }
   }


    private static  byte[] spr_u203B__u2022_(int arg0, PBEKeySpec arg1) {
        if (arg0 == 2) {
            byte[] byArray = sprxsb.spr_u2042__u2030_(arg1.getPassword());
            return byArray;
        }
        if (arg0 == 5 || arg0 == 4) {
            byte[] byArray = sprxsb.spr_uFEFF__u2014__u2031_(arg1.getPassword());
            return byArray;
        }
        byte[] byArray = sprxsb.spr_u2444__u2031_(arg1.getPassword());
        return byArray;
    }
}
