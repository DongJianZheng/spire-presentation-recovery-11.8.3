package com.spire.presentation.packages;

@sprtea
public class sprjwn {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = (2 ^ 5) << 4;
      int k1 = (2 ^ 5) << 4;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 4;

      while (i1 >= 0) {
         int j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public static sprzsn spr_u2542__u250E_/* $VF was: spr╂┎ */(Object object) {
      sprszm info = sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object);
      sprkdo kind;
      if (info.spr_u2339_/* $VF was: spr⌹ */() >= 4 && info.spr_u2339_/* $VF was: spr⌹ */() <= 5) {
         kind = sprkdo.spr_u201C_;
      } else {
         if (info.spr_u2339_/* $VF was: spr⌹ */() != 2) {
            throw new IllegalArgumentException(sprucda.spr_u2156__u201C_/* $VF was: spr⅖“ */("朱矾皟敫捵终枟７旻泎匢酖仠低巩矾牓朷甮孋筥竻敫捵〙"));
         }

         kind = sprkdo.spr_u203C_;
      }

      return new sprzsn(kind, info);
   }

   public static sprzsn spr_u2555__u250E_/* $VF was: spr╕┎ */(Object object) {
      sprszm info = sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object);
      sprkdo kind;
      if (info.spr_u2339_/* $VF was: spr⌹ */() == 4) {
         kind = sprkdo.spr_u201C_;
      } else {
         if (info.spr_u2339_/* $VF was: spr⌹ */() != 2) {
            throw new IllegalArgumentException(spruym.spr_u2156__u201C_/* $VF was: spr⅖“ */("杜矊盲敟挘综柲Ｃ斖泺协酢亍佺嶄矊爾會畃孿匆竏ぴ"));
         }

         kind = sprkdo.spr_u203C_;
      }

      return new sprzsn(kind, info);
   }
}
