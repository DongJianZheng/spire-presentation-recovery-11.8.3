package com.spire.presentation.packages;

public class sprjvf {
   public short spr_u201D__u2243_/* $VF was: spr”≃ */(short[][] ashort, short[] ashort1) throws RuntimeException {
      if (ashort.length == ashort[0].length && ashort[0].length == ashort1.length) {
         short short1 = 0;
         short[] ashort3 = new short[ashort.length];
         short short3 = 1;
         short[] ashort2 = ashort3;
         short short2 = 0;

         int i;
         for (int k = i = 0; k < ashort.length; k = i) {
            int j;
            for (int l = j = 0; l < ashort1.length; l = j) {
               short1 = sprszf.spr_u2545__u2046_/* $VF was: spr╅⁆ */(ashort[i][j], ashort1[j]);
               short3 = sprszf.spr_u2585__u2046_/* $VF was: spr▅⁆ */(ashort2[i], short1);
               j++;
               ashort2[i] = short3;
            }

            short1 = sprszf.spr_u2545__u2046_/* $VF was: spr╅⁆ */(ashort2[i], ashort1[i]);
            i++;
            short2 = sprszf.spr_u2585__u2046_/* $VF was: spr▅⁆ */(short2, short1);
         }

         return short2;
      } else {
         throw new RuntimeException(
            sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */("5P\u0014Q\u0011U\u0014L\u001bD\fL\u0017KXL\u000b\u0005\u0016J\f\u0005\bJ\u000bV\u0011G\u0014@Y")
         );
      }
   }

   public short[] spr_u2514__u2046_/* $VF was: spr└⁆ */(short[] ashort, short[] ashort1) {
      if (ashort.length != ashort1.length) {
         throw new RuntimeException(
            new StringBuilder()
               .insert(0, sprxrq.spr_u2156__u201C_/* $VF was: spr⅖“ */("v*S'C'X \u0017'DnY!CnG!D=^,[+\u0016nA+T:X<\u0006`[+Y)C&\rn"))
               .append(ashort.length)
               .append(sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */("XS\u001dF\fJ\n\u0017VI\u001dK\u001fQ\u0010\u001fX"))
               .append(ashort1.length)
               .toString()
         );
      }

      short[] ashort3 = new short[ashort.length];
      short short1 = 1;
      short[] ashort2 = ashort3;

      int i;
      for (int j = i = 0; j < ashort2.length; j = i) {
         short1 = ashort[i];
         int k = i;
         short1 = sprszf.spr_u2585__u2046_/* $VF was: spr▅⁆ */(short1, ashort1[i]);
         i++;
         ashort2[k] = short1;
      }

      return ashort2;
   }

