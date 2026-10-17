package com.spire.presentation.packages;

public class sprkjda extends sprhjda {
   @Override
   public boolean spr_u250D__u215C_/* $VF was: spr┍⅜ */(byte[] abyte, int i, byte j, boolean[] aboolean, sprxbda[] asprxbda) {
      boolean flag = false;
      aboolean[0] = false;
      switch (i) {
         case 0:

            if (j == 27) {
               flag = true;
               return true;
            }
            break;
         case 1:
            if (abyte[0] == 27 && (j == 36 || j == 40 || j == 38)) {
               flag = true;
               return true;
            }
            break;
         case 2:
            if (abyte[0] != 27) {
               break;
            }

            if (abyte[1] == 36) {
               if (j == 64 || j == 66 || j == 40) {
                  flag = true;
                  if (j != 40) {
                     aboolean[0] = true;
                     asprxbda[0] = sprxbda.spr_u2031_;
                     return flag;
                  }
               }
            } else if (abyte[1] == 40) {
               if (j != 66 && j != 72 && j != 73 && j != 74) {
                  break;
               }

               flag = true;
               aboolean[0] = true;
               if (j == 73) {
                  asprxbda[0] = sprxbda.spr_u203C_;
                  return flag;
               }

               asprxbda[0] = sprxbda.spr_u2026_;
               return flag;
            } else if (abyte[1] == 38 && j == 64) {
               flag = true;
               aboolean[0] = true;
               asprxbda[0] = sprxbda.spr_u2026_;
               return true;
            }
            break;
         case 3:
            if (abyte[0] == 27 && abyte[1] == 36 && abyte[2] == 40 && j == 68) {
               flag = true;
               aboolean[0] = true;
               asprxbda[0] = sprxbda.spr_u2031_;
            }
      }

      return flag;
   }
}
