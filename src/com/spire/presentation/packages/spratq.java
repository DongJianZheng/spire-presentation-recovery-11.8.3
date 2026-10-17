package com.spire.presentation.packages;

import java.util.Iterator;

public class spratq extends sprxjq {
   public static final String spr_u2020_ = "glyf";
   public static final String spr_u2026_ = "glyf";
   private sprwvn spr_u203C_;
   private spralq spr_u201D_;
   private sprwvn spr_u2031_ = new sprwvn();

   public int spr_u2121__u252E_/* $VF was: spr℡┮ */(sprqxq sprqxq) {
      String s = spr_u251B__u252D_/* $VF was: spr┛┭ */(sprqxq);
      return (Integer)this.spr_u201D_.get(s);
   }

   public boolean spr_u2595__u252E_/* $VF was: spr▕┮ */(sprqxq sprqxq) {
      if (sprqxq.spr_u25A2__u2538_/* $VF was: spr▢┸ */() != sprqyq.spr_u2031_) {
         String s = spr_u251B__u252D_/* $VF was: spr┛┭ */(sprqxq);
         return this.spr_u201D_.containsKey(s);
      } else {
         return false;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u232E__u252E_/* $VF was: spr⌮┮ */(byte[][] abyte, long[] along, long[] along1) {
      if (!this.spr_u2447__u252E_/* $VF was: spr⑇┮ */()) {
         super.spr_u232E__u252E_/* $VF was: spr⌮┮ */(abyte, along, along1);
      } else {
         sprpdja sprpdja = new sprpdja();
         boolean flag = false /* VF: Semaphore variable */;

         sprpdja sprpdjax;
         label125: {
            try {
               flag = true;
               sprmnq a = new sprmnq(sprpdja, true);
               boolean flag1 = false /* VF: Semaphore variable */;

               try {
                  flag1 = true;
                  Iterator ax;
                  Iterator iterator1 = ax = this.spr_u2031_.iterator();

                  while (iterator1.hasNext()) {
                     byte[] axx = (byte[])ax.next();
                     iterator1 = ax;
                     a.spr_u2551__u2444_/* $VF was: spr║⑄ */(axx);
                  }

                  this.spr_u215E__u252E_/* $VF was: spr⅞┮ */(a, sprpdja, abyte, along, along1);
                  flag1 = false;
               } finally {
                  if (flag1) {
                     if (a != null) {
                        a.dispose();
                     }
                  }
               }

               if (a != null) {
                  sprpdjax = sprpdja;
                  a.dispose();
                  flag = false;
                  break label125;
               }

               flag = false;
            } finally {
               if (flag) {
                  if (sprpdja != null) {
                     sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                  }
               }
            }

            sprpdjax = sprpdja;
         }

         if (sprpdjax != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2018__u252D_/* $VF was: spr‘┭ */(sprqxq sprqxq, byte[][] abyte) {
      String a;
      if ((a = spr_u251B__u252D_/* $VF was: spr┛┭ */(sprqxq)) != null && this.spr_u201D_.containsKey(a)) {
         int j2 = (Integer)this.spr_u201D_.get(a);
         abyte[0] = (byte[])this.spr_u2031_.get(j2 & 65535);
      } else {
         spratq spratq;
         label1181: {
            sprwvn sprwvn = new sprwvn();
            sprzqq sprzqq = null;
            int i = 0;
            int j = 0;
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u203C_, sprqxq);
            if (!(sprqxq instanceof sprjzq)
               && this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2543__u252E_/* $VF was: spr╃┮ */() != null
               && sprqxq.spr_u25A2__u2538_/* $VF was: spr▢┸ */() != sprqyq.spr_u2031_) {
               sprpdja sprpdja = new sprpdja();
               boolean flag2 = false /* VF: Semaphore variable */;

               label1070: {
                  try {
                     flag2 = true;
                     sprmnq sprmnqx = new sprmnq(sprpdja);
                     boolean flag3 = false /* VF: Semaphore variable */;

                     try {
                        flag3 = true;
                        abyte[0] = sprqxq.spr_u25A2__u2538_/* $VF was: spr▢┸ */().spr_u233E__u2538_/* $VF was: spr⌾┸ */();
                        sprmnqx.spr_u2551__u2444_/* $VF was: spr║⑄ */(abyte[0]);
                        flag3 = false;
                     } finally {
                        if (flag3) {
                           if (sprmnqx != null) {
                              sprmnqx.dispose();
                           }
                        }
                     }

                     if (sprmnqx != null) {
                        sprpdja = sprpdja;
                        sprmnqx.dispose();
                        flag2 = false;
                        break label1070;
                     }

                     flag2 = false;
                  } finally {
                     if (flag2) {
                        if (sprpdja != null) {
                           sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                        }
                     }
                  }

                  sprpdja = sprpdja;
               }

               if (sprpdja != null) {
                  spratq = this;
                  sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                  break label1181;
               }
            } else if (sprqxq instanceof sprjzq) {
               sprjzq sprjzq = (sprjzq)sprqxq;
               sprpdja sprpdja = new sprpdja();

               try {
                  sprmnq sprmnq = new sprmnq(sprpdja);
                  boolean flag1 = false /* VF: Semaphore variable */;

                  try {
                     flag1 = true;
                     sprmnq.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)-1);
                     sprmnq.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)sprqxq.spr_u25A8__u2538_/* $VF was: spr▨┸ */().spr_u2026_);
                     sprmnq.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)sprqxq.spr_u25A8__u2538_/* $VF was: spr▨┸ */().spr_u203C_);
                     sprmnq.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)sprqxq.spr_u25A8__u2538_/* $VF was: spr▨┸ */().spr_u201D_);
                     sprmnq.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)sprqxq.spr_u25A8__u2538_/* $VF was: spr▨┸ */().spr_u2031_);