   public short[][] spr_u3028__u2242_/* $VF was: spr〨≂ */(short[][] ashort) {
      if (ashort.length != ashort[0].length) {
         throw new RuntimeException(sprxrq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fS*^:^!Yn^=\u0017 X:\u0017>X=D'U\"Ro"));
      } else {
         return this.spr_u252D__u2242_/* $VF was: spr┭≂ */(ashort, this.spr_u2517__u2243_/* $VF was: spr┗≃ */(ashort));
      }
   }

   public short[] spr_u251E__u2046_/* $VF was: spr┞⁆ */(short[][] ashort, short[] ashort1) throws RuntimeException {
      if (ashort[0].length != ashort1.length) {
         throw new RuntimeException(
            sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */("5P\u0014Q\u0011U\u0014L\u001bD\fL\u0017KXL\u000b\u0005\u0016J\f\u0005\bJ\u000bV\u0011G\u0014@Y")
         );
      }

      short short1 = 0;
      short[] ashort3 = new short[ashort.length];
      short short2 = 1;
      short[] ashort2 = ashort3;

      int i;
      int j;
      for (int k = i = 0; k < ashort.length; k = ++i) {
         for (int l = j = 0; l < ashort1.length; l = j) {
            short1 = sprszf.spr_u2545__u2046_/* $VF was: spr╅⁆ */(ashort[i][j], ashort1[j]);
            short2 = sprszf.spr_u2585__u2046_/* $VF was: spr▅⁆ */(ashort2[i], short1);
            j++;
            ashort2[i] = short2;
         }
      }

      return ashort2;
   }

   public short[][] spr_u2516__u2242_/* $VF was: spr┖≂ */(short[][] ashort) {
      if (ashort.length != ashort[0].length) {
         throw new RuntimeException(sprxrq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rX#G;C/C'X \u0017:XnB>G+EnC<^/Y)B\"V<\u0017#V:E'On^=\u0017 X:\u0017>X=D'U\"Ro"));
      }

      short[][] ashort1 = new short[ashort.length][ashort.length];

      int i;
      for (int l = i = 0; l < ashort.length; l = ++i) {
         ashort1[i][i] = ashort[i][i];

         int j;
         for (int k = j = i + 1; k < ashort[0].length; k = j) {
            short[] ashort2 = ashort1[i];
            short short1 = ashort[i][j];
            int i1 = j;
            short1 = sprszf.spr_u2585__u2046_/* $VF was: spr▅⁆ */(short1, ashort[j][i]);
            j++;
            ashort2[i1] = short1;
         }
      }

      return ashort1;
   }

   public short[] spr_u201D__u2046_/* $VF was: spr”⁆ */(short i, short[] ashort) {
      short[] ashort2 = new short[ashort.length];
      short short1 = 1;
      short[] ashort1 = ashort2;

      int j;
      for (int k = j = 0; k < ashort1.length; k = j) {
         int l = j;
         short1 = sprszf.spr_u2545__u2046_/* $VF was: spr╅⁆ */((short)i, ashort[j]);
         j++;
         ashort1[l] = short1;
      }

      return ashort1;
   }

   public short[] spr_u2578__u2046_/* $VF was: spr╸⁆ */(short[][] ashort, short[] ashort1) {
      if (ashort.length != ashort1.length) {
         return null;
      }

      try {
         short[][] ashort2 = new short[ashort.length][ashort.length + 1];
         short[] ashort4 = new short[ashort.length];
         short short1 = 1;
         short[] ashort3 = ashort4;

         int i;
         for (int j = i = 0; j < ashort.length; j = i) {
            System.arraycopy(ashort[i], 0, ashort2[i], 0, ashort[0].length);
            ashort4 = ashort2[i];
            int i1 = ashort1.length;
            short1 = sprszf.spr_u2585__u2046_/* $VF was: spr▅⁆ */(ashort1[i], ashort2[i][ashort1.length]);
            i++;
            ashort4[i1] = short1;
         }

         this.spr_u2518__u2242_/* $VF was: spr┘≂ */(ashort2);

         for (int k = i = 0; k < ashort2.length; k = i) {
            int l = i;
            short1 = ashort2[i][ashort1.length];
            i++;
            ashort3[l] = short1;
         }

         return ashort3;
      } catch (RuntimeException runtimeexception) {
         return null;
      }
   }

   public short[][] spr_u201D__u2042_/* $VF was: spr”⁂ */(short[][] ashort) {
      if (ashort.length != ashort[0].length) {
         throw new RuntimeException(
            sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "q\u0010@XH\u0019Q\nL\u0000\u0005\u0011VXK\u0017QXL\u0016S\u001dW\fL\u001aI\u001d\u000bXu\u0014@\u0019V\u001d\u0005\u001bM\u0017J\u000b@XD\u0016J\fM\u001dWXJ\u0016@Y"
            )
         );
      }

      try {
         short[][] ashort2 = new short[ashort.length][2 * ashort.length];

         int i;
         for (int i2 = i = 0; i2 < ashort.length; i2 = i) {
            System.arraycopy(ashort[i], 0, ashort2[i], 0, ashort.length);

            int j;
            for (int l = j = ashort.length; l < 2 * ashort.length; l = j) {
               ashort2[i][j++] = 0;
            }

            short[] ashort3 = ashort2[i];
            int k1 = i + ashort2.length;
            i++;
            ashort3[k1] = 1;
         }

         this.spr_u2518__u2242_/* $VF was: spr┘≂ */(ashort2);
         short[][] ashort1 = new short[ashort2.length][ashort2.length];

         int k;
         for (int i1 = i = 0; i1 < ashort2.length; i1 = ++i) {
            for (int j1 = k = ashort2.length; j1 < 2 * ashort2.length; j1 = k) {
               short[] ashort4 = ashort1[i];
               int l1 = k - ashort2.length;
               short short1 = ashort2[i][k];
               k++;
               ashort4[l1] = short1;
            }
         }

         return ashort1;
      } catch (RuntimeException runtimeexception) {
         return (short[][])null;
      }
   }

   public short[][] spr_u250F__u2046_/* $VF was: spr┏⁆ */(short[][] ashort, short[][] ashort1) throws RuntimeException {
      if (ashort[0].length != ashort1.length) {
         throw new RuntimeException(sprxrq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003B\"C'G\"^-V:^!Yn^=\u0017 X:\u0017>X=D'U\"Ro"));
      }

      short short1 = 0;
      short[][] ashort2 = new short[ashort.length][ashort1[0].length];

      int i;
      int j;
      for (int j1 = i = 0; j1 < ashort.length; j1 = ++i) {
         int k;
         for (int l = j = 0; l < ashort1.length; l = ++j) {
            for (int i1 = k = 0; i1 < ashort1[0].length; i1 = k) {
               short1 = sprszf.spr_u2545__u2046_/* $VF was: spr╅⁆ */(ashort[i][j], ashort1[j][k]);
               short[] ashort3 = ashort2[i];
               short[] ashort4 = ashort2[i];
               int k1 = k;
               short short2 = sprszf.spr_u2585__u2046_/* $VF was: spr▅⁆ */(ashort4[k], short1);
               k++;
               ashort3[k1] = short2;
            }
         }
      }

      return ashort2;
   }

