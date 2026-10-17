package com.spire.presentation;

public class ShapeAlignmentEnum {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 3 << 2 ^ 1;
      int k1 = 1 << 3 ^ 3;
      int l1 = (3 ^ 5) << 3 ^ 3 ^ 5;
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

   public enum ShapeAlignment {
      AlignLeft,
   AlignCenter,
   AlignRight,
   AlignTop,
   AlignMiddle,
   AlignBottom,
   DistributeVertically,
   DistributeHorizontally;

      static {
         ShapeAlignmentEnum.ShapeAlignment[] ashapealignmentenum$shapealignment = new ShapeAlignmentEnum.ShapeAlignment[8];
         boolean flag = true;
         ashapealignmentenum$shapealignment[0] = AlignLeft;
         ashapealignmentenum$shapealignment[1] = AlignCenter;
         ashapealignmentenum$shapealignment[2] = AlignRight;
         ashapealignmentenum$shapealignment[3] = AlignTop;
         ashapealignmentenum$shapealignment[4] = AlignMiddle;
         ashapealignmentenum$shapealignment[5] = AlignBottom;
         ashapealignmentenum$shapealignment[6] = DistributeVertically;
         ashapealignmentenum$shapealignment[7] = DistributeHorizontally;
      }
   }

   public enum ShapeArrange {
      BringToFront,
   SendToBack,
   BringForward,
   SendBackward;

      static {
         ShapeAlignmentEnum.ShapeArrange[] ashapealignmentenum$shapearrange = new ShapeAlignmentEnum.ShapeArrange[4];
         boolean flag = true;
         ashapealignmentenum$shapearrange[0] = BringToFront;
         ashapealignmentenum$shapearrange[1] = SendToBack;
         ashapealignmentenum$shapearrange[2] = BringForward;
         ashapealignmentenum$shapearrange[3] = SendBackward;
      }
   }
}