                     for (int l = 0; l < sprjzq.spr_u2540__u250B_/* $VF was: spr╀┋ */().size(); l++) {
                        sprwzq ax;
                        int i1 = (ax = sprjzq.spr_u2540__u250B_/* $VF was: spr╀┋ */().spr_u2534_/* $VF was: spr┴ */(l)).spr_u2528__u21C7_/* $VF was: spr┨⇇ */();
                        int k = 0;
                        if ((i1 & spranq.spr_u2018_.spr_u2540_/* $VF was: spr╀ */()) != 0 && sprjzq.spr_u25D1__u251E_/* $VF was: spr◑┞ */() != null) {
                           k |= spranq.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
                        }

                        k = k | spranq.spr_u2021_.spr_u2540_/* $VF was: spr╀ */() | spranq.spr_u2022_.spr_u2540_/* $VF was: spr╀ */() | spranq.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */();
                        if (l < sprjzq.spr_u2540__u250B_/* $VF was: spr╀┋ */().size() - 1) {
                           k |= spranq.spr_u203C_.spr_u2540_/* $VF was: spr╀ */();
                        }

                        sprmnq.spr_u251B__u2517_/* $VF was: spr┛┗ */(k);
                        String axx = spr_u251B__u252D_/* $VF was: spr┛┭ */(sprjzq.spr_u2540__u250B_/* $VF was: spr╀┋ */().spr_u2534_/* $VF was: spr┴ */(l).spr_u25A9__u2530_/* $VF was: spr▩┰ */());
                        int j1 = (Integer)this.spr_u201D_.get(axx);
                        sprmnq.spr_u251B__u2517_/* $VF was: spr┛┗ */(j1);
                        int axxx = (int)ax.spr_u2517__u252E_/* $VF was: spr┗┮ */().spr_u2589__u252D_/* $VF was: spr▉┭ */();
                        int axxxx = (int)ax.spr_u2517__u252E_/* $VF was: spr┗┮ */().spr_u2154__u252D_/* $VF was: spr⅔┭ */();
                        sprmnq.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)axxx);
                        sprmnq.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)axxxx);
                        sprmnq.spr_u203B__u252D_/* $VF was: spr※┭ */(ax.spr_u2517__u252E_/* $VF was: spr┗┮ */().spr_u2026__u00A9_/* $VF was: spr…© */());
                        sprmnq.spr_u203B__u252D_/* $VF was: spr※┭ */(ax.spr_u2517__u252E_/* $VF was: spr┗┮ */().spr_u2512__u00AC_/* $VF was: spr┒¬ */());
                        sprmnq.spr_u203B__u252D_/* $VF was: spr※┭ */(ax.spr_u2517__u252E_/* $VF was: spr┗┮ */().spr_u2532__u00AC_/* $VF was: spr┲¬ */());
                        sprmnq.spr_u203B__u252D_/* $VF was: spr※┭ */(ax.spr_u2517__u252E_/* $VF was: spr┗┮ */().spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */());
                        if ((k & spranq.spr_u2018_.spr_u2540_/* $VF was: spr╀ */()) != 0) {
                           byte[] abyte1 = sprjzq.spr_u25D1__u251E_/* $VF was: spr◑┞ */();
                           sprmnq.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)abyte1.length);
                           int axxxxx = 0;

                           for (int j4 = axxxxx; j4 < abyte1.length; j4 = axxxxx) {
                              sprmnq.spr_u00AE__u2503_/* $VF was: spr®┃ */(abyte1[axxxxx++]);
                           }
                        }
                     }

                     flag1 = false;
                  } finally {
                     if (flag1) {
                        if (sprmnq != null) {
                           sprmnq.dispose();
                        }
                     }
                  }

                  sprpdja sprpdjax;
                  if (sprmnq != null) {
                     sprpdjax = sprpdja;
                     sprmnq.dispose();
                  } else {
                     sprpdjax = sprpdja;
                  }

                  sprpdjax.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                  abyte[0] = sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
               } finally {
                  if (sprpdja != null) {
                     sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                  }
               }
            } else {
               Iterator iterator = sprqxq.spr_u233C__u224B_/* $VF was: spr⌼≋ */().spr_u251E__u250F_/* $VF was: spr┞┏ */().iterator();

               while (iterator.hasNext()) {
                  sprcla sprcla;
                  if ((sprcla = (sprcla)iterator.next()) instanceof sprgnq) {
                     sprzqq = null;
                  } else {
                     if (sprzqq == null) {
                        sprzqq = new sprzqq(null);
                        sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprzqq);
                     }

                     sprhtq sprhtq;
                     if ((sprhtq = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprcla, sprhtq.class)) != null) {
                        int[] aint6 = new int[1];
                        boolean flag4 = true;
                        aint6[0] = i;
                        int[] aint = aint6;
                        int[] aint7 = new int[1];
                        flag4 = true;
                        aint7[0] = j;
                        int[] aint2 = aint7;
                        this.spr_u251A__u252D_/* $VF was: spr┚┭ */(
                           sprzqq, (int)sprhtq.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), (int)sprhtq.spr_u3181_(), sprujq.spr_u2020_.spr_u2540_/* $VF was: spr╀ */(), aint, aint2
                        );
                        i = aint[0];
                        j = aint7[0];
                     } else {
                        sprvlq sprvlq;
                        if ((sprvlq = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprcla, sprvlq.class)) != null) {
                           int[] aint8 = new int[1];
                           boolean flag5 = true;
                           aint8[0] = i;
                           int[] aint1 = aint8;
                           int[] aint9 = new int[1];
                           flag5 = true;
                           aint9[0] = j;
                           int[] aint3 = aint9;
                           this.spr_u251A__u252D_/* $VF was: spr┚┭ */(
                              sprzqq, (int)sprvlq.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), (int)sprvlq.spr_u3181_(), sprujq.spr_u2020_.spr_u2540_/* $VF was: spr╀ */(), aint1, aint3
                           );
                           i = aint1[0];
                           j = aint9[0];
                        } else {
                           sprdpq sprdpq;
                           if ((sprdpq = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprcla, sprdpq.class)) != null) {
                              int l2 = i;
                              int j3 = j;
                              int[] aint10 = new int[1];
                              boolean flag6 = true;
                              aint10[0] = i;
                              int[] aint4 = aint10;
                              int[] aint11 = new int[1];
                              flag6 = true;
                              aint11[0] = j;
                              int[] aint5 = aint11;
                              this.spr_u251A__u252D_/* $VF was: spr┚┭ */(
                                 sprzqq,
                                 (int)((sprdpq.spr_u25A2__uFE3B_/* $VF was: spr▢︻ */() * 3.0 + l2) / 4.0),
                                 (int)((sprdpq.spr_u2528__uFE3C_/* $VF was: spr┨︼ */() * 3.0 + j3) / 4.0),
                                 (byte)0,
                                 aint4,
                                 aint5
                              );
                              i = aint4[0];
                              j = aint5[0];
                              aint4[0] = i;
                              aint5[0] = j;
                              this.spr_u251A__u252D_/* $VF was: spr┚┭ */(
                                 sprzqq,
                                 (int)((sprdpq.spr_u252B__uFE3C_/* $VF was: spr┫︼ */() * 3.0 + sprdpq.spr_u2525__u252C_/* $VF was: spr┥┬ */()) / 4.0),
                                 (int)((sprdpq.spr_u2584__uFE3B_/* $VF was: spr▄︻ */() * 3.0 + sprdpq.spr_u201C__u252C_/* $VF was: spr“┬ */()) / 4.0),
                                 (byte)0,
                                 aint4,
                                 aint5
                              );
                              i = aint4[0];
                              j = aint5[0];
                              aint4[0] = i;
                              aint5[0] = j;
                              this.spr_u251A__u252D_/* $VF was: spr┚┭ */(
                                 sprzqq,
                                 (int)sprdpq.spr_u2525__u252C_/* $VF was: spr┥┬ */(),
                                 (int)sprdpq.spr_u201C__u252C_/* $VF was: spr“┬ */(),
                                 sprujq.spr_u2020_.spr_u2540_/* $VF was: spr╀ */(),
                                 aint4,
                                 aint5
                              );
                              i = aint4[0];
                              j = aint11[0];
                           }
                        }
                     }
                  }
               }

               sprpdja sprpdja = new sprpdja();

               try {
                  sprmnq sprmnq = new sprmnq(sprpdja);
                  boolean flag = false /* VF: Semaphore variable */;

                  try {
                     flag = true;
                     if (sprwvn.size() <= 0) {
                        flag = false;
                     } else {
                        sprmnq.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)sprwvn.size());
                        sprmnq.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)sprqxq.spr_u25A8__u2538_/* $VF was: spr▨┸ */().spr_u2026_);
                        sprmnq.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)sprqxq.spr_u25A8__u2538_/* $VF was: spr▨┸ */().spr_u203C_);
                        sprmnq.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)sprqxq.spr_u25A8__u2538_/* $VF was: spr▨┸ */().spr_u201D_);
                        sprmnq.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)sprqxq.spr_u25A8__u2538_/* $VF was: spr▨┸ */().spr_u2031_);
                        int k2 = 0;
                        Iterator iterator1 = sprwvn.iterator();
                        Iterator iterator2 = iterator1;

                        while (iterator2.hasNext()) {
                           sprzqq sprzqqx = (sprzqq)iterator1.next();
                           k2 += sprzqqx.spr_u2593__u00AC_/* $VF was: spr▓¬ */();
                           iterator2 = iterator1;
                           sprmnq.spr_u251B__u2517_/* $VF was: spr┛┗ */(k2 - 1);
                        }

                        sprmnq.spr_u251B__u2517_/* $VF was: spr┛┗ */(0);

                        int i3;
                        for (Object __recoveredObject356 : sprwvn) { sprzqq sprzqqx = (sprzqq)__recoveredObject356;
                           for (int k3 = i3 = 0; k3 < sprzqqx.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k3 = i3) {
                              sprsmq sprsmq = sprzqqx.spr_u2534_/* $VF was: spr┴ */(i3);
                              i3++;
                              sprmnq.spr_u222F__u252D_/* $VF was: spr∯┭ */(sprsmq.spr_u201D_);
                           }
                        }

                        for (Object __recoveredObject364 : sprwvn) { sprzqq sprzqqx = (sprzqq)__recoveredObject364;
                           for (int l3 = i3 = 0; l3 < sprzqqx.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l3 = i3) {
                              sprsmq sprsmq = sprzqqx.spr_u2534_/* $VF was: spr┴ */(i3);
                              i3++;
                              sprmnq.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)sprsmq.spr_u203C_);
                           }
                        }

                        for (Object __recoveredObject372 : sprwvn) { sprzqq sprzqqx = (sprzqq)__recoveredObject372;
                           for (int i4 = i3 = 0; i4 < sprzqqx.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); i4 = i3) {
                              sprsmq sprsmq = sprzqqx.spr_u2534_/* $VF was: spr┴ */(i3);
                              i3++;
                              sprmnq.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)sprsmq.spr_u2026_);
                           }
                        }

                        flag = false;
                     }
                  } finally {
                     if (flag) {
                        if (sprmnq != null) {
                           sprmnq.dispose();
                        }
                     }
                  }

                  sprpdja sprpdjax;
                  if (sprmnq != null) {
                     sprpdjax = sprpdja;
                     sprmnq.dispose();
                  } else {
                     sprpdjax = sprpdja;
                  }

                  sprpdjax.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                  abyte[0] = sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
               } finally {
                  if (sprpdja != null) {
                     sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                  }
               }
            }

            spratq = this;
         }

         spratq.spr_u2031_.add(abyte[0]);
         if (a != null) {
            this.spr_u201D_.put(a, this.spr_u2031_.size() - 1);
            return;
         }
      }
   }

   public boolean spr_u2155__u252E_/* $VF was: spr⅕┮ */(int i) {
      return i >= 0 && i < (this.spr_u251D__u252E_/* $VF was: spr┝┮ */().spr_u2593__u252E_/* $VF was: spr▓┮ */().spr_u2509__u00AE_/* $VF was: spr┉® */() & 65535);
   }

   public spratq(sprelq sprelq, long i, long j, long k) {
      super(sprelq, i, j, k);
      this.spr_u203C_ = new sprwvn();
      this.spr_u201D_ = new spralq();
   }

   public void spr_u2519__u252E_/* $VF was: spr┙┮ */(int i, sprner sprner) {
      sprinq sprinq = new sprinq(this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u25A7__u252E_/* $VF was: spr▧┮ */().spr_u2514__u252D_/* $VF was: spr└┭ */());

      try {
         long a = this.spr_u251D__u252E_/* $VF was: spr┝┮ */().spr_u2540__u252E_/* $VF was: spr╀┮ */().spr_u2121__u251E_/* $VF was: spr℡┞ */().spr_u2534_/* $VF was: spr┴ */(i) & 4294967295L;
         if (Math.abs(
               (
                     this.spr_u251D__u252E_/* $VF was: spr┝┮ */().spr_u2540__u252E_/* $VF was: spr╀┮ */().spr_u2121__u251E_/* $VF was: spr℡┞ */().spr_u2534_/* $VF was: spr┴ */(i + 1)
                        & 4294967295L
                        & 4294967295L
                  )
                  - (a & 4294967295L)
            )
            <= 0L) {
            return;
         }

         sprinq.spr_u233C__u252D_/* $VF was: spr⌼┭ */((this.spr_u257B__u00A7_/* $VF was: spr╻§ */() & 4294967295L) + (a & 4294967295L));
         if (sprinq.spr_u2592__u2503_/* $VF was: spr▒┃ */() >= 0) {
            return;
         }

         sprinq.spr_u233C__u252D_/* $VF was: spr⌼┭ */(sprinq.spr_u25A6_/* $VF was: spr▦ */() + 8L);

         int k;
         do {
            k = sprinq.spr_u201C__u2514_/* $VF was: spr“└ */();
            sprdfr sprdfr = new sprdfr(sprinq.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535);
            if (!sprner.spr_u322C__u20DD__u252C_/* $VF was: spr㈬⃝┬ */(sprdfr)) {
               sprner.spr_u21A0__u2539_/* $VF was: spr↠┹ */(sprdfr);
            }

            if ((k & 65535 & spranq.spr_u203C_.spr_u2540_/* $VF was: spr╀ */() & 65535) == 0) {
               return;
            }

            int l;
            int i1;
            if ((k & 65535 & spranq.spr_u2021_.spr_u2540_/* $VF was: spr╀ */() & 65535) != 0) {
               l = 4;
               i1 = k;
            } else {
               l = 2;
               i1 = k;
            }

            if ((i1 & 65535 & spranq.spr_u201D_.spr_u2540_/* $VF was: spr╀ */() & 65535) != 0) {
               i1 = k;
               l += 2;
            } else {
               if ((k & 65535 & spranq.spr_u00AE_.spr_u2540_/* $VF was: spr╀ */() & 65535) != 0) {
                  l += 4;
               }

               i1 = k;
            }

            if ((i1 & 65535 & spranq.spr_u2022_.spr_u2540_/* $VF was: spr╀ */() & 65535) != 0) {
               l += 8;
            }

            sprinq.spr_u233C__u252D_/* $VF was: spr⌼┭ */(sprinq.spr_u25A6_/* $VF was: spr▦ */() + l);
         } while ((k & 65535 & spranq.spr_u203C_.spr_u2540_/* $VF was: spr╀ */() & 65535) != 0);
      } finally {
         if (sprinq != null) {
            sprinq.spr_u215D__u2122_/* $VF was: spr⅝™ */();
         }
      }
   }

   public spratq(sprxsq sprxsq) {
      super(sprxsq);
      this.spr_u203C_ = new sprwvn();
      this.spr_u201D_ = new spralq();
   }

   public com.spire.presentation.packages.sprqxq spr_u2042__u252E_(int arg0) {
      com.spire.presentation.packages.sprqxq recoveredValue0 = this.spr_u2526__u252D_((int)(arg0));
      return (com.spire.presentation.packages.sprqxq)(recoveredValue0);
   }

   private static String spr_u251B__u252D_(sprqxq glyph) {
      if (glyph.spr_u25A2__u2538_() != sprqyq.spr_u2031_) {
         int a = glyph.spr_u25A2__u2538_().spr_u2514__u2538_().hashCode();
         int a__local511_14 = ((sprdfr)glyph.spr_u25A2__u2538_().spr_u232B__u2539_()).spr_u2540_();
         String var10000 = sprkkaa.spr_u2156__u201C_("8\u001c>\u00018\u001d>");
         Object[] var10001 = new Object[2];
         boolean var10003 = true;
         var10001[0] = a__local511_14;
         var10001[1] = a__local511_14;
         return sprraia.spr_u215C__u2031__uFEFF__u2014_(var10000, var10001);
      } else {
         return null;
      }
   }

   private void spr_u251A__u252D_(sprzqq points, int x, int y, byte flags, int[] absX, int[] absY) {
      sprsmq a = new sprsmq(this);
      a.spr_u201D_ |= flags;
      a.spr_u203C_ = x - absX[0];
      a.spr_u2026_ = y - absY[0];
      points.spr_u2541__u252D_(a);
      absX[0] = x;
      absY[0] = y;
   }

   private com.spire.presentation.packages.sprqxq spr_u2526__u252D_(int arg0) {
      java.lang.Object recoveredValue0 = null;
      com.spire.presentation.packages.sprinq recoveredValue5 = new com.spire.presentation.packages.sprinq((com.spire.presentation.packages.sprrbr)((((com.spire.presentation.packages.sprokq)((((com.spire.presentation.packages.sprelq)((((com.spire.presentation.packages.spratq)(this)).spr_u2531__u00AC_()))).spr_u25A7__u252E_()))).spr_u2514__u252D_())));
      com.spire.presentation.packages.sprinq recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprqxq recoveredValue41;
      com.spire.presentation.packages.sprmdja recoveredValue42;
      com.spire.presentation.packages.sprqxq recoveredValue43;
      java.lang.Object recoveredValue44;
      tryExitrecoveredValue7: {
tryExitrecoveredValue8: {
try {
         com.spire.presentation.packages.sprqxq recoveredValue37;
         com.spire.presentation.packages.sprqxq[] recoveredValue38;
         tryExitrecoveredValue9: {
   try {
            com.spire.presentation.packages.sprqxq[] recoveredValue10 = new com.spire.presentation.packages.sprqxq[1];
            ((java.lang.Object[])(recoveredValue10))[0] = recoveredValue0;
            com.spire.presentation.packages.sprqxq[] recoveredValue11 = recoveredValue10;
            this.spr_u2339__u252E_((com.spire.presentation.packages.sprinq)(recoveredValue6), (int)(arg0), (com.spire.presentation.packages.sprqxq[])(recoveredValue11), (int)(0));
            com.spire.presentation.packages.sprqxq recoveredValue12 = recoveredValue10[0];
            com.spire.presentation.packages.sprqxq recoveredValue13 = recoveredValue12;
            com.spire.presentation.packages.sprxsq recoveredValue14 = ((com.spire.presentation.packages.spratq)(this)).spr_u251D__u252E_();
            com.spire.presentation.packages.sprppq recoveredValue15 = ((com.spire.presentation.packages.sprxsq)(recoveredValue14)).spr_uFE3B__u252E_();
            long recoveredValue16 = ((com.spire.presentation.packages.sprppq)(recoveredValue15)).spr_u2505__u2507_();
            long recoveredValue17 = (recoveredValue16 & 4294967295L);
            int recoveredValue18 = (int)(recoveredValue17);
            ((com.spire.presentation.packages.sprqxq)(recoveredValue12)).spr_u2120__u2538_((int)(recoveredValue18));
            recoveredValue37 = (com.spire.presentation.packages.sprqxq)(recoveredValue13);
   recoveredValue38 = (com.spire.presentation.packages.sprqxq[])(recoveredValue11);
            break tryExitrecoveredValue9;
         } catch (com.spire.presentation.packages.sprmdja recoveredValue20) {
            java.lang.String recoveredValue21 = "\u00175\u0015'\u000e:\u0000t\b2G3\u000b-\u0017<D/W)G2\u0006=\u000b1\u0003zG1\u001f7\u0002$\u0013=\b:]t\u001ce\u001a";
            java.lang.String recoveredValue22 = com.spire.presentation.packages.sprpefa.spr_u2156__u201C_((java.lang.String)(recoveredValue21));
            java.lang.Object[] recoveredValue23 = new java.lang.Object[2];
            java.lang.Integer recoveredValue24 = java.lang.Integer.valueOf((int)(arg0));
            ((java.lang.Object[])(recoveredValue23))[0] = recoveredValue24;
            java.lang.String recoveredValue25 = ((com.spire.presentation.packages.sprmdja)(recoveredValue20)).toString();
            ((java.lang.Object[])(recoveredValue23))[1] = recoveredValue25;
            java.lang.String recoveredValue26 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue22), (java.lang.Object[])(recoveredValue23));
            com.spire.presentation.packages.spronq.spr_u2020__u252C_((java.lang.String)(recoveredValue26));
            com.spire.presentation.packages.sprqxq recoveredValue28 = new com.spire.presentation.packages.sprqxq();
            com.spire.presentation.packages.sprqxq recoveredValue29 = recoveredValue28;
            com.spire.presentation.packages.sprxsq recoveredValue30 = ((com.spire.presentation.packages.spratq)(this)).spr_u251D__u252E_();
            com.spire.presentation.packages.sprppq recoveredValue31 = ((com.spire.presentation.packages.sprxsq)(recoveredValue30)).spr_uFE3B__u252E_();
            long recoveredValue32 = ((com.spire.presentation.packages.sprppq)(recoveredValue31)).spr_u2505__u2507_();
            long recoveredValue33 = (recoveredValue32 & 4294967295L);
            int recoveredValue34 = (int)(recoveredValue33);
            ((com.spire.presentation.packages.sprqxq)(recoveredValue28)).spr_u2120__u2538_((int)(recoveredValue34));
            com.spire.presentation.packages.spruwq recoveredValue35 = com.spire.presentation.packages.spruwq.spr_u2026_;
            ((com.spire.presentation.packages.sprqxq)(recoveredValue28)).spr_u2542__u2538_((com.spire.presentation.packages.spruwq)(recoveredValue35));
            recoveredValue41 = (com.spire.presentation.packages.sprqxq)(recoveredValue29);
recoveredValue42 = (com.spire.presentation.packages.sprmdja)(recoveredValue20);
            break tryExitrecoveredValue7;
         }
         }
         recoveredValue43 = (com.spire.presentation.packages.sprqxq)(recoveredValue37);
recoveredValue44 = (java.lang.Object)(recoveredValue38);
         break tryExitrecoveredValue8;
      } catch (java.lang.Throwable recoveredValue40) {
         if (recoveredValue6 == null) {
            throw recoveredValue40;
         } else {
            ((com.spire.presentation.packages.sprinq)(recoveredValue6)).spr_u215D__u2122_();
            throw recoveredValue40;
         }
      }
      }
      if (!(recoveredValue6 == null)) {
         ((com.spire.presentation.packages.sprinq)(recoveredValue6)).spr_u215D__u2122_();
         return (com.spire.presentation.packages.sprqxq)(recoveredValue43);
      }
      return (com.spire.presentation.packages.sprqxq)(recoveredValue43);

      }
      if (!(recoveredValue6 == null)) {
         ((com.spire.presentation.packages.sprinq)(recoveredValue6)).spr_u215D__u2122_();
         return (com.spire.presentation.packages.sprqxq)(recoveredValue41);
      }
      return (com.spire.presentation.packages.sprqxq)(recoveredValue41);

   }

   private void spr_u2339__u252E_(com.spire.presentation.packages.sprinq arg0, int arg1, com.spire.presentation.packages.sprqxq[] arg2, int arg3) {
      com.spire.presentation.packages.sprxsq recoveredValue0 = ((com.spire.presentation.packages.spratq)(this)).spr_u251D__u252E_();
      com.spire.presentation.packages.sprflq recoveredValue1 = ((com.spire.presentation.packages.sprxsq)(recoveredValue0)).spr_u2540__u252E_();
      com.spire.presentation.packages.spryrq recoveredValue2 = ((com.spire.presentation.packages.sprflq)(recoveredValue1)).spr_u2121__u251E_();
      long recoveredValue3 = ((com.spire.presentation.packages.spryrq)(recoveredValue2)).spr_u2534_((int)(arg1));
      long recoveredValue4 = (recoveredValue3 & 4294967295L);
      long recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprxsq recoveredValue6 = ((com.spire.presentation.packages.spratq)(this)).spr_u251D__u252E_();
      com.spire.presentation.packages.sprflq recoveredValue7 = ((com.spire.presentation.packages.sprxsq)(recoveredValue6)).spr_u2540__u252E_();
      com.spire.presentation.packages.spryrq recoveredValue8 = ((com.spire.presentation.packages.sprflq)(recoveredValue7)).spr_u2121__u251E_();
      int recoveredValue9 = (arg1 + 1);
      long recoveredValue10 = ((com.spire.presentation.packages.spryrq)(recoveredValue8)).spr_u2534_((int)(recoveredValue9));
      long recoveredValue11 = (recoveredValue10 & 4294967295L);
      long recoveredValue12 = recoveredValue11;
      double recoveredValue13 = 0.0D;
      double recoveredValue14 = 0.0D;
      double recoveredValue15 = 0.0D;
      double recoveredValue16 = 0.0D;
      com.spire.presentation.packages.sprtar recoveredValue18 = new com.spire.presentation.packages.sprtar();
      com.spire.presentation.packages.sprtar recoveredValue19 = recoveredValue18;
      double recoveredValue20 = 0.0D;
      double recoveredValue21 = 0.0D;
      com.spire.presentation.packages.sprxsq recoveredValue22 = ((com.spire.presentation.packages.spratq)(this)).spr_u251D__u252E_();
      com.spire.presentation.packages.sprfnq recoveredValue23 = ((com.spire.presentation.packages.sprxsq)(recoveredValue22)).spr_u250C__u252E_();
      com.spire.presentation.packages.sprnrq recoveredValue24 = ((com.spire.presentation.packages.sprfnq)(recoveredValue23)).spr_u2509__u252E_();
      int recoveredValue25 = ((com.spire.presentation.packages.sprnrq)(recoveredValue24)).spr_u2593__u00AC_();
      if (recoveredValue25 != 1) {
         com.spire.presentation.packages.sprxsq recoveredValue26 = ((com.spire.presentation.packages.spratq)(this)).spr_u251D__u252E_();
         com.spire.presentation.packages.sprfnq recoveredValue27 = ((com.spire.presentation.packages.sprxsq)(recoveredValue26)).spr_u250C__u252E_();
         com.spire.presentation.packages.sprnrq recoveredValue28 = ((com.spire.presentation.packages.sprfnq)(recoveredValue27)).spr_u2509__u252E_();
         int recoveredValue29 = ((com.spire.presentation.packages.sprnrq)(recoveredValue28)).spr_u2593__u00AC_();
         int recoveredValue30 = (recoveredValue29 - 1);
         if (arg1 > recoveredValue30) {
            com.spire.presentation.packages.sprxsq recoveredValue31 = ((com.spire.presentation.packages.spratq)(this)).spr_u251D__u252E_();
            com.spire.presentation.packages.sprfnq recoveredValue32 = ((com.spire.presentation.packages.sprxsq)(recoveredValue31)).spr_u250C__u252E_();
            com.spire.presentation.packages.sprnrq recoveredValue33 = ((com.spire.presentation.packages.sprfnq)(recoveredValue32)).spr_u2509__u252E_();
            com.spire.presentation.packages.sprxsq recoveredValue34 = ((com.spire.presentation.packages.spratq)(this)).spr_u251D__u252E_();
            com.spire.presentation.packages.sprfnq recoveredValue35 = ((com.spire.presentation.packages.sprxsq)(recoveredValue34)).spr_u250C__u252E_();
            com.spire.presentation.packages.sprnrq recoveredValue36 = ((com.spire.presentation.packages.sprfnq)(recoveredValue35)).spr_u2509__u252E_();
            int recoveredValue37 = ((com.spire.presentation.packages.sprnrq)(recoveredValue36)).spr_u2593__u00AC_();
            int recoveredValue38 = (recoveredValue37 - 1);
            com.spire.presentation.packages.sprwpq recoveredValue39 = ((com.spire.presentation.packages.sprnrq)(recoveredValue33)).spr_u2534_((int)(recoveredValue38));
            int recoveredValue40 = ((com.spire.presentation.packages.sprwpq)(recoveredValue39)).spr_u201D_;
            int recoveredValue41 = (recoveredValue40 & 65535);
            double recoveredValue42 = (double)(recoveredValue41);
            double recoveredValue43 = recoveredValue42;
            com.spire.presentation.packages.sprxsq recoveredValue44 = ((com.spire.presentation.packages.spratq)(this)).spr_u251D__u252E_();
            com.spire.presentation.packages.sprfnq recoveredValue45 = ((com.spire.presentation.packages.sprxsq)(recoveredValue44)).spr_u250C__u252E_();
            short[] recoveredValue46 = ((com.spire.presentation.packages.sprfnq)(recoveredValue45)).spr_u250E__u252D_();
            com.spire.presentation.packages.sprxsq recoveredValue47 = ((com.spire.presentation.packages.spratq)(this)).spr_u251D__u252E_();
            com.spire.presentation.packages.sprfnq recoveredValue48 = ((com.spire.presentation.packages.sprxsq)(recoveredValue47)).spr_u250C__u252E_();
            com.spire.presentation.packages.sprnrq recoveredValue49 = ((com.spire.presentation.packages.sprfnq)(recoveredValue48)).spr_u2509__u252E_();
            int recoveredValue50 = ((com.spire.presentation.packages.sprnrq)(recoveredValue49)).spr_u2593__u00AC_();
            int recoveredValue51 = (arg1 - recoveredValue50);
            short recoveredValue52 = recoveredValue46[recoveredValue51];
            double recoveredValue53 = (double)(recoveredValue52);
            double recoveredValue54 = recoveredValue53;
            long recoveredValue55 = (recoveredValue12 & 4294967295L);
            long recoveredValue56 = (recoveredValue5 & 4294967295L);
            long recoveredValue57 = (recoveredValue55 - recoveredValue56);
            long recoveredValue58 = java.lang.Math.abs((long)(recoveredValue57));
            int recoveredValue59 = (recoveredValue58 > 0L ? 1 : recoveredValue58 == 0L ? 0 : -1);
            if (recoveredValue59 <= 0) {
               com.spire.presentation.packages.sprqxq recoveredValue61 = new com.spire.presentation.packages.sprqxq();
               ((java.lang.Object[])(arg2))[0] = recoveredValue61;
               com.spire.presentation.packages.sprqxq recoveredValue62 = arg2[0];
               com.spire.presentation.packages.sprqyq recoveredValue68 = new com.spire.presentation.packages.sprqyq((com.spire.presentation.packages.sprelq)((((com.spire.presentation.packages.spratq)(this)).spr_u2531__u00AC_())), (com.spire.presentation.packages.sprver)((new com.spire.presentation.packages.sprdfr((int)(arg1)))), (byte[])((new byte[0])));
               ((com.spire.presentation.packages.sprqxq)(recoveredValue62)).spr_u2516__u2538_((com.spire.presentation.packages.sprqyq)(recoveredValue68));
               com.spire.presentation.packages.sprqxq recoveredValue69 = arg2[0];
               ((com.spire.presentation.packages.sprqxq)(recoveredValue69)).spr_u2243__u2539_((double)(recoveredValue54));
               com.spire.presentation.packages.sprqxq recoveredValue70 = arg2[0];
               ((com.spire.presentation.packages.sprqxq)(recoveredValue70)).spr_u232E__u2538_((double)(recoveredValue21));
               com.spire.presentation.packages.sprqxq recoveredValue71 = arg2[0];
               ((com.spire.presentation.packages.sprqxq)(recoveredValue71)).spr_u2122__u2538_((double)(recoveredValue43));
               com.spire.presentation.packages.sprqxq recoveredValue72 = arg2[0];
               ((com.spire.presentation.packages.sprqxq)(recoveredValue72)).spr_u2546__u2538_((double)(recoveredValue16));
               com.spire.presentation.packages.sprqxq recoveredValue73 = arg2[0];
               ((com.spire.presentation.packages.sprqxq)(recoveredValue73)).spr_u21C6__u2539_((com.spire.presentation.packages.sprtar)(recoveredValue19));
               return;
            } else {
               long recoveredValue74 = ((com.spire.presentation.packages.spratq)(this)).spr_u257B__u00A7_();
               long recoveredValue75 = (recoveredValue74 & 4294967295L);
               long recoveredValue76 = (recoveredValue5 & 4294967295L);
               long recoveredValue77 = (recoveredValue75 + recoveredValue76);
               ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue77));
               short recoveredValue78 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2592__u2503_();
               short recoveredValue79 = recoveredValue78;
               short recoveredValue80 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2022__u252E_();
               short recoveredValue81 = recoveredValue80;
               short recoveredValue82 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2022__u252E_();
               short recoveredValue83 = recoveredValue82;
               short recoveredValue84 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2022__u252E_();
               short recoveredValue85 = recoveredValue84;
               short recoveredValue86 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2022__u252E_();
               short recoveredValue87 = recoveredValue86;
               com.spire.presentation.packages.sprtar recoveredValue89 = new com.spire.presentation.packages.sprtar();
               com.spire.presentation.packages.sprtar recoveredValue90 = recoveredValue89;
               double recoveredValue91 = (double)(recoveredValue81);
               ((com.spire.presentation.packages.sprtar)(recoveredValue90)).spr_u2026_ = recoveredValue91;
               double recoveredValue92 = (double)(recoveredValue85);
               ((com.spire.presentation.packages.sprtar)(recoveredValue90)).spr_u201D_ = recoveredValue92;
               double recoveredValue93 = (double)(recoveredValue83);
               ((com.spire.presentation.packages.sprtar)(recoveredValue90)).spr_u203C_ = recoveredValue93;
               double recoveredValue94 = (double)(recoveredValue87);
               ((com.spire.presentation.packages.sprtar)(recoveredValue90)).spr_u2031_ = recoveredValue94;
               double recoveredValue95 = (double)(recoveredValue83);
               double recoveredValue96 = recoveredValue95;
               if (recoveredValue79 <= -1) {
                  com.spire.presentation.packages.sprjzq recoveredValue98 = new com.spire.presentation.packages.sprjzq();
                  com.spire.presentation.packages.sprjzq recoveredValue99 = recoveredValue98;
                  ((java.lang.Object[])(arg2))[0] = recoveredValue99;
                  this.spr_u233A__u252E_((com.spire.presentation.packages.sprinq)(arg0), (int)(arg1), (int)(arg3), (com.spire.presentation.packages.sprjzq)(recoveredValue99));
                  com.spire.presentation.packages.sprqxq recoveredValue100 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue100)).spr_u2243__u2539_((double)(recoveredValue54));
                  com.spire.presentation.packages.sprqxq recoveredValue101 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue101)).spr_u232E__u2538_((double)(recoveredValue21));
                  com.spire.presentation.packages.sprqxq recoveredValue102 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue102)).spr_u2122__u2538_((double)(recoveredValue43));
                  com.spire.presentation.packages.sprqxq recoveredValue103 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue103)).spr_u2546__u2538_((double)(recoveredValue96));
                  com.spire.presentation.packages.sprqxq recoveredValue104 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue104)).spr_u21C6__u2539_((com.spire.presentation.packages.sprtar)(recoveredValue90));
                  return;
               } else {
                  com.spire.presentation.packages.sprqxq recoveredValue106 = new com.spire.presentation.packages.sprqxq();
                  ((java.lang.Object[])(arg2))[0] = recoveredValue106;
                  com.spire.presentation.packages.sprqxq recoveredValue107 = arg2[0];
                  this.spr_u250E__u252E_((com.spire.presentation.packages.sprinq)(arg0), (int)(arg1), (com.spire.presentation.packages.sprqxq)(recoveredValue107), (long)(recoveredValue5), (short)(recoveredValue79));
                  com.spire.presentation.packages.sprqxq recoveredValue108 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue108)).spr_u2243__u2539_((double)(recoveredValue54));
                  com.spire.presentation.packages.sprqxq recoveredValue109 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue109)).spr_u232E__u2538_((double)(recoveredValue21));
                  com.spire.presentation.packages.sprqxq recoveredValue110 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue110)).spr_u2122__u2538_((double)(recoveredValue43));
                  com.spire.presentation.packages.sprqxq recoveredValue111 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue111)).spr_u2546__u2538_((double)(recoveredValue96));
                  com.spire.presentation.packages.sprqxq recoveredValue112 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue112)).spr_u21C6__u2539_((com.spire.presentation.packages.sprtar)(recoveredValue90));
                  return;
               }
            }
         } else {
            com.spire.presentation.packages.sprxsq recoveredValue113 = ((com.spire.presentation.packages.spratq)(this)).spr_u251D__u252E_();
            com.spire.presentation.packages.sprfnq recoveredValue114 = ((com.spire.presentation.packages.sprxsq)(recoveredValue113)).spr_u250C__u252E_();
            com.spire.presentation.packages.sprnrq recoveredValue115 = ((com.spire.presentation.packages.sprfnq)(recoveredValue114)).spr_u2509__u252E_();
            com.spire.presentation.packages.sprwpq recoveredValue116 = ((com.spire.presentation.packages.sprnrq)(recoveredValue115)).spr_u2534_((int)(arg1));
            int recoveredValue117 = ((com.spire.presentation.packages.sprwpq)(recoveredValue116)).spr_u201D_;
            int recoveredValue118 = (recoveredValue117 & 65535);
            double recoveredValue119 = (double)(recoveredValue118);
            double recoveredValue120 = recoveredValue119;
            com.spire.presentation.packages.sprxsq recoveredValue121 = ((com.spire.presentation.packages.spratq)(this)).spr_u251D__u252E_();
            com.spire.presentation.packages.sprfnq recoveredValue122 = ((com.spire.presentation.packages.sprxsq)(recoveredValue121)).spr_u250C__u252E_();
            com.spire.presentation.packages.sprnrq recoveredValue123 = ((com.spire.presentation.packages.sprfnq)(recoveredValue122)).spr_u2509__u252E_();
            com.spire.presentation.packages.sprwpq recoveredValue124 = ((com.spire.presentation.packages.sprnrq)(recoveredValue123)).spr_u2534_((int)(arg1));
            short recoveredValue125 = ((com.spire.presentation.packages.sprwpq)(recoveredValue124)).spr_u2031_;
            double recoveredValue126 = (double)(recoveredValue125);
            double recoveredValue127 = recoveredValue126;
            long recoveredValue128 = (recoveredValue12 & 4294967295L);
            long recoveredValue129 = (recoveredValue5 & 4294967295L);
            long recoveredValue130 = (recoveredValue128 - recoveredValue129);
            long recoveredValue131 = java.lang.Math.abs((long)(recoveredValue130));
            int recoveredValue132 = (recoveredValue131 > 0L ? 1 : recoveredValue131 == 0L ? 0 : -1);
            if (recoveredValue132 <= 0) {
               com.spire.presentation.packages.sprqxq recoveredValue134 = new com.spire.presentation.packages.sprqxq();
               ((java.lang.Object[])(arg2))[0] = recoveredValue134;
               com.spire.presentation.packages.sprqxq recoveredValue135 = arg2[0];
               com.spire.presentation.packages.sprqyq recoveredValue141 = new com.spire.presentation.packages.sprqyq((com.spire.presentation.packages.sprelq)((((com.spire.presentation.packages.spratq)(this)).spr_u2531__u00AC_())), (com.spire.presentation.packages.sprver)((new com.spire.presentation.packages.sprdfr((int)(arg1)))), (byte[])((new byte[0])));
               ((com.spire.presentation.packages.sprqxq)(recoveredValue135)).spr_u2516__u2538_((com.spire.presentation.packages.sprqyq)(recoveredValue141));
               com.spire.presentation.packages.sprqxq recoveredValue142 = arg2[0];
               ((com.spire.presentation.packages.sprqxq)(recoveredValue142)).spr_u2243__u2539_((double)(recoveredValue127));
               com.spire.presentation.packages.sprqxq recoveredValue143 = arg2[0];
               ((com.spire.presentation.packages.sprqxq)(recoveredValue143)).spr_u232E__u2538_((double)(recoveredValue21));
               com.spire.presentation.packages.sprqxq recoveredValue144 = arg2[0];
               ((com.spire.presentation.packages.sprqxq)(recoveredValue144)).spr_u2122__u2538_((double)(recoveredValue120));
               com.spire.presentation.packages.sprqxq recoveredValue145 = arg2[0];
               ((com.spire.presentation.packages.sprqxq)(recoveredValue145)).spr_u2546__u2538_((double)(recoveredValue16));
               com.spire.presentation.packages.sprqxq recoveredValue146 = arg2[0];
               ((com.spire.presentation.packages.sprqxq)(recoveredValue146)).spr_u21C6__u2539_((com.spire.presentation.packages.sprtar)(recoveredValue19));
               return;
            } else {
               long recoveredValue147 = ((com.spire.presentation.packages.spratq)(this)).spr_u257B__u00A7_();
               long recoveredValue148 = (recoveredValue147 & 4294967295L);
               long recoveredValue149 = (recoveredValue5 & 4294967295L);
               long recoveredValue150 = (recoveredValue148 + recoveredValue149);
               ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue150));
               short recoveredValue151 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2592__u2503_();
               short recoveredValue152 = recoveredValue151;
               short recoveredValue153 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2022__u252E_();
               short recoveredValue154 = recoveredValue153;
               short recoveredValue155 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2022__u252E_();
               short recoveredValue156 = recoveredValue155;
               short recoveredValue157 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2022__u252E_();
               short recoveredValue158 = recoveredValue157;
               short recoveredValue159 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2022__u252E_();
               short recoveredValue160 = recoveredValue159;
               com.spire.presentation.packages.sprtar recoveredValue162 = new com.spire.presentation.packages.sprtar();
               com.spire.presentation.packages.sprtar recoveredValue163 = recoveredValue162;
               double recoveredValue164 = (double)(recoveredValue154);
               ((com.spire.presentation.packages.sprtar)(recoveredValue163)).spr_u2026_ = recoveredValue164;
               double recoveredValue165 = (double)(recoveredValue158);
               ((com.spire.presentation.packages.sprtar)(recoveredValue163)).spr_u201D_ = recoveredValue165;
               double recoveredValue166 = (double)(recoveredValue156);
               ((com.spire.presentation.packages.sprtar)(recoveredValue163)).spr_u203C_ = recoveredValue166;
               double recoveredValue167 = (double)(recoveredValue160);
               ((com.spire.presentation.packages.sprtar)(recoveredValue163)).spr_u2031_ = recoveredValue167;
               double recoveredValue168 = (double)(recoveredValue156);
               double recoveredValue169 = recoveredValue168;
               if (recoveredValue152 <= -1) {
                  com.spire.presentation.packages.sprjzq recoveredValue171 = new com.spire.presentation.packages.sprjzq();
                  com.spire.presentation.packages.sprjzq recoveredValue172 = recoveredValue171;
                  ((java.lang.Object[])(arg2))[0] = recoveredValue172;
                  this.spr_u233A__u252E_((com.spire.presentation.packages.sprinq)(arg0), (int)(arg1), (int)(arg3), (com.spire.presentation.packages.sprjzq)(recoveredValue172));
                  com.spire.presentation.packages.sprqxq recoveredValue173 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue173)).spr_u2243__u2539_((double)(recoveredValue127));
                  com.spire.presentation.packages.sprqxq recoveredValue174 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue174)).spr_u232E__u2538_((double)(recoveredValue21));
                  com.spire.presentation.packages.sprqxq recoveredValue175 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue175)).spr_u2122__u2538_((double)(recoveredValue120));
                  com.spire.presentation.packages.sprqxq recoveredValue176 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue176)).spr_u2546__u2538_((double)(recoveredValue169));
                  com.spire.presentation.packages.sprqxq recoveredValue177 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue177)).spr_u21C6__u2539_((com.spire.presentation.packages.sprtar)(recoveredValue163));
                  return;
               } else {
                  com.spire.presentation.packages.sprqxq recoveredValue179 = new com.spire.presentation.packages.sprqxq();
                  ((java.lang.Object[])(arg2))[0] = recoveredValue179;
                  com.spire.presentation.packages.sprqxq recoveredValue180 = arg2[0];
                  this.spr_u250E__u252E_((com.spire.presentation.packages.sprinq)(arg0), (int)(arg1), (com.spire.presentation.packages.sprqxq)(recoveredValue180), (long)(recoveredValue5), (short)(recoveredValue152));
                  com.spire.presentation.packages.sprqxq recoveredValue181 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue181)).spr_u2243__u2539_((double)(recoveredValue127));
                  com.spire.presentation.packages.sprqxq recoveredValue182 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue182)).spr_u232E__u2538_((double)(recoveredValue21));
                  com.spire.presentation.packages.sprqxq recoveredValue183 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue183)).spr_u2122__u2538_((double)(recoveredValue120));
                  com.spire.presentation.packages.sprqxq recoveredValue184 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue184)).spr_u2546__u2538_((double)(recoveredValue169));
                  com.spire.presentation.packages.sprqxq recoveredValue185 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue185)).spr_u21C6__u2539_((com.spire.presentation.packages.sprtar)(recoveredValue163));
                  return;
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprxsq recoveredValue186 = ((com.spire.presentation.packages.spratq)(this)).spr_u251D__u252E_();
         com.spire.presentation.packages.sprfnq recoveredValue187 = ((com.spire.presentation.packages.sprxsq)(recoveredValue186)).spr_u250C__u252E_();
         com.spire.presentation.packages.sprnrq recoveredValue188 = ((com.spire.presentation.packages.sprfnq)(recoveredValue187)).spr_u2509__u252E_();
         com.spire.presentation.packages.sprwpq recoveredValue189 = ((com.spire.presentation.packages.sprnrq)(recoveredValue188)).spr_u2534_((int)(0));
         int recoveredValue190 = ((com.spire.presentation.packages.sprwpq)(recoveredValue189)).spr_u201D_;
         int recoveredValue191 = (recoveredValue190 & 65535);
         double recoveredValue192 = (double)(recoveredValue191);
         double recoveredValue193 = recoveredValue192;
         com.spire.presentation.packages.sprxsq recoveredValue194 = ((com.spire.presentation.packages.spratq)(this)).spr_u251D__u252E_();
         com.spire.presentation.packages.sprfnq recoveredValue195 = ((com.spire.presentation.packages.sprxsq)(recoveredValue194)).spr_u250C__u252E_();
         short[] recoveredValue196 = ((com.spire.presentation.packages.sprfnq)(recoveredValue195)).spr_u250E__u252D_();
         int recoveredValue197 = recoveredValue196.length;
         if (recoveredValue197 <= 0) {
            long recoveredValue198 = (recoveredValue12 & 4294967295L);
            long recoveredValue199 = (recoveredValue5 & 4294967295L);
            long recoveredValue200 = (recoveredValue198 - recoveredValue199);
            long recoveredValue201 = java.lang.Math.abs((long)(recoveredValue200));
            int recoveredValue202 = (recoveredValue201 > 0L ? 1 : recoveredValue201 == 0L ? 0 : -1);
            if (recoveredValue202 <= 0) {
               com.spire.presentation.packages.sprqxq recoveredValue204 = new com.spire.presentation.packages.sprqxq();
               ((java.lang.Object[])(arg2))[0] = recoveredValue204;
               com.spire.presentation.packages.sprqxq recoveredValue205 = arg2[0];
               com.spire.presentation.packages.sprqyq recoveredValue211 = new com.spire.presentation.packages.sprqyq((com.spire.presentation.packages.sprelq)((((com.spire.presentation.packages.spratq)(this)).spr_u2531__u00AC_())), (com.spire.presentation.packages.sprver)((new com.spire.presentation.packages.sprdfr((int)(arg1)))), (byte[])((new byte[0])));
               ((com.spire.presentation.packages.sprqxq)(recoveredValue205)).spr_u2516__u2538_((com.spire.presentation.packages.sprqyq)(recoveredValue211));
               com.spire.presentation.packages.sprqxq recoveredValue212 = arg2[0];
               ((com.spire.presentation.packages.sprqxq)(recoveredValue212)).spr_u2243__u2539_((double)(recoveredValue20));
               com.spire.presentation.packages.sprqxq recoveredValue213 = arg2[0];
               ((com.spire.presentation.packages.sprqxq)(recoveredValue213)).spr_u232E__u2538_((double)(recoveredValue21));
               com.spire.presentation.packages.sprqxq recoveredValue214 = arg2[0];
               ((com.spire.presentation.packages.sprqxq)(recoveredValue214)).spr_u2122__u2538_((double)(recoveredValue193));
               com.spire.presentation.packages.sprqxq recoveredValue215 = arg2[0];
               ((com.spire.presentation.packages.sprqxq)(recoveredValue215)).spr_u2546__u2538_((double)(recoveredValue16));
               com.spire.presentation.packages.sprqxq recoveredValue216 = arg2[0];
               ((com.spire.presentation.packages.sprqxq)(recoveredValue216)).spr_u21C6__u2539_((com.spire.presentation.packages.sprtar)(recoveredValue19));
               return;
            } else {
               long recoveredValue217 = ((com.spire.presentation.packages.spratq)(this)).spr_u257B__u00A7_();
               long recoveredValue218 = (recoveredValue217 & 4294967295L);
               long recoveredValue219 = (recoveredValue5 & 4294967295L);
               long recoveredValue220 = (recoveredValue218 + recoveredValue219);
               ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue220));
               short recoveredValue221 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2592__u2503_();
               short recoveredValue222 = recoveredValue221;
               short recoveredValue223 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2022__u252E_();
               short recoveredValue224 = recoveredValue223;
               short recoveredValue225 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2022__u252E_();
               short recoveredValue226 = recoveredValue225;
               short recoveredValue227 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2022__u252E_();
               short recoveredValue228 = recoveredValue227;
               short recoveredValue229 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2022__u252E_();
               short recoveredValue230 = recoveredValue229;
               com.spire.presentation.packages.sprtar recoveredValue232 = new com.spire.presentation.packages.sprtar();
               com.spire.presentation.packages.sprtar recoveredValue233 = recoveredValue232;
               double recoveredValue234 = (double)(recoveredValue224);
               ((com.spire.presentation.packages.sprtar)(recoveredValue233)).spr_u2026_ = recoveredValue234;
               double recoveredValue235 = (double)(recoveredValue228);
               ((com.spire.presentation.packages.sprtar)(recoveredValue233)).spr_u201D_ = recoveredValue235;
               double recoveredValue236 = (double)(recoveredValue226);
               ((com.spire.presentation.packages.sprtar)(recoveredValue233)).spr_u203C_ = recoveredValue236;
               double recoveredValue237 = (double)(recoveredValue230);
               ((com.spire.presentation.packages.sprtar)(recoveredValue233)).spr_u2031_ = recoveredValue237;
               double recoveredValue238 = (double)(recoveredValue226);
               double recoveredValue239 = recoveredValue238;
               if (recoveredValue222 <= -1) {
                  com.spire.presentation.packages.sprjzq recoveredValue241 = new com.spire.presentation.packages.sprjzq();
                  com.spire.presentation.packages.sprjzq recoveredValue242 = recoveredValue241;
                  ((java.lang.Object[])(arg2))[0] = recoveredValue242;
                  this.spr_u233A__u252E_((com.spire.presentation.packages.sprinq)(arg0), (int)(arg1), (int)(arg3), (com.spire.presentation.packages.sprjzq)(recoveredValue242));
                  com.spire.presentation.packages.sprqxq recoveredValue243 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue243)).spr_u2243__u2539_((double)(recoveredValue20));
                  com.spire.presentation.packages.sprqxq recoveredValue244 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue244)).spr_u232E__u2538_((double)(recoveredValue21));
                  com.spire.presentation.packages.sprqxq recoveredValue245 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue245)).spr_u2122__u2538_((double)(recoveredValue193));
                  com.spire.presentation.packages.sprqxq recoveredValue246 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue246)).spr_u2546__u2538_((double)(recoveredValue239));
                  com.spire.presentation.packages.sprqxq recoveredValue247 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue247)).spr_u21C6__u2539_((com.spire.presentation.packages.sprtar)(recoveredValue233));
                  return;
               } else {
                  com.spire.presentation.packages.sprqxq recoveredValue249 = new com.spire.presentation.packages.sprqxq();
                  ((java.lang.Object[])(arg2))[0] = recoveredValue249;
                  com.spire.presentation.packages.sprqxq recoveredValue250 = arg2[0];
                  this.spr_u250E__u252E_((com.spire.presentation.packages.sprinq)(arg0), (int)(arg1), (com.spire.presentation.packages.sprqxq)(recoveredValue250), (long)(recoveredValue5), (short)(recoveredValue222));
                  com.spire.presentation.packages.sprqxq recoveredValue251 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue251)).spr_u2243__u2539_((double)(recoveredValue20));
                  com.spire.presentation.packages.sprqxq recoveredValue252 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue252)).spr_u232E__u2538_((double)(recoveredValue21));
                  com.spire.presentation.packages.sprqxq recoveredValue253 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue253)).spr_u2122__u2538_((double)(recoveredValue193));
                  com.spire.presentation.packages.sprqxq recoveredValue254 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue254)).spr_u2546__u2538_((double)(recoveredValue239));
                  com.spire.presentation.packages.sprqxq recoveredValue255 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue255)).spr_u21C6__u2539_((com.spire.presentation.packages.sprtar)(recoveredValue233));
                  return;
               }
            }
         } else {
            com.spire.presentation.packages.sprxsq recoveredValue256 = ((com.spire.presentation.packages.spratq)(this)).spr_u251D__u252E_();
            com.spire.presentation.packages.sprfnq recoveredValue257 = ((com.spire.presentation.packages.sprxsq)(recoveredValue256)).spr_u250C__u252E_();
            short[] recoveredValue258 = ((com.spire.presentation.packages.sprfnq)(recoveredValue257)).spr_u250E__u252D_();
            short recoveredValue259 = recoveredValue258[0];
            double recoveredValue260 = (double)(recoveredValue259);
            double recoveredValue261 = recoveredValue260;
            long recoveredValue262 = (recoveredValue12 & 4294967295L);
            long recoveredValue263 = (recoveredValue5 & 4294967295L);
            long recoveredValue264 = (recoveredValue262 - recoveredValue263);
            long recoveredValue265 = java.lang.Math.abs((long)(recoveredValue264));
            int recoveredValue266 = (recoveredValue265 > 0L ? 1 : recoveredValue265 == 0L ? 0 : -1);
            if (recoveredValue266 <= 0) {
               com.spire.presentation.packages.sprqxq recoveredValue268 = new com.spire.presentation.packages.sprqxq();
               ((java.lang.Object[])(arg2))[0] = recoveredValue268;
               com.spire.presentation.packages.sprqxq recoveredValue269 = arg2[0];
               com.spire.presentation.packages.sprqyq recoveredValue275 = new com.spire.presentation.packages.sprqyq((com.spire.presentation.packages.sprelq)((((com.spire.presentation.packages.spratq)(this)).spr_u2531__u00AC_())), (com.spire.presentation.packages.sprver)((new com.spire.presentation.packages.sprdfr((int)(arg1)))), (byte[])((new byte[0])));
               ((com.spire.presentation.packages.sprqxq)(recoveredValue269)).spr_u2516__u2538_((com.spire.presentation.packages.sprqyq)(recoveredValue275));
               com.spire.presentation.packages.sprqxq recoveredValue276 = arg2[0];
               ((com.spire.presentation.packages.sprqxq)(recoveredValue276)).spr_u2243__u2539_((double)(recoveredValue261));
               com.spire.presentation.packages.sprqxq recoveredValue277 = arg2[0];
               ((com.spire.presentation.packages.sprqxq)(recoveredValue277)).spr_u232E__u2538_((double)(recoveredValue21));
               com.spire.presentation.packages.sprqxq recoveredValue278 = arg2[0];
               ((com.spire.presentation.packages.sprqxq)(recoveredValue278)).spr_u2122__u2538_((double)(recoveredValue193));
               com.spire.presentation.packages.sprqxq recoveredValue279 = arg2[0];
               ((com.spire.presentation.packages.sprqxq)(recoveredValue279)).spr_u2546__u2538_((double)(recoveredValue16));
               com.spire.presentation.packages.sprqxq recoveredValue280 = arg2[0];
               ((com.spire.presentation.packages.sprqxq)(recoveredValue280)).spr_u21C6__u2539_((com.spire.presentation.packages.sprtar)(recoveredValue19));
               return;
            } else {
               long recoveredValue281 = ((com.spire.presentation.packages.spratq)(this)).spr_u257B__u00A7_();
               long recoveredValue282 = (recoveredValue281 & 4294967295L);
               long recoveredValue283 = (recoveredValue5 & 4294967295L);
               long recoveredValue284 = (recoveredValue282 + recoveredValue283);
               ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue284));
               short recoveredValue285 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2592__u2503_();
               short recoveredValue286 = recoveredValue285;
               short recoveredValue287 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2022__u252E_();
               short recoveredValue288 = recoveredValue287;
               short recoveredValue289 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2022__u252E_();
               short recoveredValue290 = recoveredValue289;
               short recoveredValue291 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2022__u252E_();
               short recoveredValue292 = recoveredValue291;
               short recoveredValue293 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2022__u252E_();
               short recoveredValue294 = recoveredValue293;
               com.spire.presentation.packages.sprtar recoveredValue296 = new com.spire.presentation.packages.sprtar();
               com.spire.presentation.packages.sprtar recoveredValue297 = recoveredValue296;
               double recoveredValue298 = (double)(recoveredValue288);
               ((com.spire.presentation.packages.sprtar)(recoveredValue297)).spr_u2026_ = recoveredValue298;
               double recoveredValue299 = (double)(recoveredValue292);
               ((com.spire.presentation.packages.sprtar)(recoveredValue297)).spr_u201D_ = recoveredValue299;
               double recoveredValue300 = (double)(recoveredValue290);
               ((com.spire.presentation.packages.sprtar)(recoveredValue297)).spr_u203C_ = recoveredValue300;
               double recoveredValue301 = (double)(recoveredValue294);
               ((com.spire.presentation.packages.sprtar)(recoveredValue297)).spr_u2031_ = recoveredValue301;
               double recoveredValue302 = (double)(recoveredValue290);
               double recoveredValue303 = recoveredValue302;
               if (recoveredValue286 <= -1) {
                  com.spire.presentation.packages.sprjzq recoveredValue305 = new com.spire.presentation.packages.sprjzq();
                  com.spire.presentation.packages.sprjzq recoveredValue306 = recoveredValue305;
                  ((java.lang.Object[])(arg2))[0] = recoveredValue306;
                  this.spr_u233A__u252E_((com.spire.presentation.packages.sprinq)(arg0), (int)(arg1), (int)(arg3), (com.spire.presentation.packages.sprjzq)(recoveredValue306));
                  com.spire.presentation.packages.sprqxq recoveredValue307 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue307)).spr_u2243__u2539_((double)(recoveredValue261));
                  com.spire.presentation.packages.sprqxq recoveredValue308 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue308)).spr_u232E__u2538_((double)(recoveredValue21));
                  com.spire.presentation.packages.sprqxq recoveredValue309 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue309)).spr_u2122__u2538_((double)(recoveredValue193));
                  com.spire.presentation.packages.sprqxq recoveredValue310 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue310)).spr_u2546__u2538_((double)(recoveredValue303));
                  com.spire.presentation.packages.sprqxq recoveredValue311 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue311)).spr_u21C6__u2539_((com.spire.presentation.packages.sprtar)(recoveredValue297));
                  return;
               } else {
                  com.spire.presentation.packages.sprqxq recoveredValue313 = new com.spire.presentation.packages.sprqxq();
                  ((java.lang.Object[])(arg2))[0] = recoveredValue313;
                  com.spire.presentation.packages.sprqxq recoveredValue314 = arg2[0];
                  this.spr_u250E__u252E_((com.spire.presentation.packages.sprinq)(arg0), (int)(arg1), (com.spire.presentation.packages.sprqxq)(recoveredValue314), (long)(recoveredValue5), (short)(recoveredValue286));
                  com.spire.presentation.packages.sprqxq recoveredValue315 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue315)).spr_u2243__u2539_((double)(recoveredValue261));
                  com.spire.presentation.packages.sprqxq recoveredValue316 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue316)).spr_u232E__u2538_((double)(recoveredValue21));
                  com.spire.presentation.packages.sprqxq recoveredValue317 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue317)).spr_u2122__u2538_((double)(recoveredValue193));
                  com.spire.presentation.packages.sprqxq recoveredValue318 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue318)).spr_u2546__u2538_((double)(recoveredValue303));
                  com.spire.presentation.packages.sprqxq recoveredValue319 = arg2[0];
                  ((com.spire.presentation.packages.sprqxq)(recoveredValue319)).spr_u21C6__u2539_((com.spire.presentation.packages.sprtar)(recoveredValue297));
                  return;
               }
            }
         }
      }
   }

   private void spr_u233A__u252E_(com.spire.presentation.packages.sprinq arg0, int arg1, int arg2, com.spire.presentation.packages.sprjzq arg3) {
      looprecoveredValue0: while (true) {
         int recoveredValue1 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u201C__u2514_();
         int recoveredValue2 = recoveredValue1;
         int recoveredValue3 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u201C__u2514_();
         int recoveredValue4 = (recoveredValue3 & 65535);
         int recoveredValue5 = recoveredValue4;
         com.spire.presentation.packages.sprovq recoveredValue7 = new com.spire.presentation.packages.sprovq();
         com.spire.presentation.packages.sprovq recoveredValue8 = recoveredValue7;
         int recoveredValue9 = (recoveredValue2 & 65535);
         com.spire.presentation.packages.spranq recoveredValue10 = com.spire.presentation.packages.spranq.spr_u2021_;
         int recoveredValue11 = ((com.spire.presentation.packages.spranq)(recoveredValue10)).spr_u2540_();
         int recoveredValue12 = (recoveredValue11 & 65535);
         int recoveredValue13 = (recoveredValue9 & recoveredValue12);
         int recoveredValue25;
         int recoveredValue26;
         joinrecoveredValue14: {
   if (recoveredValue13 == 0) {
            byte recoveredValue15 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2159__u252E_();
            byte recoveredValue16 = recoveredValue15;
            byte recoveredValue17 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2159__u252E_();
            byte recoveredValue18 = recoveredValue17;
            recoveredValue25 = (int)(recoveredValue16);
   recoveredValue26 = (int)(recoveredValue18);
            break joinrecoveredValue14;
         } else {
            short recoveredValue20 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2592__u2503_();
            short recoveredValue21 = recoveredValue20;
            short recoveredValue22 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2592__u2503_();
            short recoveredValue23 = recoveredValue22;
            recoveredValue25 = (int)(recoveredValue21);
   recoveredValue26 = (int)(recoveredValue23);
            break joinrecoveredValue14;
         }
         }
         int recoveredValue27 = (recoveredValue2 & 65535);
         com.spire.presentation.packages.spranq recoveredValue28 = com.spire.presentation.packages.spranq.spr_u201D_;
         int recoveredValue29 = ((com.spire.presentation.packages.spranq)(recoveredValue28)).spr_u2540_();
         int recoveredValue30 = (recoveredValue29 & 65535);
         int recoveredValue31 = (recoveredValue27 & recoveredValue30);
         joinrecoveredValue32: {
   if (recoveredValue31 == 0) {
            int recoveredValue33 = (recoveredValue2 & 65535);
            com.spire.presentation.packages.spranq recoveredValue34 = com.spire.presentation.packages.spranq.spr_u00AE_;
            int recoveredValue35 = ((com.spire.presentation.packages.spranq)(recoveredValue34)).spr_u2540_();
            int recoveredValue36 = (recoveredValue35 & 65535);
            int recoveredValue37 = (recoveredValue33 & recoveredValue36);
            if (recoveredValue37 == 0) {
               int recoveredValue38 = (recoveredValue2 & 65535);
               com.spire.presentation.packages.spranq recoveredValue39 = com.spire.presentation.packages.spranq.spr_u2022_;
               int recoveredValue40 = ((com.spire.presentation.packages.spranq)(recoveredValue39)).spr_u2540_();
               int recoveredValue41 = (recoveredValue40 & 65535);
               int recoveredValue42 = (recoveredValue38 & recoveredValue41);
               joinrecoveredValue43: {
         if (recoveredValue42 == 0) {
                  
                  break joinrecoveredValue43;
               } else {
                  double recoveredValue45 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u232C__u252D_();
                  ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u3180__u252D_((double)(recoveredValue45));
                  double recoveredValue46 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u232C__u252D_();
                  ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u253E__u252D_((double)(recoveredValue46));
                  double recoveredValue47 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u232C__u252D_();
                  ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u252E__u252D_((double)(recoveredValue47));
                  double recoveredValue48 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u232C__u252D_();
                  ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u2156__u252D_((double)(recoveredValue48));
                  
                  break joinrecoveredValue43;
               }
               }
               
               break joinrecoveredValue32;
            } else {
               double recoveredValue51 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u232C__u252D_();
               ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u3180__u252D_((double)(recoveredValue51));
               double recoveredValue52 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u232C__u252D_();
               ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u2156__u252D_((double)(recoveredValue52));
               
               break joinrecoveredValue32;
            }
         } else {
            double recoveredValue54 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u232C__u252D_();
            ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u3180__u252D_((double)(recoveredValue54));
            double recoveredValue55 = ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u2026__u00A9_();
            ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u2156__u252D_((double)(recoveredValue55));
            
            break joinrecoveredValue32;
         }
         }
         double recoveredValue57 = ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u2026__u00A9_();
         double recoveredValue58 = java.lang.Math.abs((double)(recoveredValue57));
         double recoveredValue59 = ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u2512__u00AC_();
         double recoveredValue60 = java.lang.Math.abs((double)(recoveredValue59));
         double recoveredValue61 = java.lang.Math.max((double)(recoveredValue58), (double)(recoveredValue60));
         ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u2447__u252C_((double)(recoveredValue61));
         double recoveredValue62 = ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u2532__u00AC_();
         double recoveredValue63 = java.lang.Math.abs((double)(recoveredValue62));
         double recoveredValue64 = ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u2026__uFEFF__u2014_();
         double recoveredValue65 = java.lang.Math.abs((double)(recoveredValue64));
         double recoveredValue66 = java.lang.Math.max((double)(recoveredValue63), (double)(recoveredValue65));
         ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u250C__u252C_((double)(recoveredValue66));
         double recoveredValue67 = ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u2026__u00A9_();
         double recoveredValue68 = java.lang.Math.abs((double)(recoveredValue67));
         double recoveredValue69 = ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u2532__u00AC_();
         double recoveredValue70 = java.lang.Math.abs((double)(recoveredValue69));
         double recoveredValue71 = (recoveredValue68 - recoveredValue70);
         double recoveredValue72 = java.lang.Math.abs((double)(recoveredValue71));
         int recoveredValue73 = (recoveredValue72 < 0.0D ? -1 : recoveredValue72 == 0.0D ? 0 : 1);
         joinrecoveredValue74: {
   if (recoveredValue73 > 0) {
            
            break joinrecoveredValue74;
         } else {
            double recoveredValue76 = ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u2589__u252D_();
            double recoveredValue77 = (2.0D * recoveredValue76);
            ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u2447__u252C_((double)(recoveredValue77));
            
            break joinrecoveredValue74;
         }
         }
         double recoveredValue79 = ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u2532__u00AC_();
         double recoveredValue80 = java.lang.Math.abs((double)(recoveredValue79));
         double recoveredValue81 = ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u2026__uFEFF__u2014_();
         double recoveredValue82 = java.lang.Math.abs((double)(recoveredValue81));
         double recoveredValue83 = (recoveredValue80 - recoveredValue82);
         double recoveredValue84 = java.lang.Math.abs((double)(recoveredValue83));
         int recoveredValue85 = (recoveredValue84 < 0.0D ? -1 : recoveredValue84 == 0.0D ? 0 : 1);
         joinrecoveredValue86: {
   if (recoveredValue85 > 0) {
            
            break joinrecoveredValue86;
         } else {
            double recoveredValue88 = ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u2154__u252D_();
            double recoveredValue89 = (2.0D * recoveredValue88);
            ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u250C__u252C_((double)(recoveredValue89));
            
            break joinrecoveredValue86;
         }
         }
         int recoveredValue91 = (recoveredValue2 & 65535);
         com.spire.presentation.packages.spranq recoveredValue92 = com.spire.presentation.packages.spranq.spr_u00A9_;
         int recoveredValue93 = ((com.spire.presentation.packages.spranq)(recoveredValue92)).spr_u2540_();
         int recoveredValue94 = (recoveredValue93 & 65535);
         int recoveredValue95 = (recoveredValue91 & recoveredValue94);
         joinrecoveredValue96: {
   if (recoveredValue95 == 0) {
            
            break joinrecoveredValue96;
         } else {
            double recoveredValue98 = ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u2589__u252D_();
            double recoveredValue99 = (double)(recoveredValue25);
            double recoveredValue100 = (recoveredValue98 * recoveredValue99);
            ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u2447__u252C_((double)(recoveredValue100));
            double recoveredValue101 = ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u2154__u252D_();
            double recoveredValue102 = (double)(recoveredValue26);
            double recoveredValue103 = (recoveredValue101 * recoveredValue102);
            ((com.spire.presentation.packages.sprovq)(recoveredValue8)).spr_u250C__u252C_((double)(recoveredValue103));
            
            break joinrecoveredValue96;
         }
         }
         long recoveredValue105 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u25A6_();
         long recoveredValue106 = recoveredValue105;
         joinrecoveredValue107: {
   if (arg2 >= 50) {
            
            break joinrecoveredValue107;
         } else {
            java.lang.Object recoveredValue109 = null;
            com.spire.presentation.packages.sprqxq[] recoveredValue110 = new com.spire.presentation.packages.sprqxq[1];
            ((java.lang.Object[])(recoveredValue110))[0] = recoveredValue109;
            com.spire.presentation.packages.sprqxq[] recoveredValue111 = recoveredValue110;
            int recoveredValue112 = (recoveredValue5 & 65535);
            int recoveredValue113 = (arg2 + 1);
            this.spr_u2339__u252E_((com.spire.presentation.packages.sprinq)(arg0), (int)(recoveredValue112), (com.spire.presentation.packages.sprqxq[])(recoveredValue111), (int)(recoveredValue113));
            com.spire.presentation.packages.sprqxq recoveredValue114 = recoveredValue110[0];
            com.spire.presentation.packages.sprqxq recoveredValue115 = recoveredValue114;
            com.spire.presentation.packages.sprjyq recoveredValue116 = ((com.spire.presentation.packages.sprjzq)(arg3)).spr_u2540__u250B_();
            com.spire.presentation.packages.sprwzq recoveredValue118 = new com.spire.presentation.packages.sprwzq((com.spire.presentation.packages.sprqxq)(recoveredValue115), (com.spire.presentation.packages.sprovq)(recoveredValue8), (int)(recoveredValue2));
            ((com.spire.presentation.packages.sprjyq)(recoveredValue116)).spr_u251E__u2538_((com.spire.presentation.packages.sprwzq)(recoveredValue118));
            
            break joinrecoveredValue107;
         }
         }
         ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue106));
         int recoveredValue120 = (recoveredValue2 & 65535);
         com.spire.presentation.packages.spranq recoveredValue121 = com.spire.presentation.packages.spranq.spr_u203C_;
         int recoveredValue122 = ((com.spire.presentation.packages.spranq)(recoveredValue121)).spr_u2540_();
         int recoveredValue123 = (recoveredValue122 & 65535);
         int recoveredValue124 = (recoveredValue120 & recoveredValue123);
         if (recoveredValue124 != 0) {
            continue looprecoveredValue0;
         } else {
            java.lang.Object recoveredValue125 = null;
            int recoveredValue126 = (recoveredValue2 & 65535);
            com.spire.presentation.packages.spranq recoveredValue127 = com.spire.presentation.packages.spranq.spr_u2018_;
            int recoveredValue128 = ((com.spire.presentation.packages.spranq)(recoveredValue127)).spr_u2540_();
            int recoveredValue129 = (recoveredValue128 & 65535);
            int recoveredValue130 = (recoveredValue126 & recoveredValue129);
            if (recoveredValue130 == 0) {
               ((com.spire.presentation.packages.sprjzq)(arg3)).spr_u2158__u251E_((byte[])((byte[])(recoveredValue125)));
               com.spire.presentation.packages.sprqyq recoveredValue135 = new com.spire.presentation.packages.sprqyq((com.spire.presentation.packages.sprelq)((((com.spire.presentation.packages.spratq)(this)).spr_u2531__u00AC_())), (com.spire.presentation.packages.sprver)((new com.spire.presentation.packages.sprdfr((int)(arg1)))), (byte[])(null));
               ((com.spire.presentation.packages.sprjzq)(arg3)).spr_u2516__u2538_((com.spire.presentation.packages.sprqyq)(recoveredValue135));
               return;
            } else {
               short recoveredValue136 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2592__u2503_();
               byte[] recoveredValue137 = new byte[recoveredValue136];
               byte[] recoveredValue138 = recoveredValue137;
               int recoveredValue139 = 0;
               int recoveredValue140 = (int)(recoveredValue139);
               int recoveredValue141 = (int)(0);
               looprecoveredValue142: while (true) {
                  int recoveredValue143 = recoveredValue138.length;
                  if (recoveredValue141 >= recoveredValue143) {
                     ((com.spire.presentation.packages.sprjzq)(arg3)).spr_u2158__u251E_((byte[])(recoveredValue138));
                     com.spire.presentation.packages.sprqyq recoveredValue148 = new com.spire.presentation.packages.sprqyq((com.spire.presentation.packages.sprelq)((((com.spire.presentation.packages.spratq)(this)).spr_u2531__u00AC_())), (com.spire.presentation.packages.sprver)((new com.spire.presentation.packages.sprdfr((int)(arg1)))), (byte[])(null));
                     ((com.spire.presentation.packages.sprjzq)(arg3)).spr_u2516__u2538_((com.spire.presentation.packages.sprqyq)(recoveredValue148));
                     return;
                  } else {
                     byte recoveredValue149 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u232B__u252E_();
                     int recoveredValue150 = recoveredValue140 + (1);
                     recoveredValue138[recoveredValue140] = recoveredValue149;
                     int recoveredValue151 = (int)(recoveredValue150);
                     int recoveredValue152 = (int)(recoveredValue150);
                     recoveredValue140 = recoveredValue151;
                     recoveredValue141 = recoveredValue152;
                     continue looprecoveredValue142;
                  }
               }
            }
         }
      }
   }

   private void spr_u250E__u252E_(com.spire.presentation.packages.sprinq arg0, int arg1, com.spire.presentation.packages.sprqxq arg2, long arg3, short arg4) {
      if (!(arg4 != 0)) {
         return;
      }
      int[] recoveredValue0 = new int[arg4];
      int[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue4 = (int)(recoveredValue2);
      int recoveredValue5 = (int)(0);
      int recoveredValue12;
      loopExitrecoveredValue3: {
looprecoveredValue6: while (true) {
         if (recoveredValue5 >= arg4) {
            recoveredValue12 = (int)(recoveredValue4);
            break loopExitrecoveredValue3;
         } else {
            int recoveredValue8 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u201C__u2514_();
            int recoveredValue9 = recoveredValue4 + (1);
            recoveredValue1[recoveredValue4] = recoveredValue8;
            int recoveredValue10 = (int)(recoveredValue9);
            int recoveredValue11 = (int)(recoveredValue9);
            recoveredValue4 = recoveredValue10;
            recoveredValue5 = recoveredValue11;
            continue looprecoveredValue6;
         }
      }
      }
      int recoveredValue13 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u201C__u2514_();
      int recoveredValue14 = (recoveredValue13 & 65535);
      int recoveredValue15 = recoveredValue14;
      byte[] recoveredValue16 = new byte[recoveredValue14];
      byte[] recoveredValue17 = recoveredValue16;
      int recoveredValue18 = 0;
      int recoveredValue20 = (int)(recoveredValue18);
      int recoveredValue21 = (int)(0);
      int recoveredValue29;
      loopExitrecoveredValue19: {
looprecoveredValue22: while (true) {
         int recoveredValue23 = (recoveredValue15 & 65535);
         if (recoveredValue21 >= recoveredValue23) {
            recoveredValue29 = (int)(recoveredValue20);
            break loopExitrecoveredValue19;
         } else {
            byte recoveredValue25 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u232B__u252E_();
            int recoveredValue26 = recoveredValue20 + (1);
            recoveredValue17[recoveredValue20] = recoveredValue25;
            int recoveredValue27 = (int)(recoveredValue26);
            int recoveredValue28 = (int)(recoveredValue26);
            recoveredValue20 = recoveredValue27;
            recoveredValue21 = recoveredValue28;
            continue looprecoveredValue22;
         }
      }
      }
      int recoveredValue30 = 0;
      int[] recoveredValue31 = recoveredValue1;
      int recoveredValue32 = recoveredValue1.length;
      int recoveredValue33 = recoveredValue32;
      int recoveredValue34 = 0;
      int recoveredValue36 = (int)(recoveredValue30);
      int recoveredValue37 = (int)(recoveredValue34);
      int recoveredValue38 = (int)(0);
      int recoveredValue54;
      int recoveredValue55;
      loopExitrecoveredValue35: {
looprecoveredValue39: while (true) {
         if (recoveredValue38 >= recoveredValue33) {
            recoveredValue54 = (int)(recoveredValue36);
recoveredValue55 = (int)(recoveredValue37);
            break loopExitrecoveredValue35;
         } else {
            int recoveredValue41 = recoveredValue31[recoveredValue37];
            int recoveredValue42 = recoveredValue41;
            int recoveredValue43 = (recoveredValue42 & 65535);
            int recoveredValue49;
            joinrecoveredValue44: {
      if (recoveredValue36 >= recoveredValue43) {
               recoveredValue49 = (int)(recoveredValue36);
               break joinrecoveredValue44;
            } else {
               int recoveredValue46 = (recoveredValue42 & 65535);
               int recoveredValue47 = recoveredValue46;
               recoveredValue49 = (int)(recoveredValue47);
               break joinrecoveredValue44;
            }
            }
            int recoveredValue50 = recoveredValue37 + (1);
            int recoveredValue51 = (int)(recoveredValue49);
            int recoveredValue52 = (int)(recoveredValue50);
            int recoveredValue53 = (int)(recoveredValue50);
            recoveredValue36 = recoveredValue51;
            recoveredValue37 = recoveredValue52;
            recoveredValue38 = recoveredValue53;
            continue looprecoveredValue39;
         }
      }
      }
      int recoveredValue56 = recoveredValue54 + (1);
      byte[] recoveredValue57 = new byte[recoveredValue56];
      byte[] recoveredValue58 = recoveredValue57;
      int recoveredValue59 = 0;
      int recoveredValue61 = (int)(recoveredValue59);
      int recoveredValue62 = (int)(recoveredValue55);
      int recoveredValue63 = (int)(0);
      int recoveredValue94;
      int recoveredValue95;
      loopExitrecoveredValue60: {
looprecoveredValue64: while (true) {
         if (recoveredValue63 >= recoveredValue56) {
            recoveredValue94 = (int)(recoveredValue61);
recoveredValue95 = (int)(recoveredValue62);
            break loopExitrecoveredValue60;
         } else {
            byte recoveredValue66 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u232B__u252E_();
            byte recoveredValue67 = recoveredValue66;
            recoveredValue58[recoveredValue61] = recoveredValue67;
            int recoveredValue68 = (recoveredValue67 & 255);
            com.spire.presentation.packages.sprujq recoveredValue69 = com.spire.presentation.packages.sprujq.spr_u201C_;
            byte recoveredValue70 = ((com.spire.presentation.packages.sprujq)(recoveredValue69)).spr_u2540_();
            int recoveredValue71 = (recoveredValue70 & 255);
            int recoveredValue72 = (recoveredValue68 & recoveredValue71);
            if (recoveredValue72 == 0) {
               int recoveredValue73 = recoveredValue61 + (1);
               int recoveredValue74 = (int)(recoveredValue73);
               int recoveredValue75 = (int)(recoveredValue67);
               int recoveredValue76 = (int)(recoveredValue73);
               recoveredValue61 = recoveredValue74;
               recoveredValue62 = recoveredValue75;
               recoveredValue63 = recoveredValue76;
               continue looprecoveredValue64;
            } else {
               byte recoveredValue77 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u232B__u252E_();
               int recoveredValue78 = (recoveredValue77 & 255);
               int recoveredValue79 = recoveredValue78;
               int recoveredValue80 = 0;
               int recoveredValue81 = (int)(recoveredValue61);
               int recoveredValue82 = (int)(recoveredValue80);
               int recoveredValue83 = (int)(0);
               looprecoveredValue84: while (true) {
                  if (recoveredValue83 >= recoveredValue79) {
                     int recoveredValue85 = recoveredValue81 + (1);
                     int recoveredValue86 = (int)(recoveredValue85);
                     int recoveredValue87 = (int)(recoveredValue67);
                     int recoveredValue88 = (int)(recoveredValue85);
                     recoveredValue61 = recoveredValue86;
                     recoveredValue62 = recoveredValue87;
                     recoveredValue63 = recoveredValue88;
                     continue looprecoveredValue64;
                  } else {
                     int recoveredValue89 = recoveredValue81 + (1);
                     int recoveredValue90 = recoveredValue82 + (1);
                     recoveredValue58[recoveredValue89] = recoveredValue67;
                     int recoveredValue91 = (int)(recoveredValue89);
                     int recoveredValue92 = (int)(recoveredValue90);
                     int recoveredValue93 = (int)(recoveredValue90);
                     recoveredValue81 = recoveredValue91;
                     recoveredValue82 = recoveredValue92;
                     recoveredValue83 = recoveredValue93;
                     continue looprecoveredValue84;
                  }
               }
            }
         }
      }
      }
      short[] recoveredValue96 = new short[recoveredValue56];
      short[] recoveredValue97 = recoveredValue96;
      double[] recoveredValue98 = new double[recoveredValue56];
      double[] recoveredValue99 = recoveredValue98;
      int recoveredValue100 = 0;
      int recoveredValue102 = (int)(recoveredValue100);
      int recoveredValue103 = (int)(0);
      int recoveredValue150;
      loopExitrecoveredValue101: {
looprecoveredValue104: while (true) {
         if (recoveredValue103 >= recoveredValue56) {
            recoveredValue150 = (int)(recoveredValue102);
            break loopExitrecoveredValue101;
         } else {
            byte recoveredValue106 = recoveredValue58[recoveredValue102];
            int recoveredValue107 = (recoveredValue106 & 255);
            com.spire.presentation.packages.sprujq recoveredValue108 = com.spire.presentation.packages.sprujq.spr_u00B6_;
            byte recoveredValue109 = ((com.spire.presentation.packages.sprujq)(recoveredValue108)).spr_u2540_();
            int recoveredValue110 = (recoveredValue109 & 255);
            int recoveredValue111 = (recoveredValue107 & recoveredValue110);
            joinrecoveredValue112: {
      if (recoveredValue111 == 0) {
               byte recoveredValue113 = recoveredValue58[recoveredValue102];
               int recoveredValue114 = (recoveredValue113 & 255);
               com.spire.presentation.packages.sprujq recoveredValue115 = com.spire.presentation.packages.sprujq.spr_u2019_;
               byte recoveredValue116 = ((com.spire.presentation.packages.sprujq)(recoveredValue115)).spr_u2540_();
               int recoveredValue117 = (recoveredValue116 & 255);
               int recoveredValue118 = (recoveredValue114 & recoveredValue117);
               if (recoveredValue118 == 0) {
                  short recoveredValue119 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2592__u2503_();
                  recoveredValue97[recoveredValue102] = recoveredValue119;
                  
                  break joinrecoveredValue112;
               } else {
                  recoveredValue97[recoveredValue102] = (short)(0);
                  
                  break joinrecoveredValue112;
               }
            } else {
               byte recoveredValue122 = recoveredValue58[recoveredValue102];
               int recoveredValue123 = (recoveredValue122 & 255);
               com.spire.presentation.packages.sprujq recoveredValue124 = com.spire.presentation.packages.sprujq.spr_u2019_;
               byte recoveredValue125 = ((com.spire.presentation.packages.sprujq)(recoveredValue124)).spr_u2540_();
               int recoveredValue126 = (recoveredValue125 & 255);
               int recoveredValue127 = (recoveredValue123 & recoveredValue126);
               if (recoveredValue127 == 0) {
                  byte recoveredValue128 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u232B__u252E_();
                  int recoveredValue129 = (recoveredValue128 & 255);
                  int recoveredValue130 = -(recoveredValue129);
                  short recoveredValue131 = (short)(recoveredValue130);
                  recoveredValue97[recoveredValue102] = recoveredValue131;
                  
                  break joinrecoveredValue112;
               } else {
                  byte recoveredValue133 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u232B__u252E_();
                  int recoveredValue134 = (recoveredValue133 & 255);
                  short recoveredValue135 = (short)(recoveredValue134);
                  recoveredValue97[recoveredValue102] = recoveredValue135;
                  
                  break joinrecoveredValue112;
               }
            }
            }
            joinrecoveredValue137: {
      if (recoveredValue102 != 0) {
               short recoveredValue138 = recoveredValue97[recoveredValue102];
               double recoveredValue139 = (double)(recoveredValue138);
               int recoveredValue140 = (recoveredValue102 - 1);
               double recoveredValue141 = recoveredValue99[recoveredValue140];
               double recoveredValue142 = (recoveredValue139 + recoveredValue141);
               recoveredValue99[recoveredValue102] = recoveredValue142;
               
               break joinrecoveredValue137;
            } else {
               short recoveredValue144 = recoveredValue97[recoveredValue102];
               double recoveredValue145 = (double)(recoveredValue144);
               recoveredValue99[recoveredValue102] = recoveredValue145;
               
               break joinrecoveredValue137;
            }
            }
            int recoveredValue147 = recoveredValue102 + (1);
            int recoveredValue148 = (int)(recoveredValue147);
            int recoveredValue149 = (int)(recoveredValue147);
            recoveredValue102 = recoveredValue148;
            recoveredValue103 = recoveredValue149;
            continue looprecoveredValue104;
         }
      }
      }
      short[] recoveredValue151 = new short[recoveredValue56];
      short[] recoveredValue152 = recoveredValue151;
      double[] recoveredValue153 = new double[recoveredValue56];
      double[] recoveredValue154 = recoveredValue153;
      int recoveredValue155 = 0;
      int recoveredValue157 = (int)(recoveredValue155);
      int recoveredValue158 = (int)(0);
      int recoveredValue205;
      loopExitrecoveredValue156: {
looprecoveredValue159: while (true) {
         if (recoveredValue158 >= recoveredValue56) {
            recoveredValue205 = (int)(recoveredValue157);
            break loopExitrecoveredValue156;
         } else {
            byte recoveredValue161 = recoveredValue58[recoveredValue157];
            int recoveredValue162 = (recoveredValue161 & 255);
            com.spire.presentation.packages.sprujq recoveredValue163 = com.spire.presentation.packages.sprujq.spr_u2031_;
            byte recoveredValue164 = ((com.spire.presentation.packages.sprujq)(recoveredValue163)).spr_u2540_();
            int recoveredValue165 = (recoveredValue164 & 255);
            int recoveredValue166 = (recoveredValue162 & recoveredValue165);
            joinrecoveredValue167: {
      if (recoveredValue166 == 0) {
               byte recoveredValue168 = recoveredValue58[recoveredValue157];
               int recoveredValue169 = (recoveredValue168 & 255);
               com.spire.presentation.packages.sprujq recoveredValue170 = com.spire.presentation.packages.sprujq.spr_u203C_;
               byte recoveredValue171 = ((com.spire.presentation.packages.sprujq)(recoveredValue170)).spr_u2540_();
               int recoveredValue172 = (recoveredValue171 & 255);
               int recoveredValue173 = (recoveredValue169 & recoveredValue172);
               if (recoveredValue173 == 0) {
                  short recoveredValue174 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2592__u2503_();
                  recoveredValue152[recoveredValue157] = recoveredValue174;
                  
                  break joinrecoveredValue167;
               } else {
                  recoveredValue152[recoveredValue157] = (short)(0);
                  
                  break joinrecoveredValue167;
               }
            } else {
               byte recoveredValue177 = recoveredValue58[recoveredValue157];
               int recoveredValue178 = (recoveredValue177 & 255);
               com.spire.presentation.packages.sprujq recoveredValue179 = com.spire.presentation.packages.sprujq.spr_u203C_;
               byte recoveredValue180 = ((com.spire.presentation.packages.sprujq)(recoveredValue179)).spr_u2540_();
               int recoveredValue181 = (recoveredValue180 & 255);
               int recoveredValue182 = (recoveredValue178 & recoveredValue181);
               if (recoveredValue182 == 0) {
                  byte recoveredValue183 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u232B__u252E_();
                  int recoveredValue184 = (recoveredValue183 & 255);
                  int recoveredValue185 = -(recoveredValue184);
                  short recoveredValue186 = (short)(recoveredValue185);
                  recoveredValue152[recoveredValue157] = recoveredValue186;
                  
                  break joinrecoveredValue167;
               } else {
                  byte recoveredValue188 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u232B__u252E_();
                  int recoveredValue189 = (recoveredValue188 & 255);
                  short recoveredValue190 = (short)(recoveredValue189);
                  recoveredValue152[recoveredValue157] = recoveredValue190;
                  
                  break joinrecoveredValue167;
               }
            }
            }
            joinrecoveredValue192: {
      if (recoveredValue157 != 0) {
               short recoveredValue193 = recoveredValue152[recoveredValue157];
               double recoveredValue194 = (double)(recoveredValue193);
               int recoveredValue195 = (recoveredValue157 - 1);
               double recoveredValue196 = recoveredValue154[recoveredValue195];
               double recoveredValue197 = (recoveredValue194 + recoveredValue196);
               recoveredValue154[recoveredValue157] = recoveredValue197;
               
               break joinrecoveredValue192;
            } else {
               short recoveredValue199 = recoveredValue152[recoveredValue157];
               double recoveredValue200 = (double)(recoveredValue199);
               recoveredValue154[recoveredValue157] = recoveredValue200;
               
               break joinrecoveredValue192;
            }
            }
            int recoveredValue202 = recoveredValue157 + (1);
            int recoveredValue203 = (int)(recoveredValue202);
            int recoveredValue204 = (int)(recoveredValue202);
            recoveredValue157 = recoveredValue203;
            recoveredValue158 = recoveredValue204;
            continue looprecoveredValue159;
         }
      }
      }
      double recoveredValue206 = 0.0D;
      double recoveredValue207 = 0.0D;
      int recoveredValue208 = -1;
      int recoveredValue209 = 0;
      int recoveredValue211 = (int)(recoveredValue209);
      int recoveredValue212 = (int)(0);
      int recoveredValue221;
      loopExitrecoveredValue210: {
looprecoveredValue213: while (true) {
         if (recoveredValue212 >= recoveredValue56) {
            recoveredValue221 = (int)(recoveredValue211);
            break loopExitrecoveredValue210;
         } else {
            byte recoveredValue215 = recoveredValue58[recoveredValue211];
            int recoveredValue216 = (recoveredValue215 & 1);
            byte recoveredValue217 = (byte)(recoveredValue216);
            int recoveredValue218 = recoveredValue211 + (1);
            recoveredValue58[recoveredValue211] = recoveredValue217;
            int recoveredValue219 = (int)(recoveredValue218);
            int recoveredValue220 = (int)(recoveredValue218);
            recoveredValue211 = recoveredValue219;
            recoveredValue212 = recoveredValue220;
            continue looprecoveredValue213;
         }
      }
      }
      int recoveredValue222 = 0;
      double recoveredValue224 = (double)(recoveredValue206);
      double recoveredValue225 = (double)(recoveredValue207);
      int recoveredValue226 = (int)(recoveredValue208);
      int recoveredValue227 = (int)(recoveredValue222);
      int recoveredValue228 = (int)(0);
      double recoveredValue1905;
      double recoveredValue1906;
      int recoveredValue1907;
      int recoveredValue1908;
      loopExitrecoveredValue223: {
looprecoveredValue229: while (true) {
         int recoveredValue230 = recoveredValue1.length;
         if (recoveredValue228 >= recoveredValue230) {
            recoveredValue1905 = (double)(recoveredValue224);
recoveredValue1906 = (double)(recoveredValue225);
recoveredValue1907 = (int)(recoveredValue226);
recoveredValue1908 = (int)(recoveredValue227);
            break loopExitrecoveredValue223;
         } else {
            double recoveredValue232 = 0.0D;
            double recoveredValue233 = 0.0D;
            int recoveredValue234 = 0;
            int recoveredValue235 = (recoveredValue226 + 1);
            int recoveredValue236 = recoveredValue235;
            double recoveredValue238 = (double)(recoveredValue224);
            double recoveredValue239 = (double)(recoveredValue225);
            double recoveredValue240 = (double)(recoveredValue232);
            double recoveredValue241 = (double)(recoveredValue233);
            int recoveredValue242 = (int)(recoveredValue234);
            int recoveredValue243 = (int)(recoveredValue236);
            int recoveredValue244 = (int)(recoveredValue235);
            double recoveredValue1886;
            double recoveredValue1887;
            double recoveredValue1888;
            double recoveredValue1889;
            int recoveredValue1890;
            int recoveredValue1891;
            loopExitrecoveredValue237: {
      looprecoveredValue245: while (true) {
               int recoveredValue246 = recoveredValue1[recoveredValue227];
               int recoveredValue247 = (recoveredValue246 & 65535);
               if (recoveredValue244 > recoveredValue247) {
                  recoveredValue1886 = (double)(recoveredValue238);
      recoveredValue1887 = (double)(recoveredValue239);
      recoveredValue1888 = (double)(recoveredValue240);
      recoveredValue1889 = (double)(recoveredValue241);
      recoveredValue1890 = (int)(recoveredValue242);
      recoveredValue1891 = (int)(recoveredValue243);
                  break loopExitrecoveredValue237;
               } else {
                  int recoveredValue249 = (recoveredValue226 + 1);
                  if (recoveredValue243 != recoveredValue249) {
                     byte recoveredValue250 = recoveredValue58[recoveredValue243];
                     int recoveredValue251 = (recoveredValue250 & 255);
                     com.spire.presentation.packages.sprujq recoveredValue252 = com.spire.presentation.packages.sprujq.spr_u2020_;
                     byte recoveredValue253 = ((com.spire.presentation.packages.sprujq)(recoveredValue252)).spr_u2540_();
                     int recoveredValue254 = (recoveredValue253 & 255);
                     int recoveredValue255 = (recoveredValue251 & recoveredValue254);
                     if (recoveredValue255 == 0) {
                        int recoveredValue256 = (recoveredValue243 - 1);
                        int recoveredValue257 = recoveredValue256;
                        int recoveredValue263;
                        joinrecoveredValue258: {
                  if (recoveredValue256 != recoveredValue226) {
                           recoveredValue263 = (int)(recoveredValue257);
                           break joinrecoveredValue258;
                        } else {
                           int recoveredValue260 = recoveredValue1[recoveredValue227];
                           int recoveredValue261 = (recoveredValue260 & 65535);
                           recoveredValue263 = (int)(recoveredValue261);
                           break joinrecoveredValue258;
                        }
                        }
                        int recoveredValue264 = recoveredValue263;
                        int recoveredValue265 = 0;
                        int recoveredValue266 = 0;
                        int recoveredValue267 = (int)(recoveredValue243);
                        int recoveredValue268 = (int)(recoveredValue265);
                        int recoveredValue269 = (int)(recoveredValue266);
                        int recoveredValue270 = (int)(recoveredValue243);
                        looprecoveredValue271: while (true) {
                           int recoveredValue272 = recoveredValue1[recoveredValue227];
                           int recoveredValue273 = (recoveredValue272 & 65535);
                           int recoveredValue274 = (recoveredValue273 + 1);
                           if (recoveredValue270 != recoveredValue274) {
                              byte recoveredValue275 = recoveredValue58[recoveredValue267];
                              int recoveredValue276 = (recoveredValue275 & 255);
                              com.spire.presentation.packages.sprujq recoveredValue277 = com.spire.presentation.packages.sprujq.spr_u2020_;
                              byte recoveredValue278 = ((com.spire.presentation.packages.sprujq)(recoveredValue277)).spr_u2540_();
                              int recoveredValue279 = (recoveredValue278 & 255);
                              int recoveredValue280 = (recoveredValue276 & recoveredValue279);
                              if (recoveredValue280 == 0) {
                                 int recoveredValue281 = recoveredValue267 + (1);
                                 int recoveredValue282 = recoveredValue269 + (1);
                                 int recoveredValue283 = (int)(recoveredValue281);
                                 int recoveredValue284 = (int)(recoveredValue268);
                                 int recoveredValue285 = (int)(recoveredValue282);
                                 int recoveredValue286 = (int)(recoveredValue281);
                                 recoveredValue267 = recoveredValue283;
                                 recoveredValue268 = recoveredValue284;
                                 recoveredValue269 = recoveredValue285;
                                 recoveredValue270 = recoveredValue286;
                                 continue looprecoveredValue271;
                              } else {
                                 int recoveredValue287 = recoveredValue267;
                                 switch ((int)(recoveredValue269)) {
                                    case 0: {
                                    double recoveredValue288 = (double)(recoveredValue238);
                                    double recoveredValue289 = (double)(recoveredValue239);
                                    double[] recoveredValue290 = (double[])(recoveredValue99);
                                    looprecoveredValue291: while (true) {
                                       if (0 != 0) {
                                          double recoveredValue292 = (double)(recoveredValue288);
                                          double recoveredValue293 = (double)(recoveredValue289);
                                          double[] recoveredValue294 = (double[])(recoveredValue290);
                                          recoveredValue288 = recoveredValue292;
                                          recoveredValue289 = recoveredValue293;
                                          recoveredValue290 = recoveredValue294;
                                          continue looprecoveredValue291;
                                       } else {
                                          double recoveredValue295 = recoveredValue290[recoveredValue287];
                                          double recoveredValue296 = recoveredValue295;
                                          double recoveredValue297 = recoveredValue154[recoveredValue287];
                                          double recoveredValue298 = recoveredValue297;
                                          com.spire.presentation.packages.sprlqq recoveredValue299 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                          com.spire.presentation.packages.sprjqq recoveredValue300 = ((com.spire.presentation.packages.sprlqq)(recoveredValue299)).spr_u251E__u250F_();
                                          com.spire.presentation.packages.sprvlq recoveredValue302 = new com.spire.presentation.packages.sprvlq((double)(recoveredValue296), (double)(recoveredValue298));
                                          ((com.spire.presentation.packages.sprjqq)(recoveredValue300)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue302));
                                          int recoveredValue303 = recoveredValue267 + (1);
                                          double recoveredValue304 = (double)(recoveredValue296);
                                          double recoveredValue305 = (double)(recoveredValue298);
                                          double recoveredValue306 = (double)(recoveredValue240);
                                          double recoveredValue307 = (double)(recoveredValue241);
                                          int recoveredValue308 = (int)(recoveredValue242);
                                          int recoveredValue309 = (int)(recoveredValue303);
                                          int recoveredValue310 = (int)(recoveredValue303);
                                          recoveredValue238 = recoveredValue304;
                                          recoveredValue239 = recoveredValue305;
                                          recoveredValue240 = recoveredValue306;
                                          recoveredValue241 = recoveredValue307;
                                          recoveredValue242 = recoveredValue308;
                                          recoveredValue243 = recoveredValue309;
                                          recoveredValue244 = recoveredValue310;
                                          continue looprecoveredValue245;
                                       }
                                    }
                                    }
                                    case 1: {
                                    double recoveredValue311 = recoveredValue99[recoveredValue287];
                                    double recoveredValue312 = recoveredValue311;
                                    double recoveredValue313 = recoveredValue154[recoveredValue287];
                                    double recoveredValue314 = recoveredValue313;
                                    com.spire.presentation.packages.sprlqq recoveredValue315 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                    com.spire.presentation.packages.sprjqq recoveredValue316 = ((com.spire.presentation.packages.sprlqq)(recoveredValue315)).spr_u251E__u250F_();
                                    com.spire.presentation.packages.sprdpq recoveredValue342 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[recoveredValue264]) + ((2.0D * (recoveredValue99[((recoveredValue257 + 1))]))))) / 3.0D))), (double)((((((recoveredValue154[recoveredValue264]) + ((2.0D * (recoveredValue154[((recoveredValue257 + 1))]))))) / 3.0D))), (double)(((((((2.0D * (recoveredValue99[((recoveredValue257 + 1))]))) + (recoveredValue99[recoveredValue287]))) / 3.0D))), (double)(((((((2.0D * (recoveredValue154[((recoveredValue257 + 1))]))) + (recoveredValue154[recoveredValue287]))) / 3.0D))), (double)(recoveredValue312), (double)(recoveredValue314));
                                    ((com.spire.presentation.packages.sprjqq)(recoveredValue316)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue342));
                                    int recoveredValue343 = recoveredValue267 + (1);
                                    double recoveredValue344 = (double)(recoveredValue312);
                                    double recoveredValue345 = (double)(recoveredValue314);
                                    double recoveredValue346 = (double)(recoveredValue240);
                                    double recoveredValue347 = (double)(recoveredValue241);
                                    int recoveredValue348 = (int)(recoveredValue242);
                                    int recoveredValue349 = (int)(recoveredValue343);
                                    int recoveredValue350 = (int)(recoveredValue343);
                                    recoveredValue238 = recoveredValue344;
                                    recoveredValue239 = recoveredValue345;
                                    recoveredValue240 = recoveredValue346;
                                    recoveredValue241 = recoveredValue347;
                                    recoveredValue242 = recoveredValue348;
                                    recoveredValue243 = recoveredValue349;
                                    recoveredValue244 = recoveredValue350;
                                    continue looprecoveredValue245;
                                    }
                                    case 2: {
                                    double recoveredValue351 = recoveredValue99[recoveredValue287];
                                    double recoveredValue352 = recoveredValue351;
                                    double recoveredValue353 = recoveredValue154[recoveredValue287];
                                    double recoveredValue354 = recoveredValue353;
                                    com.spire.presentation.packages.sprlqq recoveredValue355 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                    com.spire.presentation.packages.sprjqq recoveredValue356 = ((com.spire.presentation.packages.sprlqq)(recoveredValue355)).spr_u251E__u250F_();
                                    com.spire.presentation.packages.sprdpq recoveredValue386 = new com.spire.presentation.packages.sprdpq((double)((((((-((recoveredValue99[recoveredValue264]))) + ((4.0D * (recoveredValue99[((recoveredValue257 + 1))]))))) / 3.0D))), (double)((((((-((recoveredValue154[recoveredValue264]))) + ((4.0D * (recoveredValue154[((recoveredValue257 + 1))]))))) / 3.0D))), (double)(((((((4.0D * (recoveredValue99[((recoveredValue257 + 2))]))) - (recoveredValue99[recoveredValue287]))) / 3.0D))), (double)(((((((4.0D * (recoveredValue154[((recoveredValue257 + 2))]))) - (recoveredValue154[recoveredValue287]))) / 3.0D))), (double)((recoveredValue99[recoveredValue287])), (double)((recoveredValue154[recoveredValue287])));
                                    ((com.spire.presentation.packages.sprjqq)(recoveredValue356)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue386));
                                    int recoveredValue387 = recoveredValue267 + (1);
                                    double recoveredValue388 = (double)(recoveredValue352);
                                    double recoveredValue389 = (double)(recoveredValue354);
                                    double recoveredValue390 = (double)(recoveredValue240);
                                    double recoveredValue391 = (double)(recoveredValue241);
                                    int recoveredValue392 = (int)(recoveredValue242);
                                    int recoveredValue393 = (int)(recoveredValue387);
                                    int recoveredValue394 = (int)(recoveredValue387);
                                    recoveredValue238 = recoveredValue388;
                                    recoveredValue239 = recoveredValue389;
                                    recoveredValue240 = recoveredValue390;
                                    recoveredValue241 = recoveredValue391;
                                    recoveredValue242 = recoveredValue392;
                                    recoveredValue243 = recoveredValue393;
                                    recoveredValue244 = recoveredValue394;
                                    continue looprecoveredValue245;
                                    }
                                    case 3: {
                                    com.spire.presentation.packages.sprlqq recoveredValue395 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                    com.spire.presentation.packages.sprjqq recoveredValue396 = ((com.spire.presentation.packages.sprlqq)(recoveredValue395)).spr_u251E__u250F_();
                                    com.spire.presentation.packages.sprdpq recoveredValue436 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[recoveredValue264]) + ((2.0D * (recoveredValue99[((recoveredValue257 + 1))]))))) / 3.0D))), (double)((((((recoveredValue154[recoveredValue264]) + ((2.0D * (recoveredValue154[((recoveredValue257 + 1))]))))) / 3.0D))), (double)(((((((5.0D * (recoveredValue99[((recoveredValue257 + 1))]))) + (recoveredValue99[((recoveredValue257 + 2))]))) / 6.0D))), (double)(((((((5.0D * (recoveredValue154[((recoveredValue257 + 1))]))) + (recoveredValue154[((recoveredValue257 + 2))]))) / 6.0D))), (double)((((((recoveredValue99[((recoveredValue257 + 1))]) + (recoveredValue99[((recoveredValue257 + 2))]))) / 2.0D))), (double)((((((recoveredValue154[((recoveredValue257 + 1))]) + (recoveredValue154[((recoveredValue257 + 2))]))) / 2.0D))));
                                    ((com.spire.presentation.packages.sprjqq)(recoveredValue396)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue436));
                                    com.spire.presentation.packages.sprlqq recoveredValue437 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                    com.spire.presentation.packages.sprjqq recoveredValue438 = ((com.spire.presentation.packages.sprlqq)(recoveredValue437)).spr_u251E__u250F_();
                                    com.spire.presentation.packages.sprdpq recoveredValue480 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[((recoveredValue257 + 1))]) + ((5.0D * (recoveredValue99[((recoveredValue257 + 2))]))))) / 6.0D))), (double)((((((recoveredValue154[((recoveredValue257 + 1))]) + ((5.0D * (recoveredValue154[((recoveredValue257 + 2))]))))) / 6.0D))), (double)(((((((5.0D * (recoveredValue99[((recoveredValue257 + 2))]))) + (recoveredValue99[((recoveredValue257 + 3))]))) / 6.0D))), (double)(((((((5.0D * (recoveredValue154[((recoveredValue257 + 2))]))) + (recoveredValue154[((recoveredValue257 + 3))]))) / 6.0D))), (double)((((((recoveredValue99[((recoveredValue257 + 3))]) + (recoveredValue99[((recoveredValue257 + 2))]))) / 2.0D))), (double)((((((recoveredValue154[((recoveredValue257 + 3))]) + (recoveredValue154[((recoveredValue257 + 2))]))) / 2.0D))));
                                    ((com.spire.presentation.packages.sprjqq)(recoveredValue438)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue480));
                                    double recoveredValue481 = recoveredValue99[recoveredValue287];
                                    double recoveredValue482 = recoveredValue481;
                                    double recoveredValue483 = recoveredValue154[recoveredValue287];
                                    double recoveredValue484 = recoveredValue483;
                                    com.spire.presentation.packages.sprlqq recoveredValue485 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                    com.spire.presentation.packages.sprjqq recoveredValue486 = ((com.spire.presentation.packages.sprlqq)(recoveredValue485)).spr_u251E__u250F_();
                                    com.spire.presentation.packages.sprdpq recoveredValue514 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[((recoveredValue257 + 2))]) + ((5.0D * (recoveredValue99[((recoveredValue257 + 3))]))))) / 6.0D))), (double)((((((recoveredValue154[((recoveredValue257 + 2))]) + ((5.0D * (recoveredValue154[((recoveredValue257 + 3))]))))) / 6.0D))), (double)(((((((2.0D * (recoveredValue99[((recoveredValue257 + 3))]))) + (recoveredValue99[recoveredValue287]))) / 3.0D))), (double)(((((((2.0D * (recoveredValue154[((recoveredValue257 + 3))]))) + (recoveredValue154[recoveredValue287]))) / 3.0D))), (double)(recoveredValue482), (double)(recoveredValue484));
                                    ((com.spire.presentation.packages.sprjqq)(recoveredValue486)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue514));
                                    int recoveredValue515 = recoveredValue267 + (1);
                                    double recoveredValue516 = (double)(recoveredValue482);
                                    double recoveredValue517 = (double)(recoveredValue484);
                                    double recoveredValue518 = (double)(recoveredValue240);
                                    double recoveredValue519 = (double)(recoveredValue241);
                                    int recoveredValue520 = (int)(recoveredValue242);
                                    int recoveredValue521 = (int)(recoveredValue515);
                                    int recoveredValue522 = (int)(recoveredValue515);
                                    recoveredValue238 = recoveredValue516;
                                    recoveredValue239 = recoveredValue517;
                                    recoveredValue240 = recoveredValue518;
                                    recoveredValue241 = recoveredValue519;
                                    recoveredValue242 = recoveredValue520;
                                    recoveredValue243 = recoveredValue521;
                                    recoveredValue244 = recoveredValue522;
                                    continue looprecoveredValue245;
                                    }
                                    default: {
                                    int recoveredValue523 = (recoveredValue257 + recoveredValue269);
                                    int recoveredValue524 = recoveredValue523;
                                    com.spire.presentation.packages.sprlqq recoveredValue525 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                    com.spire.presentation.packages.sprjqq recoveredValue526 = ((com.spire.presentation.packages.sprlqq)(recoveredValue525)).spr_u251E__u250F_();
                                    com.spire.presentation.packages.sprdpq recoveredValue566 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[recoveredValue264]) + ((2.0D * (recoveredValue99[((recoveredValue257 + 1))]))))) / 3.0D))), (double)((((((recoveredValue154[recoveredValue264]) + ((2.0D * (recoveredValue154[((recoveredValue257 + 1))]))))) / 3.0D))), (double)(((((((5.0D * (recoveredValue99[((recoveredValue257 + 1))]))) + (recoveredValue99[((recoveredValue257 + 2))]))) / 6.0D))), (double)(((((((5.0D * (recoveredValue154[((recoveredValue257 + 1))]))) + (recoveredValue154[((recoveredValue257 + 2))]))) / 6.0D))), (double)((((((recoveredValue99[((recoveredValue257 + 1))]) + (recoveredValue99[((recoveredValue257 + 2))]))) / 2.0D))), (double)((((((recoveredValue154[((recoveredValue257 + 1))]) + (recoveredValue154[((recoveredValue257 + 2))]))) / 2.0D))));
                                    ((com.spire.presentation.packages.sprjqq)(recoveredValue526)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue566));
                                    int recoveredValue567 = (recoveredValue257 + 2);
                                    int recoveredValue568 = recoveredValue567;
                                    int recoveredValue569 = (int)(recoveredValue568);
                                    int recoveredValue570 = (int)(recoveredValue567);
                                    looprecoveredValue571: while (true) {
                                       int recoveredValue572 = (recoveredValue524 - 1);
                                       if (recoveredValue570 > recoveredValue572) {
                                          double recoveredValue573 = recoveredValue99[recoveredValue287];
                                          double recoveredValue574 = recoveredValue573;
                                          double recoveredValue575 = recoveredValue154[recoveredValue287];
                                          double recoveredValue576 = recoveredValue575;
                                          com.spire.presentation.packages.sprlqq recoveredValue577 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                          com.spire.presentation.packages.sprjqq recoveredValue578 = ((com.spire.presentation.packages.sprlqq)(recoveredValue577)).spr_u251E__u250F_();
                                          com.spire.presentation.packages.sprdpq recoveredValue602 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[((recoveredValue524 - 1))]) + ((5.0D * (recoveredValue99[recoveredValue524]))))) / 6.0D))), (double)((((((recoveredValue154[((recoveredValue524 - 1))]) + ((5.0D * (recoveredValue154[recoveredValue524]))))) / 6.0D))), (double)(((((((2.0D * (recoveredValue99[recoveredValue524]))) + (recoveredValue99[recoveredValue287]))) / 3.0D))), (double)(((((((2.0D * (recoveredValue154[recoveredValue524]))) + (recoveredValue154[recoveredValue287]))) / 3.0D))), (double)(recoveredValue574), (double)(recoveredValue576));
                                          ((com.spire.presentation.packages.sprjqq)(recoveredValue578)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue602));
                                          int recoveredValue603 = recoveredValue267 + (1);
                                          double recoveredValue604 = (double)(recoveredValue574);
                                          double recoveredValue605 = (double)(recoveredValue576);
                                          double recoveredValue606 = (double)(recoveredValue240);
                                          double recoveredValue607 = (double)(recoveredValue241);
                                          int recoveredValue608 = (int)(recoveredValue242);
                                          int recoveredValue609 = (int)(recoveredValue603);
                                          int recoveredValue610 = (int)(recoveredValue603);
                                          recoveredValue238 = recoveredValue604;
                                          recoveredValue239 = recoveredValue605;
                                          recoveredValue240 = recoveredValue606;
                                          recoveredValue241 = recoveredValue607;
                                          recoveredValue242 = recoveredValue608;
                                          recoveredValue243 = recoveredValue609;
                                          recoveredValue244 = recoveredValue610;
                                          continue looprecoveredValue245;
                                       } else {
                                          com.spire.presentation.packages.sprlqq recoveredValue611 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                          com.spire.presentation.packages.sprjqq recoveredValue612 = ((com.spire.presentation.packages.sprlqq)(recoveredValue611)).spr_u251E__u250F_();
                                          int recoveredValue614;
                                          double recoveredValue615;
                                          double recoveredValue616;
                                          double recoveredValue617;
                                          double recoveredValue618;
                                          double recoveredValue619;
                                          int recoveredValue620;
                                          double recoveredValue621;
                                          double recoveredValue622;
                                          double recoveredValue623;
                                          double recoveredValue624;
                                          double recoveredValue625;
                                          double recoveredValue626;
                                          double recoveredValue627;
                                          int recoveredValue628;
                                          double recoveredValue629;
                                          double recoveredValue630;
                                          double recoveredValue631;
                                          double recoveredValue632;
                                          double recoveredValue633;
                                          int recoveredValue634;
                                          double recoveredValue635;
                                          double recoveredValue636;
                                          double recoveredValue637;
                                          double recoveredValue638;
                                          int recoveredValue639;
                                          double recoveredValue640;
                                          double recoveredValue641;
                                          double recoveredValue642;
                                          double recoveredValue643;
                                          int recoveredValue644;
                                          double recoveredValue645;
                                          double recoveredValue646;
                                          int recoveredValue647;
                                          double recoveredValue648;
                                          com.spire.presentation.packages.sprdpq recoveredValue649 = new com.spire.presentation.packages.sprdpq((switch (0) { default -> {
                                             recoveredValue614 = (recoveredValue569 - 1);
                                             recoveredValue615 = recoveredValue99[recoveredValue614];
                                             recoveredValue616 = recoveredValue99[recoveredValue569];
                                             recoveredValue617 = (5.0D * recoveredValue616);
                                             recoveredValue618 = (recoveredValue615 + recoveredValue617);
                                             recoveredValue619 = (recoveredValue618 / 6.0D);
                                             recoveredValue620 = (recoveredValue569 - 1);
                                             recoveredValue621 = recoveredValue154[recoveredValue620];
                                             recoveredValue622 = recoveredValue154[recoveredValue569];
                                             recoveredValue623 = (5.0D * recoveredValue622);
                                             recoveredValue624 = (recoveredValue621 + recoveredValue623);
                                             recoveredValue625 = (recoveredValue624 / 6.0D);
                                             recoveredValue626 = recoveredValue99[recoveredValue569];
                                             recoveredValue627 = (5.0D * recoveredValue626);
                                             recoveredValue628 = (recoveredValue569 + 1);
                                             recoveredValue629 = recoveredValue99[recoveredValue628];
                                             recoveredValue630 = (recoveredValue627 + recoveredValue629);
                                             recoveredValue631 = (recoveredValue630 / 6.0D);
                                             recoveredValue632 = recoveredValue154[recoveredValue569];
                                             recoveredValue633 = (5.0D * recoveredValue632);
                                             recoveredValue634 = (recoveredValue569 + 1);
                                             recoveredValue635 = recoveredValue154[recoveredValue634];
                                             recoveredValue636 = (recoveredValue633 + recoveredValue635);
                                             recoveredValue637 = (recoveredValue636 / 6.0D);
                                             recoveredValue638 = recoveredValue99[recoveredValue569];
                                             recoveredValue639 = (recoveredValue569 + 1);
                                             recoveredValue640 = recoveredValue99[recoveredValue639];
                                             recoveredValue641 = (recoveredValue638 + recoveredValue640);
                                             recoveredValue642 = (recoveredValue641 / 2.0D);
                                             recoveredValue643 = recoveredValue154[recoveredValue569];
                                             recoveredValue644 = (recoveredValue569 + 1);
                                             recoveredValue645 = recoveredValue154[recoveredValue644];
                                             recoveredValue646 = (recoveredValue643 + recoveredValue645);
                                             recoveredValue647 = recoveredValue569 + (1);
                                             recoveredValue648 = (recoveredValue646 / 2.0D);
                                             yield (double)(recoveredValue619);
                                          } }), (double)(recoveredValue625), (double)(recoveredValue631), (double)(recoveredValue637), (double)(recoveredValue642), (double)(recoveredValue648));
                                          ((com.spire.presentation.packages.sprjqq)(recoveredValue612)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue649));
                                          int recoveredValue650 = (int)(recoveredValue647);
                                          int recoveredValue651 = (int)(recoveredValue647);
                                          recoveredValue569 = recoveredValue650;
                                          recoveredValue570 = recoveredValue651;
                                          continue looprecoveredValue571;
                                       }
                                    }
                                    }
                                 }
                              }
                           } else {
                              int recoveredValue652 = (recoveredValue226 + 1);
                              int recoveredValue653 = recoveredValue652;
                              switch ((int)(recoveredValue269)) {
                                 case 0: {
                                 double recoveredValue654 = (double)(recoveredValue238);
                                 double recoveredValue655 = (double)(recoveredValue239);
                                 double[] recoveredValue656 = (double[])(recoveredValue99);
                                 looprecoveredValue657: while (true) {
                                    if (0 != 0) {
                                       double recoveredValue658 = (double)(recoveredValue654);
                                       double recoveredValue659 = (double)(recoveredValue655);
                                       double[] recoveredValue660 = (double[])(recoveredValue656);
                                       recoveredValue654 = recoveredValue658;
                                       recoveredValue655 = recoveredValue659;
                                       recoveredValue656 = recoveredValue660;
                                       continue looprecoveredValue657;
                                    } else {
                                       double recoveredValue661 = recoveredValue656[recoveredValue653];
                                       double recoveredValue662 = recoveredValue661;
                                       double recoveredValue663 = recoveredValue154[recoveredValue653];
                                       double recoveredValue664 = recoveredValue663;
                                       com.spire.presentation.packages.sprlqq recoveredValue665 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                       com.spire.presentation.packages.sprjqq recoveredValue666 = ((com.spire.presentation.packages.sprlqq)(recoveredValue665)).spr_u251E__u250F_();
                                       com.spire.presentation.packages.sprvlq recoveredValue668 = new com.spire.presentation.packages.sprvlq((double)(recoveredValue662), (double)(recoveredValue664));
                                       ((com.spire.presentation.packages.sprjqq)(recoveredValue666)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue668));
                                       int recoveredValue669 = recoveredValue267 + (1);
                                       double recoveredValue670 = (double)(recoveredValue662);
                                       double recoveredValue671 = (double)(recoveredValue664);
                                       double recoveredValue672 = (double)(recoveredValue240);
                                       double recoveredValue673 = (double)(recoveredValue241);
                                       int recoveredValue674 = (int)(recoveredValue242);
                                       int recoveredValue675 = (int)(recoveredValue669);
                                       int recoveredValue676 = (int)(recoveredValue669);
                                       recoveredValue238 = recoveredValue670;
                                       recoveredValue239 = recoveredValue671;
                                       recoveredValue240 = recoveredValue672;
                                       recoveredValue241 = recoveredValue673;
                                       recoveredValue242 = recoveredValue674;
                                       recoveredValue243 = recoveredValue675;
                                       recoveredValue244 = recoveredValue676;
                                       continue looprecoveredValue245;
                                    }
                                 }
                                 }
                                 case 1: {
                                 double recoveredValue677 = recoveredValue99[recoveredValue653];
                                 double recoveredValue678 = recoveredValue677;
                                 double recoveredValue679 = recoveredValue154[recoveredValue653];
                                 double recoveredValue680 = recoveredValue679;
                                 com.spire.presentation.packages.sprlqq recoveredValue681 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                 com.spire.presentation.packages.sprjqq recoveredValue682 = ((com.spire.presentation.packages.sprlqq)(recoveredValue681)).spr_u251E__u250F_();
                                 com.spire.presentation.packages.sprdpq recoveredValue708 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[recoveredValue264]) + ((2.0D * (recoveredValue99[((recoveredValue257 + 1))]))))) / 3.0D))), (double)((((((recoveredValue154[recoveredValue264]) + ((2.0D * (recoveredValue154[((recoveredValue257 + 1))]))))) / 3.0D))), (double)(((((((2.0D * (recoveredValue99[((recoveredValue257 + 1))]))) + (recoveredValue99[recoveredValue653]))) / 3.0D))), (double)(((((((2.0D * (recoveredValue154[((recoveredValue257 + 1))]))) + (recoveredValue154[recoveredValue653]))) / 3.0D))), (double)(recoveredValue678), (double)(recoveredValue680));
                                 ((com.spire.presentation.packages.sprjqq)(recoveredValue682)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue708));
                                 int recoveredValue709 = recoveredValue267 + (1);
                                 double recoveredValue710 = (double)(recoveredValue678);
                                 double recoveredValue711 = (double)(recoveredValue680);
                                 double recoveredValue712 = (double)(recoveredValue240);
                                 double recoveredValue713 = (double)(recoveredValue241);
                                 int recoveredValue714 = (int)(recoveredValue242);
                                 int recoveredValue715 = (int)(recoveredValue709);
                                 int recoveredValue716 = (int)(recoveredValue709);
                                 recoveredValue238 = recoveredValue710;
                                 recoveredValue239 = recoveredValue711;
                                 recoveredValue240 = recoveredValue712;
                                 recoveredValue241 = recoveredValue713;
                                 recoveredValue242 = recoveredValue714;
                                 recoveredValue243 = recoveredValue715;
                                 recoveredValue244 = recoveredValue716;
                                 continue looprecoveredValue245;
                                 }
                                 case 2: {
                                 double recoveredValue717 = recoveredValue99[recoveredValue653];
                                 double recoveredValue718 = recoveredValue717;
                                 double recoveredValue719 = recoveredValue154[recoveredValue653];
                                 double recoveredValue720 = recoveredValue719;
                                 com.spire.presentation.packages.sprlqq recoveredValue721 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                 com.spire.presentation.packages.sprjqq recoveredValue722 = ((com.spire.presentation.packages.sprlqq)(recoveredValue721)).spr_u251E__u250F_();
                                 com.spire.presentation.packages.sprdpq recoveredValue752 = new com.spire.presentation.packages.sprdpq((double)((((((-((recoveredValue99[recoveredValue264]))) + ((4.0D * (recoveredValue99[((recoveredValue257 + 1))]))))) / 3.0D))), (double)((((((-((recoveredValue154[recoveredValue264]))) + ((4.0D * (recoveredValue154[((recoveredValue257 + 1))]))))) / 3.0D))), (double)(((((((4.0D * (recoveredValue99[((recoveredValue257 + 2))]))) - (recoveredValue99[recoveredValue653]))) / 3.0D))), (double)(((((((4.0D * (recoveredValue154[((recoveredValue257 + 2))]))) - (recoveredValue154[recoveredValue653]))) / 3.0D))), (double)((recoveredValue99[recoveredValue653])), (double)((recoveredValue154[recoveredValue653])));
                                 ((com.spire.presentation.packages.sprjqq)(recoveredValue722)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue752));
                                 int recoveredValue753 = recoveredValue267 + (1);
                                 double recoveredValue754 = (double)(recoveredValue718);
                                 double recoveredValue755 = (double)(recoveredValue720);
                                 double recoveredValue756 = (double)(recoveredValue240);
                                 double recoveredValue757 = (double)(recoveredValue241);
                                 int recoveredValue758 = (int)(recoveredValue242);
                                 int recoveredValue759 = (int)(recoveredValue753);
                                 int recoveredValue760 = (int)(recoveredValue753);
                                 recoveredValue238 = recoveredValue754;
                                 recoveredValue239 = recoveredValue755;
                                 recoveredValue240 = recoveredValue756;
                                 recoveredValue241 = recoveredValue757;
                                 recoveredValue242 = recoveredValue758;
                                 recoveredValue243 = recoveredValue759;
                                 recoveredValue244 = recoveredValue760;
                                 continue looprecoveredValue245;
                                 }
                                 case 3: {
                                 com.spire.presentation.packages.sprlqq recoveredValue761 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                 com.spire.presentation.packages.sprjqq recoveredValue762 = ((com.spire.presentation.packages.sprlqq)(recoveredValue761)).spr_u251E__u250F_();
                                 com.spire.presentation.packages.sprdpq recoveredValue802 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[recoveredValue264]) + ((2.0D * (recoveredValue99[((recoveredValue257 + 1))]))))) / 3.0D))), (double)((((((recoveredValue154[recoveredValue264]) + ((2.0D * (recoveredValue154[((recoveredValue257 + 1))]))))) / 3.0D))), (double)(((((((5.0D * (recoveredValue99[((recoveredValue257 + 1))]))) + (recoveredValue99[((recoveredValue257 + 2))]))) / 6.0D))), (double)(((((((5.0D * (recoveredValue154[((recoveredValue257 + 1))]))) + (recoveredValue154[((recoveredValue257 + 2))]))) / 6.0D))), (double)((((((recoveredValue99[((recoveredValue257 + 1))]) + (recoveredValue99[((recoveredValue257 + 2))]))) / 2.0D))), (double)((((((recoveredValue154[((recoveredValue257 + 1))]) + (recoveredValue154[((recoveredValue257 + 2))]))) / 2.0D))));
                                 ((com.spire.presentation.packages.sprjqq)(recoveredValue762)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue802));
                                 com.spire.presentation.packages.sprlqq recoveredValue803 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                 com.spire.presentation.packages.sprjqq recoveredValue804 = ((com.spire.presentation.packages.sprlqq)(recoveredValue803)).spr_u251E__u250F_();
                                 com.spire.presentation.packages.sprdpq recoveredValue846 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[((recoveredValue257 + 1))]) + ((5.0D * (recoveredValue99[((recoveredValue257 + 2))]))))) / 6.0D))), (double)((((((recoveredValue154[((recoveredValue257 + 1))]) + ((5.0D * (recoveredValue154[((recoveredValue257 + 2))]))))) / 6.0D))), (double)(((((((5.0D * (recoveredValue99[((recoveredValue257 + 2))]))) + (recoveredValue99[((recoveredValue257 + 3))]))) / 6.0D))), (double)(((((((5.0D * (recoveredValue154[((recoveredValue257 + 2))]))) + (recoveredValue154[((recoveredValue257 + 3))]))) / 6.0D))), (double)((((((recoveredValue99[((recoveredValue257 + 3))]) + (recoveredValue99[((recoveredValue257 + 2))]))) / 2.0D))), (double)((((((recoveredValue154[((recoveredValue257 + 3))]) + (recoveredValue154[((recoveredValue257 + 2))]))) / 2.0D))));
                                 ((com.spire.presentation.packages.sprjqq)(recoveredValue804)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue846));
                                 double recoveredValue847 = recoveredValue99[recoveredValue653];
                                 double recoveredValue848 = recoveredValue847;
                                 double recoveredValue849 = recoveredValue154[recoveredValue653];
                                 double recoveredValue850 = recoveredValue849;
                                 com.spire.presentation.packages.sprlqq recoveredValue851 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                 com.spire.presentation.packages.sprjqq recoveredValue852 = ((com.spire.presentation.packages.sprlqq)(recoveredValue851)).spr_u251E__u250F_();
                                 com.spire.presentation.packages.sprdpq recoveredValue880 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[((recoveredValue257 + 2))]) + ((5.0D * (recoveredValue99[((recoveredValue257 + 3))]))))) / 6.0D))), (double)((((((recoveredValue154[((recoveredValue257 + 2))]) + ((5.0D * (recoveredValue154[((recoveredValue257 + 3))]))))) / 6.0D))), (double)(((((((2.0D * (recoveredValue99[((recoveredValue257 + 3))]))) + (recoveredValue99[recoveredValue653]))) / 3.0D))), (double)(((((((2.0D * (recoveredValue154[((recoveredValue257 + 3))]))) + (recoveredValue154[recoveredValue653]))) / 3.0D))), (double)(recoveredValue848), (double)(recoveredValue850));
                                 ((com.spire.presentation.packages.sprjqq)(recoveredValue852)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue880));
                                 int recoveredValue881 = recoveredValue267 + (1);
                                 double recoveredValue882 = (double)(recoveredValue848);
                                 double recoveredValue883 = (double)(recoveredValue850);
                                 double recoveredValue884 = (double)(recoveredValue240);
                                 double recoveredValue885 = (double)(recoveredValue241);
                                 int recoveredValue886 = (int)(recoveredValue242);
                                 int recoveredValue887 = (int)(recoveredValue881);
                                 int recoveredValue888 = (int)(recoveredValue881);
                                 recoveredValue238 = recoveredValue882;
                                 recoveredValue239 = recoveredValue883;
                                 recoveredValue240 = recoveredValue884;
                                 recoveredValue241 = recoveredValue885;
                                 recoveredValue242 = recoveredValue886;
                                 recoveredValue243 = recoveredValue887;
                                 recoveredValue244 = recoveredValue888;
                                 continue looprecoveredValue245;
                                 }
                                 default: {
                                 int recoveredValue889 = (recoveredValue257 + recoveredValue269);
                                 int recoveredValue890 = recoveredValue889;
                                 com.spire.presentation.packages.sprlqq recoveredValue891 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                 com.spire.presentation.packages.sprjqq recoveredValue892 = ((com.spire.presentation.packages.sprlqq)(recoveredValue891)).spr_u251E__u250F_();
                                 com.spire.presentation.packages.sprdpq recoveredValue932 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[recoveredValue264]) + ((2.0D * (recoveredValue99[((recoveredValue257 + 1))]))))) / 3.0D))), (double)((((((recoveredValue154[recoveredValue264]) + ((2.0D * (recoveredValue154[((recoveredValue257 + 1))]))))) / 3.0D))), (double)(((((((5.0D * (recoveredValue99[((recoveredValue257 + 1))]))) + (recoveredValue99[((recoveredValue257 + 2))]))) / 6.0D))), (double)(((((((5.0D * (recoveredValue154[((recoveredValue257 + 1))]))) + (recoveredValue154[((recoveredValue257 + 2))]))) / 6.0D))), (double)((((((recoveredValue99[((recoveredValue257 + 1))]) + (recoveredValue99[((recoveredValue257 + 2))]))) / 2.0D))), (double)((((((recoveredValue154[((recoveredValue257 + 1))]) + (recoveredValue154[((recoveredValue257 + 2))]))) / 2.0D))));
                                 ((com.spire.presentation.packages.sprjqq)(recoveredValue892)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue932));
                                 int recoveredValue933 = (recoveredValue257 + 2);
                                 int recoveredValue934 = recoveredValue933;
                                 int recoveredValue935 = (int)(recoveredValue934);
                                 int recoveredValue936 = (int)(recoveredValue933);
                                 looprecoveredValue937: while (true) {
                                    int recoveredValue938 = (recoveredValue890 - 1);
                                    if (recoveredValue936 > recoveredValue938) {
                                       double recoveredValue939 = recoveredValue99[recoveredValue653];
                                       double recoveredValue940 = recoveredValue939;
                                       double recoveredValue941 = recoveredValue154[recoveredValue653];
                                       double recoveredValue942 = recoveredValue941;
                                       com.spire.presentation.packages.sprlqq recoveredValue943 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                       com.spire.presentation.packages.sprjqq recoveredValue944 = ((com.spire.presentation.packages.sprlqq)(recoveredValue943)).spr_u251E__u250F_();
                                       com.spire.presentation.packages.sprdpq recoveredValue968 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[((recoveredValue890 - 1))]) + ((5.0D * (recoveredValue99[recoveredValue890]))))) / 6.0D))), (double)((((((recoveredValue154[((recoveredValue890 - 1))]) + ((5.0D * (recoveredValue154[recoveredValue890]))))) / 6.0D))), (double)(((((((2.0D * (recoveredValue99[recoveredValue890]))) + (recoveredValue99[recoveredValue653]))) / 3.0D))), (double)(((((((2.0D * (recoveredValue154[recoveredValue890]))) + (recoveredValue154[recoveredValue653]))) / 3.0D))), (double)(recoveredValue940), (double)(recoveredValue942));
                                       ((com.spire.presentation.packages.sprjqq)(recoveredValue944)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue968));
                                       int recoveredValue969 = recoveredValue267 + (1);
                                       double recoveredValue970 = (double)(recoveredValue940);
                                       double recoveredValue971 = (double)(recoveredValue942);
                                       double recoveredValue972 = (double)(recoveredValue240);
                                       double recoveredValue973 = (double)(recoveredValue241);
                                       int recoveredValue974 = (int)(recoveredValue242);
                                       int recoveredValue975 = (int)(recoveredValue969);
                                       int recoveredValue976 = (int)(recoveredValue969);
                                       recoveredValue238 = recoveredValue970;
                                       recoveredValue239 = recoveredValue971;
                                       recoveredValue240 = recoveredValue972;
                                       recoveredValue241 = recoveredValue973;
                                       recoveredValue242 = recoveredValue974;
                                       recoveredValue243 = recoveredValue975;
                                       recoveredValue244 = recoveredValue976;
                                       continue looprecoveredValue245;
                                    } else {
                                       com.spire.presentation.packages.sprlqq recoveredValue977 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                       com.spire.presentation.packages.sprjqq recoveredValue978 = ((com.spire.presentation.packages.sprlqq)(recoveredValue977)).spr_u251E__u250F_();
                                       int recoveredValue980;
                                       double recoveredValue981;
                                       double recoveredValue982;
                                       double recoveredValue983;
                                       double recoveredValue984;
                                       double recoveredValue985;
                                       int recoveredValue986;
                                       double recoveredValue987;
                                       double recoveredValue988;
                                       double recoveredValue989;
                                       double recoveredValue990;
                                       double recoveredValue991;
                                       double recoveredValue992;
                                       double recoveredValue993;
                                       int recoveredValue994;
                                       double recoveredValue995;
                                       double recoveredValue996;
                                       double recoveredValue997;
                                       double recoveredValue998;
                                       double recoveredValue999;
                                       int recoveredValue1000;
                                       double recoveredValue1001;
                                       double recoveredValue1002;
                                       double recoveredValue1003;
                                       double recoveredValue1004;
                                       int recoveredValue1005;
                                       double recoveredValue1006;
                                       double recoveredValue1007;
                                       double recoveredValue1008;
                                       double recoveredValue1009;
                                       int recoveredValue1010;
                                       double recoveredValue1011;
                                       double recoveredValue1012;
                                       int recoveredValue1013;
                                       double recoveredValue1014;
                                       com.spire.presentation.packages.sprdpq recoveredValue1015 = new com.spire.presentation.packages.sprdpq((switch (0) { default -> {
                                          recoveredValue980 = (recoveredValue935 - 1);
                                          recoveredValue981 = recoveredValue99[recoveredValue980];
                                          recoveredValue982 = recoveredValue99[recoveredValue935];
                                          recoveredValue983 = (5.0D * recoveredValue982);
                                          recoveredValue984 = (recoveredValue981 + recoveredValue983);
                                          recoveredValue985 = (recoveredValue984 / 6.0D);
                                          recoveredValue986 = (recoveredValue935 - 1);
                                          recoveredValue987 = recoveredValue154[recoveredValue986];
                                          recoveredValue988 = recoveredValue154[recoveredValue935];
                                          recoveredValue989 = (5.0D * recoveredValue988);
                                          recoveredValue990 = (recoveredValue987 + recoveredValue989);
                                          recoveredValue991 = (recoveredValue990 / 6.0D);
                                          recoveredValue992 = recoveredValue99[recoveredValue935];
                                          recoveredValue993 = (5.0D * recoveredValue992);
                                          recoveredValue994 = (recoveredValue935 + 1);
                                          recoveredValue995 = recoveredValue99[recoveredValue994];
                                          recoveredValue996 = (recoveredValue993 + recoveredValue995);
                                          recoveredValue997 = (recoveredValue996 / 6.0D);
                                          recoveredValue998 = recoveredValue154[recoveredValue935];
                                          recoveredValue999 = (5.0D * recoveredValue998);
                                          recoveredValue1000 = (recoveredValue935 + 1);
                                          recoveredValue1001 = recoveredValue154[recoveredValue1000];
                                          recoveredValue1002 = (recoveredValue999 + recoveredValue1001);
                                          recoveredValue1003 = (recoveredValue1002 / 6.0D);
                                          recoveredValue1004 = recoveredValue99[recoveredValue935];
                                          recoveredValue1005 = (recoveredValue935 + 1);
                                          recoveredValue1006 = recoveredValue99[recoveredValue1005];
                                          recoveredValue1007 = (recoveredValue1004 + recoveredValue1006);
                                          recoveredValue1008 = (recoveredValue1007 / 2.0D);
                                          recoveredValue1009 = recoveredValue154[recoveredValue935];
                                          recoveredValue1010 = (recoveredValue935 + 1);
                                          recoveredValue1011 = recoveredValue154[recoveredValue1010];
                                          recoveredValue1012 = (recoveredValue1009 + recoveredValue1011);
                                          recoveredValue1013 = recoveredValue935 + (1);
                                          recoveredValue1014 = (recoveredValue1012 / 2.0D);
                                          yield (double)(recoveredValue985);
                                       } }), (double)(recoveredValue991), (double)(recoveredValue997), (double)(recoveredValue1003), (double)(recoveredValue1008), (double)(recoveredValue1014));
                                       ((com.spire.presentation.packages.sprjqq)(recoveredValue978)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1015));
                                       int recoveredValue1016 = (int)(recoveredValue1013);
                                       int recoveredValue1017 = (int)(recoveredValue1013);
                                       recoveredValue935 = recoveredValue1016;
                                       recoveredValue936 = recoveredValue1017;
                                       continue looprecoveredValue937;
                                    }
                                 }
                                 }
                              }
                           }
                        }
                     } else {
                        double recoveredValue1018 = recoveredValue99[recoveredValue243];
                        double recoveredValue1019 = recoveredValue1018;
                        double recoveredValue1020 = recoveredValue154[recoveredValue243];
                        double recoveredValue1021 = recoveredValue1020;
                        com.spire.presentation.packages.sprlqq recoveredValue1022 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                        com.spire.presentation.packages.sprjqq recoveredValue1023 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1022)).spr_u251E__u250F_();
                        com.spire.presentation.packages.sprvlq recoveredValue1025 = new com.spire.presentation.packages.sprvlq((double)(recoveredValue1019), (double)(recoveredValue1021));
                        ((com.spire.presentation.packages.sprjqq)(recoveredValue1023)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1025));
                        int recoveredValue1026 = recoveredValue243 + (1);
                        double recoveredValue1027 = (double)(recoveredValue1019);
                        double recoveredValue1028 = (double)(recoveredValue1021);
                        double recoveredValue1029 = (double)(recoveredValue240);
                        double recoveredValue1030 = (double)(recoveredValue241);
                        int recoveredValue1031 = (int)(recoveredValue242);
                        int recoveredValue1032 = (int)(recoveredValue1026);
                        int recoveredValue1033 = (int)(recoveredValue1026);
                        recoveredValue238 = recoveredValue1027;
                        recoveredValue239 = recoveredValue1028;
                        recoveredValue240 = recoveredValue1029;
                        recoveredValue241 = recoveredValue1030;
                        recoveredValue242 = recoveredValue1031;
                        recoveredValue243 = recoveredValue1032;
                        recoveredValue244 = recoveredValue1033;
                        continue looprecoveredValue245;
                     }
                  } else {
                     if (recoveredValue242 != 0) {
                        byte recoveredValue1034 = recoveredValue58[recoveredValue243];
                        int recoveredValue1035 = (recoveredValue1034 & 255);
                        com.spire.presentation.packages.sprujq recoveredValue1036 = com.spire.presentation.packages.sprujq.spr_u2020_;
                        byte recoveredValue1037 = ((com.spire.presentation.packages.sprujq)(recoveredValue1036)).spr_u2540_();
                        int recoveredValue1038 = (recoveredValue1037 & 255);
                        int recoveredValue1039 = (recoveredValue1035 & recoveredValue1038);
                        if (recoveredValue1039 == 0) {
                           int recoveredValue1040 = (recoveredValue243 - 1);
                           int recoveredValue1041 = recoveredValue1040;
                           int recoveredValue1047;
                           joinrecoveredValue1042: {
                     if (recoveredValue1040 != recoveredValue226) {
                              recoveredValue1047 = (int)(recoveredValue1041);
                              break joinrecoveredValue1042;
                           } else {
                              int recoveredValue1044 = recoveredValue1[recoveredValue227];
                              int recoveredValue1045 = (recoveredValue1044 & 65535);
                              recoveredValue1047 = (int)(recoveredValue1045);
                              break joinrecoveredValue1042;
                           }
                           }
                           int recoveredValue1048 = recoveredValue1047;
                           int recoveredValue1049 = 0;
                           int recoveredValue1050 = 0;
                           int recoveredValue1051 = (int)(recoveredValue243);
                           int recoveredValue1052 = (int)(recoveredValue1049);
                           int recoveredValue1053 = (int)(recoveredValue1050);
                           int recoveredValue1054 = (int)(recoveredValue243);
                           looprecoveredValue1055: while (true) {
                              int recoveredValue1056 = recoveredValue1[recoveredValue227];
                              int recoveredValue1057 = (recoveredValue1056 & 65535);
                              int recoveredValue1058 = (recoveredValue1057 + 1);
                              if (recoveredValue1054 != recoveredValue1058) {
                                 byte recoveredValue1059 = recoveredValue58[recoveredValue1051];
                                 int recoveredValue1060 = (recoveredValue1059 & 255);
                                 com.spire.presentation.packages.sprujq recoveredValue1061 = com.spire.presentation.packages.sprujq.spr_u2020_;
                                 byte recoveredValue1062 = ((com.spire.presentation.packages.sprujq)(recoveredValue1061)).spr_u2540_();
                                 int recoveredValue1063 = (recoveredValue1062 & 255);
                                 int recoveredValue1064 = (recoveredValue1060 & recoveredValue1063);
                                 if (recoveredValue1064 == 0) {
                                    int recoveredValue1065 = recoveredValue1051 + (1);
                                    int recoveredValue1066 = recoveredValue1053 + (1);
                                    int recoveredValue1067 = (int)(recoveredValue1065);
                                    int recoveredValue1068 = (int)(recoveredValue1052);
                                    int recoveredValue1069 = (int)(recoveredValue1066);
                                    int recoveredValue1070 = (int)(recoveredValue1065);
                                    recoveredValue1051 = recoveredValue1067;
                                    recoveredValue1052 = recoveredValue1068;
                                    recoveredValue1053 = recoveredValue1069;
                                    recoveredValue1054 = recoveredValue1070;
                                    continue looprecoveredValue1055;
                                 } else {
                                    int recoveredValue1071 = recoveredValue1051;
                                    switch ((int)(recoveredValue1053)) {
                                       case 0: {
                                       double recoveredValue1072 = (double)(recoveredValue238);
                                       double recoveredValue1073 = (double)(recoveredValue239);
                                       double[] recoveredValue1074 = (double[])(recoveredValue99);
                                       looprecoveredValue1075: while (true) {
                                          if (0 != 0) {
                                             double recoveredValue1076 = (double)(recoveredValue1072);
                                             double recoveredValue1077 = (double)(recoveredValue1073);
                                             double[] recoveredValue1078 = (double[])(recoveredValue1074);
                                             recoveredValue1072 = recoveredValue1076;
                                             recoveredValue1073 = recoveredValue1077;
                                             recoveredValue1074 = recoveredValue1078;
                                             continue looprecoveredValue1075;
                                          } else {
                                             double recoveredValue1079 = recoveredValue1074[recoveredValue1071];
                                             double recoveredValue1080 = recoveredValue1079;
                                             double recoveredValue1081 = recoveredValue154[recoveredValue1071];
                                             double recoveredValue1082 = recoveredValue1081;
                                             com.spire.presentation.packages.sprlqq recoveredValue1083 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                             com.spire.presentation.packages.sprjqq recoveredValue1084 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1083)).spr_u251E__u250F_();
                                             com.spire.presentation.packages.sprvlq recoveredValue1086 = new com.spire.presentation.packages.sprvlq((double)(recoveredValue1080), (double)(recoveredValue1082));
                                             ((com.spire.presentation.packages.sprjqq)(recoveredValue1084)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1086));
                                             int recoveredValue1087 = recoveredValue1051 + (1);
                                             double recoveredValue1088 = (double)(recoveredValue1080);
                                             double recoveredValue1089 = (double)(recoveredValue1082);
                                             double recoveredValue1090 = (double)(recoveredValue240);
                                             double recoveredValue1091 = (double)(recoveredValue241);
                                             int recoveredValue1092 = (int)(recoveredValue242);
                                             int recoveredValue1093 = (int)(recoveredValue1087);
                                             int recoveredValue1094 = (int)(recoveredValue1087);
                                             recoveredValue238 = recoveredValue1088;
                                             recoveredValue239 = recoveredValue1089;
                                             recoveredValue240 = recoveredValue1090;
                                             recoveredValue241 = recoveredValue1091;
                                             recoveredValue242 = recoveredValue1092;
                                             recoveredValue243 = recoveredValue1093;
                                             recoveredValue244 = recoveredValue1094;
                                             continue looprecoveredValue245;
                                          }
                                       }
                                       }
                                       case 1: {
                                       double recoveredValue1095 = recoveredValue99[recoveredValue1071];
                                       double recoveredValue1096 = recoveredValue1095;
                                       double recoveredValue1097 = recoveredValue154[recoveredValue1071];
                                       double recoveredValue1098 = recoveredValue1097;
                                       com.spire.presentation.packages.sprlqq recoveredValue1099 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                       com.spire.presentation.packages.sprjqq recoveredValue1100 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1099)).spr_u251E__u250F_();
                                       com.spire.presentation.packages.sprdpq recoveredValue1126 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[recoveredValue1048]) + ((2.0D * (recoveredValue99[((recoveredValue1041 + 1))]))))) / 3.0D))), (double)((((((recoveredValue154[recoveredValue1048]) + ((2.0D * (recoveredValue154[((recoveredValue1041 + 1))]))))) / 3.0D))), (double)(((((((2.0D * (recoveredValue99[((recoveredValue1041 + 1))]))) + (recoveredValue99[recoveredValue1071]))) / 3.0D))), (double)(((((((2.0D * (recoveredValue154[((recoveredValue1041 + 1))]))) + (recoveredValue154[recoveredValue1071]))) / 3.0D))), (double)(recoveredValue1096), (double)(recoveredValue1098));
                                       ((com.spire.presentation.packages.sprjqq)(recoveredValue1100)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1126));
                                       int recoveredValue1127 = recoveredValue1051 + (1);
                                       double recoveredValue1128 = (double)(recoveredValue1096);
                                       double recoveredValue1129 = (double)(recoveredValue1098);
                                       double recoveredValue1130 = (double)(recoveredValue240);
                                       double recoveredValue1131 = (double)(recoveredValue241);
                                       int recoveredValue1132 = (int)(recoveredValue242);
                                       int recoveredValue1133 = (int)(recoveredValue1127);
                                       int recoveredValue1134 = (int)(recoveredValue1127);
                                       recoveredValue238 = recoveredValue1128;
                                       recoveredValue239 = recoveredValue1129;
                                       recoveredValue240 = recoveredValue1130;
                                       recoveredValue241 = recoveredValue1131;
                                       recoveredValue242 = recoveredValue1132;
                                       recoveredValue243 = recoveredValue1133;
                                       recoveredValue244 = recoveredValue1134;
                                       continue looprecoveredValue245;
                                       }
                                       case 2: {
                                       double recoveredValue1135 = recoveredValue99[recoveredValue1071];
                                       double recoveredValue1136 = recoveredValue1135;
                                       double recoveredValue1137 = recoveredValue154[recoveredValue1071];
                                       double recoveredValue1138 = recoveredValue1137;
                                       com.spire.presentation.packages.sprlqq recoveredValue1139 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                       com.spire.presentation.packages.sprjqq recoveredValue1140 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1139)).spr_u251E__u250F_();
                                       com.spire.presentation.packages.sprdpq recoveredValue1170 = new com.spire.presentation.packages.sprdpq((double)((((((-((recoveredValue99[recoveredValue1048]))) + ((4.0D * (recoveredValue99[((recoveredValue1041 + 1))]))))) / 3.0D))), (double)((((((-((recoveredValue154[recoveredValue1048]))) + ((4.0D * (recoveredValue154[((recoveredValue1041 + 1))]))))) / 3.0D))), (double)(((((((4.0D * (recoveredValue99[((recoveredValue1041 + 2))]))) - (recoveredValue99[recoveredValue1071]))) / 3.0D))), (double)(((((((4.0D * (recoveredValue154[((recoveredValue1041 + 2))]))) - (recoveredValue154[recoveredValue1071]))) / 3.0D))), (double)((recoveredValue99[recoveredValue1071])), (double)((recoveredValue154[recoveredValue1071])));
                                       ((com.spire.presentation.packages.sprjqq)(recoveredValue1140)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1170));
                                       int recoveredValue1171 = recoveredValue1051 + (1);
                                       double recoveredValue1172 = (double)(recoveredValue1136);
                                       double recoveredValue1173 = (double)(recoveredValue1138);
                                       double recoveredValue1174 = (double)(recoveredValue240);
                                       double recoveredValue1175 = (double)(recoveredValue241);
                                       int recoveredValue1176 = (int)(recoveredValue242);
                                       int recoveredValue1177 = (int)(recoveredValue1171);
                                       int recoveredValue1178 = (int)(recoveredValue1171);
                                       recoveredValue238 = recoveredValue1172;
                                       recoveredValue239 = recoveredValue1173;
                                       recoveredValue240 = recoveredValue1174;
                                       recoveredValue241 = recoveredValue1175;
                                       recoveredValue242 = recoveredValue1176;
                                       recoveredValue243 = recoveredValue1177;
                                       recoveredValue244 = recoveredValue1178;
                                       continue looprecoveredValue245;
                                       }
                                       case 3: {
                                       com.spire.presentation.packages.sprlqq recoveredValue1179 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                       com.spire.presentation.packages.sprjqq recoveredValue1180 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1179)).spr_u251E__u250F_();
                                       com.spire.presentation.packages.sprdpq recoveredValue1220 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[recoveredValue1048]) + ((2.0D * (recoveredValue99[((recoveredValue1041 + 1))]))))) / 3.0D))), (double)((((((recoveredValue154[recoveredValue1048]) + ((2.0D * (recoveredValue154[((recoveredValue1041 + 1))]))))) / 3.0D))), (double)(((((((5.0D * (recoveredValue99[((recoveredValue1041 + 1))]))) + (recoveredValue99[((recoveredValue1041 + 2))]))) / 6.0D))), (double)(((((((5.0D * (recoveredValue154[((recoveredValue1041 + 1))]))) + (recoveredValue154[((recoveredValue1041 + 2))]))) / 6.0D))), (double)((((((recoveredValue99[((recoveredValue1041 + 1))]) + (recoveredValue99[((recoveredValue1041 + 2))]))) / 2.0D))), (double)((((((recoveredValue154[((recoveredValue1041 + 1))]) + (recoveredValue154[((recoveredValue1041 + 2))]))) / 2.0D))));
                                       ((com.spire.presentation.packages.sprjqq)(recoveredValue1180)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1220));
                                       com.spire.presentation.packages.sprlqq recoveredValue1221 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                       com.spire.presentation.packages.sprjqq recoveredValue1222 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1221)).spr_u251E__u250F_();
                                       com.spire.presentation.packages.sprdpq recoveredValue1264 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[((recoveredValue1041 + 1))]) + ((5.0D * (recoveredValue99[((recoveredValue1041 + 2))]))))) / 6.0D))), (double)((((((recoveredValue154[((recoveredValue1041 + 1))]) + ((5.0D * (recoveredValue154[((recoveredValue1041 + 2))]))))) / 6.0D))), (double)(((((((5.0D * (recoveredValue99[((recoveredValue1041 + 2))]))) + (recoveredValue99[((recoveredValue1041 + 3))]))) / 6.0D))), (double)(((((((5.0D * (recoveredValue154[((recoveredValue1041 + 2))]))) + (recoveredValue154[((recoveredValue1041 + 3))]))) / 6.0D))), (double)((((((recoveredValue99[((recoveredValue1041 + 3))]) + (recoveredValue99[((recoveredValue1041 + 2))]))) / 2.0D))), (double)((((((recoveredValue154[((recoveredValue1041 + 3))]) + (recoveredValue154[((recoveredValue1041 + 2))]))) / 2.0D))));
                                       ((com.spire.presentation.packages.sprjqq)(recoveredValue1222)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1264));
                                       double recoveredValue1265 = recoveredValue99[recoveredValue1071];
                                       double recoveredValue1266 = recoveredValue1265;
                                       double recoveredValue1267 = recoveredValue154[recoveredValue1071];
                                       double recoveredValue1268 = recoveredValue1267;
                                       com.spire.presentation.packages.sprlqq recoveredValue1269 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                       com.spire.presentation.packages.sprjqq recoveredValue1270 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1269)).spr_u251E__u250F_();
                                       com.spire.presentation.packages.sprdpq recoveredValue1298 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[((recoveredValue1041 + 2))]) + ((5.0D * (recoveredValue99[((recoveredValue1041 + 3))]))))) / 6.0D))), (double)((((((recoveredValue154[((recoveredValue1041 + 2))]) + ((5.0D * (recoveredValue154[((recoveredValue1041 + 3))]))))) / 6.0D))), (double)(((((((2.0D * (recoveredValue99[((recoveredValue1041 + 3))]))) + (recoveredValue99[recoveredValue1071]))) / 3.0D))), (double)(((((((2.0D * (recoveredValue154[((recoveredValue1041 + 3))]))) + (recoveredValue154[recoveredValue1071]))) / 3.0D))), (double)(recoveredValue1266), (double)(recoveredValue1268));
                                       ((com.spire.presentation.packages.sprjqq)(recoveredValue1270)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1298));
                                       int recoveredValue1299 = recoveredValue1051 + (1);
                                       double recoveredValue1300 = (double)(recoveredValue1266);
                                       double recoveredValue1301 = (double)(recoveredValue1268);
                                       double recoveredValue1302 = (double)(recoveredValue240);
                                       double recoveredValue1303 = (double)(recoveredValue241);
                                       int recoveredValue1304 = (int)(recoveredValue242);
                                       int recoveredValue1305 = (int)(recoveredValue1299);
                                       int recoveredValue1306 = (int)(recoveredValue1299);
                                       recoveredValue238 = recoveredValue1300;
                                       recoveredValue239 = recoveredValue1301;
                                       recoveredValue240 = recoveredValue1302;
                                       recoveredValue241 = recoveredValue1303;
                                       recoveredValue242 = recoveredValue1304;
                                       recoveredValue243 = recoveredValue1305;
                                       recoveredValue244 = recoveredValue1306;
                                       continue looprecoveredValue245;
                                       }
                                       default: {
                                       int recoveredValue1307 = (recoveredValue1041 + recoveredValue1053);
                                       int recoveredValue1308 = recoveredValue1307;
                                       com.spire.presentation.packages.sprlqq recoveredValue1309 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                       com.spire.presentation.packages.sprjqq recoveredValue1310 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1309)).spr_u251E__u250F_();
                                       com.spire.presentation.packages.sprdpq recoveredValue1350 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[recoveredValue1048]) + ((2.0D * (recoveredValue99[((recoveredValue1041 + 1))]))))) / 3.0D))), (double)((((((recoveredValue154[recoveredValue1048]) + ((2.0D * (recoveredValue154[((recoveredValue1041 + 1))]))))) / 3.0D))), (double)(((((((5.0D * (recoveredValue99[((recoveredValue1041 + 1))]))) + (recoveredValue99[((recoveredValue1041 + 2))]))) / 6.0D))), (double)(((((((5.0D * (recoveredValue154[((recoveredValue1041 + 1))]))) + (recoveredValue154[((recoveredValue1041 + 2))]))) / 6.0D))), (double)((((((recoveredValue99[((recoveredValue1041 + 1))]) + (recoveredValue99[((recoveredValue1041 + 2))]))) / 2.0D))), (double)((((((recoveredValue154[((recoveredValue1041 + 1))]) + (recoveredValue154[((recoveredValue1041 + 2))]))) / 2.0D))));
                                       ((com.spire.presentation.packages.sprjqq)(recoveredValue1310)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1350));
                                       int recoveredValue1351 = (recoveredValue1041 + 2);
                                       int recoveredValue1352 = recoveredValue1351;
                                       int recoveredValue1353 = (int)(recoveredValue1352);
                                       int recoveredValue1354 = (int)(recoveredValue1351);
                                       looprecoveredValue1355: while (true) {
                                          int recoveredValue1356 = (recoveredValue1308 - 1);
                                          if (recoveredValue1354 > recoveredValue1356) {
                                             double recoveredValue1357 = recoveredValue99[recoveredValue1071];
                                             double recoveredValue1358 = recoveredValue1357;
                                             double recoveredValue1359 = recoveredValue154[recoveredValue1071];
                                             double recoveredValue1360 = recoveredValue1359;
                                             com.spire.presentation.packages.sprlqq recoveredValue1361 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                             com.spire.presentation.packages.sprjqq recoveredValue1362 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1361)).spr_u251E__u250F_();
                                             com.spire.presentation.packages.sprdpq recoveredValue1386 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[((recoveredValue1308 - 1))]) + ((5.0D * (recoveredValue99[recoveredValue1308]))))) / 6.0D))), (double)((((((recoveredValue154[((recoveredValue1308 - 1))]) + ((5.0D * (recoveredValue154[recoveredValue1308]))))) / 6.0D))), (double)(((((((2.0D * (recoveredValue99[recoveredValue1308]))) + (recoveredValue99[recoveredValue1071]))) / 3.0D))), (double)(((((((2.0D * (recoveredValue154[recoveredValue1308]))) + (recoveredValue154[recoveredValue1071]))) / 3.0D))), (double)(recoveredValue1358), (double)(recoveredValue1360));
                                             ((com.spire.presentation.packages.sprjqq)(recoveredValue1362)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1386));
                                             int recoveredValue1387 = recoveredValue1051 + (1);
                                             double recoveredValue1388 = (double)(recoveredValue1358);
                                             double recoveredValue1389 = (double)(recoveredValue1360);
                                             double recoveredValue1390 = (double)(recoveredValue240);
                                             double recoveredValue1391 = (double)(recoveredValue241);
                                             int recoveredValue1392 = (int)(recoveredValue242);
                                             int recoveredValue1393 = (int)(recoveredValue1387);
                                             int recoveredValue1394 = (int)(recoveredValue1387);
                                             recoveredValue238 = recoveredValue1388;
                                             recoveredValue239 = recoveredValue1389;
                                             recoveredValue240 = recoveredValue1390;
                                             recoveredValue241 = recoveredValue1391;
                                             recoveredValue242 = recoveredValue1392;
                                             recoveredValue243 = recoveredValue1393;
                                             recoveredValue244 = recoveredValue1394;
                                             continue looprecoveredValue245;
                                          } else {
                                             com.spire.presentation.packages.sprlqq recoveredValue1395 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                             com.spire.presentation.packages.sprjqq recoveredValue1396 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1395)).spr_u251E__u250F_();
                                             int recoveredValue1398;
                                             double recoveredValue1399;
                                             double recoveredValue1400;
                                             double recoveredValue1401;
                                             double recoveredValue1402;
                                             double recoveredValue1403;
                                             int recoveredValue1404;
                                             double recoveredValue1405;
                                             double recoveredValue1406;
                                             double recoveredValue1407;
                                             double recoveredValue1408;
                                             double recoveredValue1409;
                                             double recoveredValue1410;
                                             double recoveredValue1411;
                                             int recoveredValue1412;
                                             double recoveredValue1413;
                                             double recoveredValue1414;
                                             double recoveredValue1415;
                                             double recoveredValue1416;
                                             double recoveredValue1417;
                                             int recoveredValue1418;
                                             double recoveredValue1419;
                                             double recoveredValue1420;
                                             double recoveredValue1421;
                                             double recoveredValue1422;
                                             int recoveredValue1423;
                                             double recoveredValue1424;
                                             double recoveredValue1425;
                                             double recoveredValue1426;
                                             double recoveredValue1427;
                                             int recoveredValue1428;
                                             double recoveredValue1429;
                                             double recoveredValue1430;
                                             int recoveredValue1431;
                                             double recoveredValue1432;
                                             com.spire.presentation.packages.sprdpq recoveredValue1433 = new com.spire.presentation.packages.sprdpq((switch (0) { default -> {
                                                recoveredValue1398 = (recoveredValue1353 - 1);
                                                recoveredValue1399 = recoveredValue99[recoveredValue1398];
                                                recoveredValue1400 = recoveredValue99[recoveredValue1353];
                                                recoveredValue1401 = (5.0D * recoveredValue1400);
                                                recoveredValue1402 = (recoveredValue1399 + recoveredValue1401);
                                                recoveredValue1403 = (recoveredValue1402 / 6.0D);
                                                recoveredValue1404 = (recoveredValue1353 - 1);
                                                recoveredValue1405 = recoveredValue154[recoveredValue1404];
                                                recoveredValue1406 = recoveredValue154[recoveredValue1353];
                                                recoveredValue1407 = (5.0D * recoveredValue1406);
                                                recoveredValue1408 = (recoveredValue1405 + recoveredValue1407);
                                                recoveredValue1409 = (recoveredValue1408 / 6.0D);
                                                recoveredValue1410 = recoveredValue99[recoveredValue1353];
                                                recoveredValue1411 = (5.0D * recoveredValue1410);
                                                recoveredValue1412 = (recoveredValue1353 + 1);
                                                recoveredValue1413 = recoveredValue99[recoveredValue1412];
                                                recoveredValue1414 = (recoveredValue1411 + recoveredValue1413);
                                                recoveredValue1415 = (recoveredValue1414 / 6.0D);
                                                recoveredValue1416 = recoveredValue154[recoveredValue1353];
                                                recoveredValue1417 = (5.0D * recoveredValue1416);
                                                recoveredValue1418 = (recoveredValue1353 + 1);
                                                recoveredValue1419 = recoveredValue154[recoveredValue1418];
                                                recoveredValue1420 = (recoveredValue1417 + recoveredValue1419);
                                                recoveredValue1421 = (recoveredValue1420 / 6.0D);
                                                recoveredValue1422 = recoveredValue99[recoveredValue1353];
                                                recoveredValue1423 = (recoveredValue1353 + 1);
                                                recoveredValue1424 = recoveredValue99[recoveredValue1423];
                                                recoveredValue1425 = (recoveredValue1422 + recoveredValue1424);
                                                recoveredValue1426 = (recoveredValue1425 / 2.0D);
                                                recoveredValue1427 = recoveredValue154[recoveredValue1353];
                                                recoveredValue1428 = (recoveredValue1353 + 1);
                                                recoveredValue1429 = recoveredValue154[recoveredValue1428];
                                                recoveredValue1430 = (recoveredValue1427 + recoveredValue1429);
                                                recoveredValue1431 = recoveredValue1353 + (1);
                                                recoveredValue1432 = (recoveredValue1430 / 2.0D);
                                                yield (double)(recoveredValue1403);
                                             } }), (double)(recoveredValue1409), (double)(recoveredValue1415), (double)(recoveredValue1421), (double)(recoveredValue1426), (double)(recoveredValue1432));
                                             ((com.spire.presentation.packages.sprjqq)(recoveredValue1396)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1433));
                                             int recoveredValue1434 = (int)(recoveredValue1431);
                                             int recoveredValue1435 = (int)(recoveredValue1431);
                                             recoveredValue1353 = recoveredValue1434;
                                             recoveredValue1354 = recoveredValue1435;
                                             continue looprecoveredValue1355;
                                          }
                                       }
                                       }
                                    }
                                 }
                              } else {
                                 int recoveredValue1436 = (recoveredValue226 + 1);
                                 int recoveredValue1437 = recoveredValue1436;
                                 switch ((int)(recoveredValue1053)) {
                                    case 0: {
                                    double recoveredValue1438 = (double)(recoveredValue238);
                                    double recoveredValue1439 = (double)(recoveredValue239);
                                    double[] recoveredValue1440 = (double[])(recoveredValue99);
                                    looprecoveredValue1441: while (true) {
                                       if (0 != 0) {
                                          double recoveredValue1442 = (double)(recoveredValue1438);
                                          double recoveredValue1443 = (double)(recoveredValue1439);
                                          double[] recoveredValue1444 = (double[])(recoveredValue1440);
                                          recoveredValue1438 = recoveredValue1442;
                                          recoveredValue1439 = recoveredValue1443;
                                          recoveredValue1440 = recoveredValue1444;
                                          continue looprecoveredValue1441;
                                       } else {
                                          double recoveredValue1445 = recoveredValue1440[recoveredValue1437];
                                          double recoveredValue1446 = recoveredValue1445;
                                          double recoveredValue1447 = recoveredValue154[recoveredValue1437];
                                          double recoveredValue1448 = recoveredValue1447;
                                          com.spire.presentation.packages.sprlqq recoveredValue1449 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                          com.spire.presentation.packages.sprjqq recoveredValue1450 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1449)).spr_u251E__u250F_();
                                          com.spire.presentation.packages.sprvlq recoveredValue1452 = new com.spire.presentation.packages.sprvlq((double)(recoveredValue1446), (double)(recoveredValue1448));
                                          ((com.spire.presentation.packages.sprjqq)(recoveredValue1450)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1452));
                                          int recoveredValue1453 = recoveredValue1051 + (1);
                                          double recoveredValue1454 = (double)(recoveredValue1446);
                                          double recoveredValue1455 = (double)(recoveredValue1448);
                                          double recoveredValue1456 = (double)(recoveredValue240);
                                          double recoveredValue1457 = (double)(recoveredValue241);
                                          int recoveredValue1458 = (int)(recoveredValue242);
                                          int recoveredValue1459 = (int)(recoveredValue1453);
                                          int recoveredValue1460 = (int)(recoveredValue1453);
                                          recoveredValue238 = recoveredValue1454;
                                          recoveredValue239 = recoveredValue1455;
                                          recoveredValue240 = recoveredValue1456;
                                          recoveredValue241 = recoveredValue1457;
                                          recoveredValue242 = recoveredValue1458;
                                          recoveredValue243 = recoveredValue1459;
                                          recoveredValue244 = recoveredValue1460;
                                          continue looprecoveredValue245;
                                       }
                                    }
                                    }
                                    case 1: {
                                    double recoveredValue1461 = recoveredValue99[recoveredValue1437];
                                    double recoveredValue1462 = recoveredValue1461;
                                    double recoveredValue1463 = recoveredValue154[recoveredValue1437];
                                    double recoveredValue1464 = recoveredValue1463;
                                    com.spire.presentation.packages.sprlqq recoveredValue1465 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                    com.spire.presentation.packages.sprjqq recoveredValue1466 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1465)).spr_u251E__u250F_();
                                    com.spire.presentation.packages.sprdpq recoveredValue1492 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[recoveredValue1048]) + ((2.0D * (recoveredValue99[((recoveredValue1041 + 1))]))))) / 3.0D))), (double)((((((recoveredValue154[recoveredValue1048]) + ((2.0D * (recoveredValue154[((recoveredValue1041 + 1))]))))) / 3.0D))), (double)(((((((2.0D * (recoveredValue99[((recoveredValue1041 + 1))]))) + (recoveredValue99[recoveredValue1437]))) / 3.0D))), (double)(((((((2.0D * (recoveredValue154[((recoveredValue1041 + 1))]))) + (recoveredValue154[recoveredValue1437]))) / 3.0D))), (double)(recoveredValue1462), (double)(recoveredValue1464));
                                    ((com.spire.presentation.packages.sprjqq)(recoveredValue1466)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1492));
                                    int recoveredValue1493 = recoveredValue1051 + (1);
                                    double recoveredValue1494 = (double)(recoveredValue1462);
                                    double recoveredValue1495 = (double)(recoveredValue1464);
                                    double recoveredValue1496 = (double)(recoveredValue240);
                                    double recoveredValue1497 = (double)(recoveredValue241);
                                    int recoveredValue1498 = (int)(recoveredValue242);
                                    int recoveredValue1499 = (int)(recoveredValue1493);
                                    int recoveredValue1500 = (int)(recoveredValue1493);
                                    recoveredValue238 = recoveredValue1494;
                                    recoveredValue239 = recoveredValue1495;
                                    recoveredValue240 = recoveredValue1496;
                                    recoveredValue241 = recoveredValue1497;
                                    recoveredValue242 = recoveredValue1498;
                                    recoveredValue243 = recoveredValue1499;
                                    recoveredValue244 = recoveredValue1500;
                                    continue looprecoveredValue245;
                                    }
                                    case 2: {
                                    double recoveredValue1501 = recoveredValue99[recoveredValue1437];
                                    double recoveredValue1502 = recoveredValue1501;
                                    double recoveredValue1503 = recoveredValue154[recoveredValue1437];
                                    double recoveredValue1504 = recoveredValue1503;
                                    com.spire.presentation.packages.sprlqq recoveredValue1505 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                    com.spire.presentation.packages.sprjqq recoveredValue1506 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1505)).spr_u251E__u250F_();
                                    com.spire.presentation.packages.sprdpq recoveredValue1536 = new com.spire.presentation.packages.sprdpq((double)((((((-((recoveredValue99[recoveredValue1048]))) + ((4.0D * (recoveredValue99[((recoveredValue1041 + 1))]))))) / 3.0D))), (double)((((((-((recoveredValue154[recoveredValue1048]))) + ((4.0D * (recoveredValue154[((recoveredValue1041 + 1))]))))) / 3.0D))), (double)(((((((4.0D * (recoveredValue99[((recoveredValue1041 + 2))]))) - (recoveredValue99[recoveredValue1437]))) / 3.0D))), (double)(((((((4.0D * (recoveredValue154[((recoveredValue1041 + 2))]))) - (recoveredValue154[recoveredValue1437]))) / 3.0D))), (double)((recoveredValue99[recoveredValue1437])), (double)((recoveredValue154[recoveredValue1437])));
                                    ((com.spire.presentation.packages.sprjqq)(recoveredValue1506)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1536));
                                    int recoveredValue1537 = recoveredValue1051 + (1);
                                    double recoveredValue1538 = (double)(recoveredValue1502);
                                    double recoveredValue1539 = (double)(recoveredValue1504);
                                    double recoveredValue1540 = (double)(recoveredValue240);
                                    double recoveredValue1541 = (double)(recoveredValue241);
                                    int recoveredValue1542 = (int)(recoveredValue242);
                                    int recoveredValue1543 = (int)(recoveredValue1537);
                                    int recoveredValue1544 = (int)(recoveredValue1537);
                                    recoveredValue238 = recoveredValue1538;
                                    recoveredValue239 = recoveredValue1539;
                                    recoveredValue240 = recoveredValue1540;
                                    recoveredValue241 = recoveredValue1541;
                                    recoveredValue242 = recoveredValue1542;
                                    recoveredValue243 = recoveredValue1543;
                                    recoveredValue244 = recoveredValue1544;
                                    continue looprecoveredValue245;
                                    }
                                    case 3: {
                                    com.spire.presentation.packages.sprlqq recoveredValue1545 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                    com.spire.presentation.packages.sprjqq recoveredValue1546 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1545)).spr_u251E__u250F_();
                                    com.spire.presentation.packages.sprdpq recoveredValue1586 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[recoveredValue1048]) + ((2.0D * (recoveredValue99[((recoveredValue1041 + 1))]))))) / 3.0D))), (double)((((((recoveredValue154[recoveredValue1048]) + ((2.0D * (recoveredValue154[((recoveredValue1041 + 1))]))))) / 3.0D))), (double)(((((((5.0D * (recoveredValue99[((recoveredValue1041 + 1))]))) + (recoveredValue99[((recoveredValue1041 + 2))]))) / 6.0D))), (double)(((((((5.0D * (recoveredValue154[((recoveredValue1041 + 1))]))) + (recoveredValue154[((recoveredValue1041 + 2))]))) / 6.0D))), (double)((((((recoveredValue99[((recoveredValue1041 + 1))]) + (recoveredValue99[((recoveredValue1041 + 2))]))) / 2.0D))), (double)((((((recoveredValue154[((recoveredValue1041 + 1))]) + (recoveredValue154[((recoveredValue1041 + 2))]))) / 2.0D))));
                                    ((com.spire.presentation.packages.sprjqq)(recoveredValue1546)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1586));
                                    com.spire.presentation.packages.sprlqq recoveredValue1587 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                    com.spire.presentation.packages.sprjqq recoveredValue1588 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1587)).spr_u251E__u250F_();
                                    com.spire.presentation.packages.sprdpq recoveredValue1630 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[((recoveredValue1041 + 1))]) + ((5.0D * (recoveredValue99[((recoveredValue1041 + 2))]))))) / 6.0D))), (double)((((((recoveredValue154[((recoveredValue1041 + 1))]) + ((5.0D * (recoveredValue154[((recoveredValue1041 + 2))]))))) / 6.0D))), (double)(((((((5.0D * (recoveredValue99[((recoveredValue1041 + 2))]))) + (recoveredValue99[((recoveredValue1041 + 3))]))) / 6.0D))), (double)(((((((5.0D * (recoveredValue154[((recoveredValue1041 + 2))]))) + (recoveredValue154[((recoveredValue1041 + 3))]))) / 6.0D))), (double)((((((recoveredValue99[((recoveredValue1041 + 3))]) + (recoveredValue99[((recoveredValue1041 + 2))]))) / 2.0D))), (double)((((((recoveredValue154[((recoveredValue1041 + 3))]) + (recoveredValue154[((recoveredValue1041 + 2))]))) / 2.0D))));
                                    ((com.spire.presentation.packages.sprjqq)(recoveredValue1588)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1630));
                                    double recoveredValue1631 = recoveredValue99[recoveredValue1437];
                                    double recoveredValue1632 = recoveredValue1631;
                                    double recoveredValue1633 = recoveredValue154[recoveredValue1437];
                                    double recoveredValue1634 = recoveredValue1633;
                                    com.spire.presentation.packages.sprlqq recoveredValue1635 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                    com.spire.presentation.packages.sprjqq recoveredValue1636 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1635)).spr_u251E__u250F_();
                                    com.spire.presentation.packages.sprdpq recoveredValue1664 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[((recoveredValue1041 + 2))]) + ((5.0D * (recoveredValue99[((recoveredValue1041 + 3))]))))) / 6.0D))), (double)((((((recoveredValue154[((recoveredValue1041 + 2))]) + ((5.0D * (recoveredValue154[((recoveredValue1041 + 3))]))))) / 6.0D))), (double)(((((((2.0D * (recoveredValue99[((recoveredValue1041 + 3))]))) + (recoveredValue99[recoveredValue1437]))) / 3.0D))), (double)(((((((2.0D * (recoveredValue154[((recoveredValue1041 + 3))]))) + (recoveredValue154[recoveredValue1437]))) / 3.0D))), (double)(recoveredValue1632), (double)(recoveredValue1634));
                                    ((com.spire.presentation.packages.sprjqq)(recoveredValue1636)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1664));
                                    int recoveredValue1665 = recoveredValue1051 + (1);
                                    double recoveredValue1666 = (double)(recoveredValue1632);
                                    double recoveredValue1667 = (double)(recoveredValue1634);
                                    double recoveredValue1668 = (double)(recoveredValue240);
                                    double recoveredValue1669 = (double)(recoveredValue241);
                                    int recoveredValue1670 = (int)(recoveredValue242);
                                    int recoveredValue1671 = (int)(recoveredValue1665);
                                    int recoveredValue1672 = (int)(recoveredValue1665);
                                    recoveredValue238 = recoveredValue1666;
                                    recoveredValue239 = recoveredValue1667;
                                    recoveredValue240 = recoveredValue1668;
                                    recoveredValue241 = recoveredValue1669;
                                    recoveredValue242 = recoveredValue1670;
                                    recoveredValue243 = recoveredValue1671;
                                    recoveredValue244 = recoveredValue1672;
                                    continue looprecoveredValue245;
                                    }
                                    default: {
                                    int recoveredValue1673 = (recoveredValue1041 + recoveredValue1053);
                                    int recoveredValue1674 = recoveredValue1673;
                                    com.spire.presentation.packages.sprlqq recoveredValue1675 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                    com.spire.presentation.packages.sprjqq recoveredValue1676 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1675)).spr_u251E__u250F_();
                                    com.spire.presentation.packages.sprdpq recoveredValue1716 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[recoveredValue1048]) + ((2.0D * (recoveredValue99[((recoveredValue1041 + 1))]))))) / 3.0D))), (double)((((((recoveredValue154[recoveredValue1048]) + ((2.0D * (recoveredValue154[((recoveredValue1041 + 1))]))))) / 3.0D))), (double)(((((((5.0D * (recoveredValue99[((recoveredValue1041 + 1))]))) + (recoveredValue99[((recoveredValue1041 + 2))]))) / 6.0D))), (double)(((((((5.0D * (recoveredValue154[((recoveredValue1041 + 1))]))) + (recoveredValue154[((recoveredValue1041 + 2))]))) / 6.0D))), (double)((((((recoveredValue99[((recoveredValue1041 + 1))]) + (recoveredValue99[((recoveredValue1041 + 2))]))) / 2.0D))), (double)((((((recoveredValue154[((recoveredValue1041 + 1))]) + (recoveredValue154[((recoveredValue1041 + 2))]))) / 2.0D))));
                                    ((com.spire.presentation.packages.sprjqq)(recoveredValue1676)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1716));
                                    int recoveredValue1717 = (recoveredValue1041 + 2);
                                    int recoveredValue1718 = recoveredValue1717;
                                    int recoveredValue1719 = (int)(recoveredValue1718);
                                    int recoveredValue1720 = (int)(recoveredValue1717);
                                    looprecoveredValue1721: while (true) {
                                       int recoveredValue1722 = (recoveredValue1674 - 1);
                                       if (recoveredValue1720 > recoveredValue1722) {
                                          double recoveredValue1723 = recoveredValue99[recoveredValue1437];
                                          double recoveredValue1724 = recoveredValue1723;
                                          double recoveredValue1725 = recoveredValue154[recoveredValue1437];
                                          double recoveredValue1726 = recoveredValue1725;
                                          com.spire.presentation.packages.sprlqq recoveredValue1727 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                          com.spire.presentation.packages.sprjqq recoveredValue1728 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1727)).spr_u251E__u250F_();
                                          com.spire.presentation.packages.sprdpq recoveredValue1752 = new com.spire.presentation.packages.sprdpq((double)((((((recoveredValue99[((recoveredValue1674 - 1))]) + ((5.0D * (recoveredValue99[recoveredValue1674]))))) / 6.0D))), (double)((((((recoveredValue154[((recoveredValue1674 - 1))]) + ((5.0D * (recoveredValue154[recoveredValue1674]))))) / 6.0D))), (double)(((((((2.0D * (recoveredValue99[recoveredValue1674]))) + (recoveredValue99[recoveredValue1437]))) / 3.0D))), (double)(((((((2.0D * (recoveredValue154[recoveredValue1674]))) + (recoveredValue154[recoveredValue1437]))) / 3.0D))), (double)(recoveredValue1724), (double)(recoveredValue1726));
                                          ((com.spire.presentation.packages.sprjqq)(recoveredValue1728)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1752));
                                          int recoveredValue1753 = recoveredValue1051 + (1);
                                          double recoveredValue1754 = (double)(recoveredValue1724);
                                          double recoveredValue1755 = (double)(recoveredValue1726);
                                          double recoveredValue1756 = (double)(recoveredValue240);
                                          double recoveredValue1757 = (double)(recoveredValue241);
                                          int recoveredValue1758 = (int)(recoveredValue242);
                                          int recoveredValue1759 = (int)(recoveredValue1753);
                                          int recoveredValue1760 = (int)(recoveredValue1753);
                                          recoveredValue238 = recoveredValue1754;
                                          recoveredValue239 = recoveredValue1755;
                                          recoveredValue240 = recoveredValue1756;
                                          recoveredValue241 = recoveredValue1757;
                                          recoveredValue242 = recoveredValue1758;
                                          recoveredValue243 = recoveredValue1759;
                                          recoveredValue244 = recoveredValue1760;
                                          continue looprecoveredValue245;
                                       } else {
                                          com.spire.presentation.packages.sprlqq recoveredValue1761 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                                          com.spire.presentation.packages.sprjqq recoveredValue1762 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1761)).spr_u251E__u250F_();
                                          int recoveredValue1764;
                                          double recoveredValue1765;
                                          double recoveredValue1766;
                                          double recoveredValue1767;
                                          double recoveredValue1768;
                                          double recoveredValue1769;
                                          int recoveredValue1770;
                                          double recoveredValue1771;
                                          double recoveredValue1772;
                                          double recoveredValue1773;
                                          double recoveredValue1774;
                                          double recoveredValue1775;
                                          double recoveredValue1776;
                                          double recoveredValue1777;
                                          int recoveredValue1778;
                                          double recoveredValue1779;
                                          double recoveredValue1780;
                                          double recoveredValue1781;
                                          double recoveredValue1782;
                                          double recoveredValue1783;
                                          int recoveredValue1784;
                                          double recoveredValue1785;
                                          double recoveredValue1786;
                                          double recoveredValue1787;
                                          double recoveredValue1788;
                                          int recoveredValue1789;
                                          double recoveredValue1790;
                                          double recoveredValue1791;
                                          double recoveredValue1792;
                                          double recoveredValue1793;
                                          int recoveredValue1794;
                                          double recoveredValue1795;
                                          double recoveredValue1796;
                                          int recoveredValue1797;
                                          double recoveredValue1798;
                                          com.spire.presentation.packages.sprdpq recoveredValue1799 = new com.spire.presentation.packages.sprdpq((switch (0) { default -> {
                                             recoveredValue1764 = (recoveredValue1719 - 1);
                                             recoveredValue1765 = recoveredValue99[recoveredValue1764];
                                             recoveredValue1766 = recoveredValue99[recoveredValue1719];
                                             recoveredValue1767 = (5.0D * recoveredValue1766);
                                             recoveredValue1768 = (recoveredValue1765 + recoveredValue1767);
                                             recoveredValue1769 = (recoveredValue1768 / 6.0D);
                                             recoveredValue1770 = (recoveredValue1719 - 1);
                                             recoveredValue1771 = recoveredValue154[recoveredValue1770];
                                             recoveredValue1772 = recoveredValue154[recoveredValue1719];
                                             recoveredValue1773 = (5.0D * recoveredValue1772);
                                             recoveredValue1774 = (recoveredValue1771 + recoveredValue1773);
                                             recoveredValue1775 = (recoveredValue1774 / 6.0D);
                                             recoveredValue1776 = recoveredValue99[recoveredValue1719];
                                             recoveredValue1777 = (5.0D * recoveredValue1776);
                                             recoveredValue1778 = (recoveredValue1719 + 1);
                                             recoveredValue1779 = recoveredValue99[recoveredValue1778];
                                             recoveredValue1780 = (recoveredValue1777 + recoveredValue1779);
                                             recoveredValue1781 = (recoveredValue1780 / 6.0D);
                                             recoveredValue1782 = recoveredValue154[recoveredValue1719];
                                             recoveredValue1783 = (5.0D * recoveredValue1782);
                                             recoveredValue1784 = (recoveredValue1719 + 1);
                                             recoveredValue1785 = recoveredValue154[recoveredValue1784];
                                             recoveredValue1786 = (recoveredValue1783 + recoveredValue1785);
                                             recoveredValue1787 = (recoveredValue1786 / 6.0D);
                                             recoveredValue1788 = recoveredValue99[recoveredValue1719];
                                             recoveredValue1789 = (recoveredValue1719 + 1);
                                             recoveredValue1790 = recoveredValue99[recoveredValue1789];
                                             recoveredValue1791 = (recoveredValue1788 + recoveredValue1790);
                                             recoveredValue1792 = (recoveredValue1791 / 2.0D);
                                             recoveredValue1793 = recoveredValue154[recoveredValue1719];
                                             recoveredValue1794 = (recoveredValue1719 + 1);
                                             recoveredValue1795 = recoveredValue154[recoveredValue1794];
                                             recoveredValue1796 = (recoveredValue1793 + recoveredValue1795);
                                             recoveredValue1797 = recoveredValue1719 + (1);
                                             recoveredValue1798 = (recoveredValue1796 / 2.0D);
                                             yield (double)(recoveredValue1769);
                                          } }), (double)(recoveredValue1775), (double)(recoveredValue1781), (double)(recoveredValue1787), (double)(recoveredValue1792), (double)(recoveredValue1798));
                                          ((com.spire.presentation.packages.sprjqq)(recoveredValue1762)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1799));
                                          int recoveredValue1800 = (int)(recoveredValue1797);
                                          int recoveredValue1801 = (int)(recoveredValue1797);
                                          recoveredValue1719 = recoveredValue1800;
                                          recoveredValue1720 = recoveredValue1801;
                                          continue looprecoveredValue1721;
                                       }
                                    }
                                    }
                                 }
                              }
                           }
                        } else {
                           double recoveredValue1802 = recoveredValue99[recoveredValue243];
                           double recoveredValue1803 = recoveredValue1802;
                           double recoveredValue1804 = recoveredValue154[recoveredValue243];
                           double recoveredValue1805 = recoveredValue1804;
                           com.spire.presentation.packages.sprlqq recoveredValue1806 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                           com.spire.presentation.packages.sprjqq recoveredValue1807 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1806)).spr_u251E__u250F_();
                           com.spire.presentation.packages.sprvlq recoveredValue1809 = new com.spire.presentation.packages.sprvlq((double)(recoveredValue1803), (double)(recoveredValue1805));
                           ((com.spire.presentation.packages.sprjqq)(recoveredValue1807)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1809));
                           int recoveredValue1810 = recoveredValue243 + (1);
                           double recoveredValue1811 = (double)(recoveredValue1803);
                           double recoveredValue1812 = (double)(recoveredValue1805);
                           double recoveredValue1813 = (double)(recoveredValue240);
                           double recoveredValue1814 = (double)(recoveredValue241);
                           int recoveredValue1815 = (int)(recoveredValue242);
                           int recoveredValue1816 = (int)(recoveredValue1810);
                           int recoveredValue1817 = (int)(recoveredValue1810);
                           recoveredValue238 = recoveredValue1811;
                           recoveredValue239 = recoveredValue1812;
                           recoveredValue240 = recoveredValue1813;
                           recoveredValue241 = recoveredValue1814;
                           recoveredValue242 = recoveredValue1815;
                           recoveredValue243 = recoveredValue1816;
                           recoveredValue244 = recoveredValue1817;
                           continue looprecoveredValue245;
                        }
                     } else {
                        byte recoveredValue1818 = recoveredValue58[recoveredValue243];
                        int recoveredValue1819 = (recoveredValue1818 & 255);
                        com.spire.presentation.packages.sprujq recoveredValue1820 = com.spire.presentation.packages.sprujq.spr_u2020_;
                        byte recoveredValue1821 = ((com.spire.presentation.packages.sprujq)(recoveredValue1820)).spr_u2540_();
                        int recoveredValue1822 = (recoveredValue1821 & 255);
                        int recoveredValue1823 = (recoveredValue1819 & recoveredValue1822);
                        double recoveredValue1872;
                        double recoveredValue1873;
                        double recoveredValue1874;
                        double recoveredValue1875;
                        int recoveredValue1876;
                        joinrecoveredValue1824: {
                  if (recoveredValue1823 != 0) {
                           double recoveredValue1825 = recoveredValue99[recoveredValue243];
                           double recoveredValue1826 = recoveredValue1825;
                           double recoveredValue1827 = recoveredValue154[recoveredValue243];
                           double recoveredValue1828 = recoveredValue1827;
                           double recoveredValue1829 = recoveredValue1826;
                           double recoveredValue1830 = recoveredValue1828;
                           com.spire.presentation.packages.sprlqq recoveredValue1831 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                           com.spire.presentation.packages.sprjqq recoveredValue1832 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1831)).spr_u251E__u250F_();
                           com.spire.presentation.packages.sprhtq recoveredValue1834 = new com.spire.presentation.packages.sprhtq((double)(recoveredValue1826), (double)(recoveredValue1828));
                           ((com.spire.presentation.packages.sprjqq)(recoveredValue1832)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1834));
                           recoveredValue1872 = (double)(recoveredValue1826);
                  recoveredValue1873 = (double)(recoveredValue1828);
                  recoveredValue1874 = (double)(recoveredValue1829);
                  recoveredValue1875 = (double)(recoveredValue1830);
                  recoveredValue1876 = (int)(recoveredValue243);
                           break joinrecoveredValue1824;
                        } else {
                           int recoveredValue1836 = recoveredValue1[recoveredValue227];
                           int recoveredValue1837 = (recoveredValue1836 & 65535);
                           byte recoveredValue1838 = recoveredValue58[recoveredValue1837];
                           int recoveredValue1839 = (recoveredValue1838 & 255);
                           com.spire.presentation.packages.sprujq recoveredValue1840 = com.spire.presentation.packages.sprujq.spr_u2020_;
                           byte recoveredValue1841 = ((com.spire.presentation.packages.sprujq)(recoveredValue1840)).spr_u2540_();
                           int recoveredValue1842 = (recoveredValue1841 & 255);
                           int recoveredValue1843 = (recoveredValue1839 & recoveredValue1842);
                           if (recoveredValue1843 == 0) {
                              double recoveredValue1844 = recoveredValue99[recoveredValue243];
                              double recoveredValue1845 = recoveredValue1844;
                              double recoveredValue1846 = recoveredValue154[recoveredValue243];
                              double recoveredValue1847 = recoveredValue1846;
                              double recoveredValue1848 = recoveredValue1845;
                              double recoveredValue1849 = recoveredValue1847;
                              com.spire.presentation.packages.sprlqq recoveredValue1850 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                              com.spire.presentation.packages.sprjqq recoveredValue1851 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1850)).spr_u251E__u250F_();
                              com.spire.presentation.packages.sprhtq recoveredValue1853 = new com.spire.presentation.packages.sprhtq((double)(recoveredValue1845), (double)(recoveredValue1847));
                              ((com.spire.presentation.packages.sprjqq)(recoveredValue1851)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1853));
                              recoveredValue1872 = (double)(recoveredValue1845);
                  recoveredValue1873 = (double)(recoveredValue1847);
                  recoveredValue1874 = (double)(recoveredValue1848);
                  recoveredValue1875 = (double)(recoveredValue1849);
                  recoveredValue1876 = (int)(recoveredValue243);
                              break joinrecoveredValue1824;
                           } else {
                              int recoveredValue1855 = recoveredValue1[recoveredValue227];
                              int recoveredValue1856 = (recoveredValue1855 & 65535);
                              double recoveredValue1857 = recoveredValue99[recoveredValue1856];
                              double recoveredValue1858 = recoveredValue1857;
                              int recoveredValue1859 = recoveredValue1[recoveredValue227];
                              int recoveredValue1860 = (recoveredValue1859 & 65535);
                              double recoveredValue1861 = recoveredValue154[recoveredValue1860];
                              double recoveredValue1862 = recoveredValue1861;
                              double recoveredValue1863 = recoveredValue1858;
                              double recoveredValue1864 = recoveredValue1862;
                              com.spire.presentation.packages.sprlqq recoveredValue1865 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
                              com.spire.presentation.packages.sprjqq recoveredValue1866 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1865)).spr_u251E__u250F_();
                              com.spire.presentation.packages.sprhtq recoveredValue1868 = new com.spire.presentation.packages.sprhtq((double)(recoveredValue1858), (double)(recoveredValue1862));
                              ((com.spire.presentation.packages.sprjqq)(recoveredValue1866)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1868));
                              int recoveredValue1869 = (recoveredValue243 - 1);
                              int recoveredValue1870 = recoveredValue1869;
                              recoveredValue1872 = (double)(recoveredValue1858);
                  recoveredValue1873 = (double)(recoveredValue1862);
                  recoveredValue1874 = (double)(recoveredValue1863);
                  recoveredValue1875 = (double)(recoveredValue1864);
                  recoveredValue1876 = (int)(recoveredValue1870);
                              break joinrecoveredValue1824;
                           }
                        }
                        }
                        int recoveredValue1877 = 1;
                        int recoveredValue1878 = recoveredValue1876 + (1);
                        double recoveredValue1879 = (double)(recoveredValue1872);
                        double recoveredValue1880 = (double)(recoveredValue1873);
                        double recoveredValue1881 = (double)(recoveredValue1874);
                        double recoveredValue1882 = (double)(recoveredValue1875);
                        int recoveredValue1883 = (int)(recoveredValue1877);
                        int recoveredValue1884 = (int)(recoveredValue1878);
                        int recoveredValue1885 = (int)(recoveredValue1878);
                        recoveredValue238 = recoveredValue1879;
                        recoveredValue239 = recoveredValue1880;
                        recoveredValue240 = recoveredValue1881;
                        recoveredValue241 = recoveredValue1882;
                        recoveredValue242 = recoveredValue1883;
                        recoveredValue243 = recoveredValue1884;
                        recoveredValue244 = recoveredValue1885;
                        continue looprecoveredValue245;
                     }
                  }
               }
            }
            }
            int recoveredValue1892 = recoveredValue1[recoveredValue227];
            int recoveredValue1893 = (recoveredValue1892 & 65535);
            int recoveredValue1894 = recoveredValue1893;
            com.spire.presentation.packages.sprlqq recoveredValue1895 = ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u233C__u224B_();
            com.spire.presentation.packages.sprjqq recoveredValue1896 = ((com.spire.presentation.packages.sprlqq)(recoveredValue1895)).spr_u251E__u250F_();
            int recoveredValue1898;
            com.spire.presentation.packages.sprgnq recoveredValue1899 = new com.spire.presentation.packages.sprgnq((switch (0) { default -> {
               recoveredValue1898 = recoveredValue227 + (1);
               yield (double)(recoveredValue1888);
            } }), (double)(recoveredValue1889));
            ((com.spire.presentation.packages.sprjqq)(recoveredValue1896)).spr_u2593__u252D_((com.spire.presentation.packages.sprcla)(recoveredValue1899));
            double recoveredValue1900 = (double)(recoveredValue1886);
            double recoveredValue1901 = (double)(recoveredValue1887);
            int recoveredValue1902 = (int)(recoveredValue1894);
            int recoveredValue1903 = (int)(recoveredValue1898);
            int recoveredValue1904 = (int)(recoveredValue1898);
            recoveredValue224 = recoveredValue1900;
            recoveredValue225 = recoveredValue1901;
            recoveredValue226 = recoveredValue1902;
            recoveredValue227 = recoveredValue1903;
            recoveredValue228 = recoveredValue1904;
            continue looprecoveredValue229;
         }
      }
      }
      long recoveredValue1909 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u25A6_();
      long recoveredValue1910 = recoveredValue1909;
      long recoveredValue1911 = ((com.spire.presentation.packages.spratq)(this)).spr_u257B__u00A7_();
      long recoveredValue1912 = (recoveredValue1911 & 4294967295L);
      long recoveredValue1913 = (arg3 & 4294967295L);
      long recoveredValue1914 = (recoveredValue1912 + recoveredValue1913);
      ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue1914));
      long recoveredValue1915 = (recoveredValue1910 & 4294967295L);
      long recoveredValue1916 = ((com.spire.presentation.packages.spratq)(this)).spr_u257B__u00A7_();
      long recoveredValue1917 = (recoveredValue1916 & 4294967295L);
      long recoveredValue1918 = (arg3 & 4294967295L);
      long recoveredValue1919 = (recoveredValue1917 + recoveredValue1918);
      long recoveredValue1920 = (recoveredValue1915 - recoveredValue1919);
      int recoveredValue1921 = (int)(recoveredValue1920);
      byte[] recoveredValue1922 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2046__u2514_((int)(recoveredValue1921));
      byte[] recoveredValue1923 = recoveredValue1922;
      com.spire.presentation.packages.sprqyq recoveredValue1928 = new com.spire.presentation.packages.sprqyq((com.spire.presentation.packages.sprelq)((((com.spire.presentation.packages.spratq)(this)).spr_u2531__u00AC_())), (com.spire.presentation.packages.sprver)((new com.spire.presentation.packages.sprdfr((int)(arg1)))), (byte[])(recoveredValue1923));
      ((com.spire.presentation.packages.sprqxq)(arg2)).spr_u2516__u2538_((com.spire.presentation.packages.sprqyq)(recoveredValue1928));
      return;
   }
}