   public short[][] spr_u2243__u2042_/* $VF was: spr≃⁂ */(short[] ashort, short[] ashort1) {
      if (ashort.length != ashort1.length) {
         throw new RuntimeException(
            sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */("5P\u0014Q\u0011U\u0014L\u001bD\fL\u0017KXL\u000b\u0005\u0016J\f\u0005\bJ\u000bV\u0011G\u0014@Y")
         );
      }

      short[][] ashort2 = new short[ashort.length][ashort1.length];

      int i;
      int j;
      for (int l = i = 0; l < ashort.length; l = ++i) {
         for (int k = j = 0; k < ashort1.length; k = j) {
            short[] ashort3 = ashort2[i];
            short short1 = ashort[i];
            int i1 = j;
            short1 = sprszf.spr_u2545__u2046_/* $VF was: spr╅⁆ */(short1, ashort1[j]);
            j++;
            ashort3[i1] = short1;
         }
      }

      return ashort2;
   }

   public short[][] spr_u2517__u2243_/* $VF was: spr┗≃ */(short[][] ashort) {
      short[][] ashort1 = new short[ashort[0].length][ashort.length];

      int i;
      int j;
      for (int l = i = 0; l < ashort.length; l = ++i) {
         for (int k = j = 0; k < ashort[0].length; k = j) {
            short[] ashort2 = ashort1[j];
            short short1 = ashort[i][j];
            j++;
            ashort2[i] = short1;
         }
      }

      return ashort1;
   }

   public short[][][] spr_u2514__u2242_/* $VF was: spr└≂ */(short[][] ashort, short[][][] ashort1, short[][][] ashort2) {
      if (ashort1[0].length == ashort2[0].length
         && ashort1[0][0].length == ashort2[0][0].length
         && ashort1.length == ashort[0].length
         && ashort2.length == ashort.length) {
         short[][][] ashort3 = new short[ashort2.length][ashort2[0].length][ashort2[0][0].length];

         int i;
         int j;
         for (int l1 = i = 0; l1 < ashort1[0].length; l1 = ++i) {
            int k;
            for (int i1 = j = 0; i1 < ashort1[0][0].length; i1 = ++j) {
               for (int j1 = k = 0; j1 < ashort.length; j1 = k) {
                  int l;
                  for (int k1 = l = 0; k1 < ashort[0].length; k1 = l) {
                     short short1 = sprszf.spr_u2545__u2046_/* $VF was: spr╅⁆ */(ashort[k][l], ashort1[l][i][j]);
                     short[] ashort4 = ashort3[k][i];
                     short short3 = sprszf.spr_u2585__u2046_/* $VF was: spr▅⁆ */(ashort3[k][i][j], short1);
                     l++;
                     ashort4[j] = short3;
                  }

                  short[] ashort5 = ashort3[k][i];
                  short short2 = sprszf.spr_u2585__u2046_/* $VF was: spr▅⁆ */(ashort2[k][i][j], ashort3[k][i][j]);
                  k++;
                  ashort5[j] = short2;
               }
            }
         }

         return ashort3;
      } else {
         throw new RuntimeException(sprxrq.spr_u2156__u201C_/* $VF was: spr⅖“ */("z;[:^>['T/C'X \u0017 X:\u0017>X=D'U\"Ro"));
      }
   }

