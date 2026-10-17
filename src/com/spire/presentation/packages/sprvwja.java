package com.spire.presentation.packages;

import com.spire.presentation.data.table.DataColumn;

public class sprvwja {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 2 ^ 5;
      int k1 = (3 ^ 5) << 4 ^ 1 << 1;
      int l1 = 4 << 4 ^ 3 << 2 ^ 1;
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

   public static Object spr_u25D1__u2449__uFEFF__u2014_/* $VF was: spr◑⑉﻿— */(sprvfia sprvfia) {
      sprvfia[] asprvfia = new sprvfia[0];
      boolean flag = true;
      spreiia spreiia = sprvfia.spr_u2159__u222E__uFEFF__u2014_/* $VF was: spr⅙∮﻿— */(asprvfia);
      spreiia.spr_u232E__u2242__uFEFF__u2014_/* $VF was: spr⌮≂﻿— */().setAccessible(true);
      Object[] aobject = new Object[0];
      flag = true;
      return spreiia.spr_u222F__u2242__uFEFF__u2014_/* $VF was: spr∯≂﻿— */(aobject);
   }

   public static Object spr_u2121__u2449__uFEFF__u2014_/* $VF was: spr℡⑉﻿— */(sprvfia sprvfia, Object... aobject) {
      sprvfia[] asprvfia1 = new sprvfia[aobject.length];
      boolean flag = true;
      sprvfia[] asprvfia = asprvfia1;

      int i;
      for (int j = i = 0; j < asprvfia.length; j = i) {
         int k = i;
         sprvfia sprvfiax = sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(aobject[i]);
         i++;
         asprvfia[k] = sprvfiax;
      }

      spreiia spreiia = sprvfia.spr_u2159__u222E__uFEFF__u2014_/* $VF was: spr⅙∮﻿— */(asprvfia);
      spreiia.spr_u232E__u2242__uFEFF__u2014_/* $VF was: spr⌮≂﻿— */().setAccessible(true);
      return spreiia.spr_u222F__u2242__uFEFF__u2014_/* $VF was: spr∯≂﻿— */(aobject);
   }

   public static Object spr_u246B__u2023__uFEFF__u2014_/* $VF was: spr⑫‣﻿— */(sprvfia sprvfia, boolean i) {
      int j = 4;
      j = 4 | (i ? 48 : 16);
      sprvfia[] asprvfia = sprvfia.spr_u203C_;
      sproiia[] asproiia = new sproiia[0];
      boolean flag1 = true;
      spreiia spreiia;
      if ((spreiia = sprvfia.spr_u2520__u2242__uFEFF__u2014_/* $VF was: spr┠≂﻿— */(j, null, asprvfia, asproiia)) == null) {
         throw new sprczia(
            DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "2\u0013\u001f\u001c\u001e\u0006Q\u0013\u0012\u0011\u0014\u0001\u0002R\u0005\u001dQ\u0011\u001e\u001c\u0002\u0006\u0003\u0007\u0012\u0006\u001e\u0000Q\u001d\u0003R\u0001\u0013\u0003\u0013\u001c\u0017\u0005\u0017\u0003\u001e\u0014\u0001\u0002R\u0012\u001d\u001f\u0001\u0005\u0000\u0004\u0011\u0005\u001d\u0003R\u001c\u001b\u0002\u0001\u0018\u001c\u0016x"
            )
         );
      }

      Object[] aobject = new Object[0];
      boolean flag = true;
      return spreiia.spr_u222F__u2242__uFEFF__u2014_/* $VF was: spr∯≂﻿— */(aobject);
   }

   public static Object spr_u25A9__u2449__uFEFF__u2014_/* $VF was: spr▩⑉﻿— */(sprvfia sprvfia, Object... aobject) {
      sprvfia[] asprvfia1 = new sprvfia[aobject.length];
      boolean flag = true;
      sprvfia[] asprvfia = asprvfia1;

      int i;
      for (int j = i = 0; j < asprvfia.length; j = i) {
         int k = i;
         sprvfia sprvfiax = spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(aobject[i].getClass());
         i++;
         asprvfia[k] = sprvfiax;
      }

      return sprvfia.spr_u2159__u222E__uFEFF__u2014_/* $VF was: spr⅙∮﻿— */(asprvfia).spr_u222F__u2242__uFEFF__u2014_/* $VF was: spr∯≂﻿— */(aobject);
   }
}