   public short[][] spr_u3028__u2020_/* $VF was: spr〨† */(short i, short[][] ashort) {
      short[][] ashort1 = new short[ashort.length][ashort[0].length];

      int j;
      int k;
      for (int i1 = j = 0; i1 < ashort.length; i1 = ++j) {
         for (int l = k = 0; l < ashort[0].length; l = k) {
            short[] ashort2 = ashort1[j];
            short[] ashort3 = ashort[j];
            int j1 = k;
            short short1 = sprszf.spr_u2545__u2046_/* $VF was: spr╅⁆ */((short)i, ashort3[k]);
            k++;
            ashort2[j1] = short1;
         }
      }

      return ashort1;
   }

   public short[][] spr_u252D__u2242_/* $VF was: spr┭≂ */(short[][] ashort, short[][] ashort1) {
      if (ashort.length == ashort1.length && ashort[0].length == ashort1[0].length) {
         short[][] ashort2 = new short[ashort.length][ashort[0].length];

         int i;
         int j;
         for (int i1 = i = 0; i1 < ashort.length; i1 = ++i) {
            for (int k = j = 0; k < ashort[0].length; k = j) {
               short[] ashort3 = ashort2[i];
               short short2 = ashort[i][j];
               short[] ashort4 = ashort1[i];
               int l = j;
               short short1 = sprszf.spr_u2585__u2046_/* $VF was: spr▅⁆ */(short2, ashort4[j]);
               j++;
               ashort3[l] = short1;
            }
         }

         return ashort2;
      } else {
         throw new RuntimeException(sprxrq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fS*^:^!Yn^=\u0017 X:\u0017>X=D'U\"Ro"));
      }
   }

   private void spr_u2518__u2242_(short[][] arg0) {
      int var5;
      for(int var10000 = var5 = 0; var10000 < arg0.length; var10000 = var5) {
         int var6;
         for(int var10 = var6 = var5 + 1; var10 < arg0.length; var10 = var6) {
            int var7;
            if (arg0[var5][var5] == 0) {
               for(int var11 = var7 = var5; var11 < arg0[0].length; var11 = var7) {
                  short[] var12 = arg0[var5];
                  short var10001 = arg0[var5][var7];
                  short[] var10003 = arg0[var6];
                  int var16 = var7;
                  short var18 = sprszf.spr_u2585__u2046_(var10001, var10003[var7]);
                  ++var7;
                  var12[var16] = var18;
               }
            }

            ++var6;
         }

         short var3;
         if ((var3 = sprszf.spr_u233B__u2042_(arg0[var5][var5])) == 0) {
            throw new RuntimeException(sprpjc.spr_u2156__u201C_("q\u0010@XH\u0019Q\nL\u0000\u0005\u0011VXK\u0017QXL\u0016S\u001dW\fL\u001aI\u001d"));
         }

         arg0[var5] = this.spr_u201D__u2046_(var3, arg0[var5]);

         for(int var13 = var6 = 0; var13 < arg0.length; var13 = var6) {
            if (var5 != var6) {
               short var4 = arg0[var6][var5];

               int var9;
               for(int var14 = var9 = var5; var14 < arg0[0].length; var14 = var9) {
                  short var2 = sprszf.spr_u2545__u2046_(arg0[var5][var9], var4);
                  short[] var15 = arg0[var6];
                  short[] var19 = arg0[var6];
                  int var17 = var9;
                  short var20 = sprszf.spr_u2585__u2046_(var19[var9], var2);
                  ++var9;
                  var15[var17] = var20;
               }
            }

            ++var6;
         }

         ++var5;
      }

   }
}
