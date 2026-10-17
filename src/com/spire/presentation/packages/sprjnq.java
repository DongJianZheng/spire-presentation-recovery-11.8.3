package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class sprjnq extends sprxjq {
   private byte[] spr_u2020_;
   private sprtyo<String, sprxqq> spr_u2026_;
   private sprtyo<Integer, ArrayList> spr_u203C_;
   public static final String spr_u201D_ = "name";
   public static final String spr_u2031_ = "name";

   public void spr_u00B6__u252D_/* $VF was: spr¶┭ */(sprjnq sprjnq) {
      if (sprjnq.spr_u25A4__u252E_/* $VF was: spr▤┮ */() != null) {
         Iterator a;
         Iterator iterator1 = a = sprjnq.spr_u25A4__u252E_/* $VF was: spr▤┮ */().spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator();

         while (iterator1.hasNext()) {
            sprxqq ax = (sprxqq)a.next();
            iterator1 = a;
            this.spr_u2525__u252E_/* $VF was: spr┥┮ */(ax.spr_u2020_, ax.spr_u2026_, ax.spr_u201D_, ax.spr_u2018_, ax.spr_u203C_, true);
         }
      }
   }

   public String spr_u2579__u252E_/* $VF was: spr╹┮ */(sprwsq sprwsq) {
      if (!this.spr_u203C_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(sprwsq.spr_u2585__u252E_/* $VF was: spr▅┮ */(sprwsq))) {
         return null;
      }

      ArrayList a;
      Iterator iterator = (a = this.spr_u203C_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprwsq.spr_u2585__u252E_/* $VF was: spr▅┮ */(sprwsq))).iterator();

      while (iterator.hasNext()) {
         sprxqq ax;
         if (((ax = (sprxqq)iterator.next()).spr_u201D_ & 65535) == sprpbr.spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u246B__u252C_/* $VF was: spr⑫┬ */()
            && ((ax.spr_u2020_ & 65535) == spreqq.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */() || (ax.spr_u2020_ & 65535) == spreqq.spr_u2020_.spr_u2540_/* $VF was: spr╀ */())) {
            return ax.spr_u203C_;
         }
      }

      return ((sprxqq)a.get(0)).spr_u203C_;
   }

   public sprjnq(sprxsq sprxsq) {
      super(sprxsq);
      this.spr_u2026_ = new sprtyo<>();
      this.spr_u203C_ = new sprtyo<>();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u2547__u252E_/* $VF was: spr╇┮ */(sprinq sprinq) {
      byte[] abyte1 = new byte[(int)this.spr_u2031__u2013_/* $VF was: spr‱– */()];
      boolean flag = true;
      this.spr_u2020_ = abyte1;

      label217: {
         label216: {
            label215: {
               label214: {
                  label213: {
                     try {
                        sprinq.spr_u233C__u252D_/* $VF was: spr⌼┭ */(this.spr_u257B__u00A7_/* $VF was: spr╻§ */() & 4294967295L);
                     } catch (Exception exception23) {
                        exception23.printStackTrace();

                        try {
                           sprinq = sprinq;
                           break label213;
                        } catch (Exception exception22) {
                           exception22.printStackTrace();
                           break label214;
                        }
                     }

                     sprinq = sprinq;
                  }

                  try {
                     byte[] a;
                     System.arraycopy(a = sprinq.spr_u2046__u2514_/* $VF was: spr⁆└ */((int)(this.spr_u2031__u2013_/* $VF was: spr‱– */() & 4294967295L)), 0, this.spr_u2020_, 0, a.length);
                     break label215;
                  } catch (Exception exception21) {
                     exception21.printStackTrace();
                  }
               }

               try {
                  sprinq = sprinq;
                  break label216;
               } catch (Exception exception20) {
                  exception20.printStackTrace();
                  break label217;
               }
            }

            sprinq = sprinq;
         }

         try {
            sprinq.spr_u233C__u252D_/* $VF was: spr⌼┭ */(this.spr_u257B__u00A7_/* $VF was: spr╻§ */() & 4294967295L);
         } catch (Exception exception5) {
            exception5.printStackTrace();
         }
      }

      int j1 = 0;
      int i = 0;

      sprjnq sprjnq;
      label221: {
         label198: {
            try {
               sprinq.spr_u201C__u2514_/* $VF was: spr“└ */();
            } catch (Exception exception19) {
               exception19.printStackTrace();

               try {
                  sprinq = sprinq;
                  break label198;
               } catch (Exception exception18) {
                  sprjnq = this;
                  exception18.printStackTrace();
                  break label221;
               }
            }

            sprinq = sprinq;
         }

         try {
            j1 = sprinq.spr_u201C__u2514_/* $VF was: spr“└ */();
         } catch (Exception exception17) {
            sprjnq = this;
            exception17.printStackTrace();
            break label221;
         }

         sprjnq = this;
      }

      sprjnq.spr_u2026_ = new sprtyo<>();

      try {
         i = sprinq.spr_u201C__u2514_/* $VF was: spr“└ */();
      } catch (Exception exception4) {
         exception4.printStackTrace();
      }

      int a;
      for (int k1 = a = 0; k1 < (j1 & 65535); k1 = ++a) {
         sprxqq sprxqq = new sprxqq(null);

         label184: {
            label183: {
               label182: {
                  label181: {
                     label180: {
                        label179: {
                           label178: {
                              label177: {
                                 try {
                                    sprxqq.spr_u201D_ = sprinq.spr_u201C__u2514_/* $VF was: spr“└ */();
                                 } catch (Exception exception16) {
                                    exception16.printStackTrace();

                                    try {
                                       sprxqq = sprxqq;
                                       break label177;
                                    } catch (Exception exception15) {
                                       exception15.printStackTrace();
                                       break label178;
                                    }
                                 }

                                 sprxqq = sprxqq;
                              }

                              try {
                                 sprxqq.spr_u2018_ = sprinq.spr_u201C__u2514_/* $VF was: spr“└ */();
                                 break label179;
                              } catch (Exception exception14) {
                                 exception14.printStackTrace();
                              }
                           }

                           try {
                              sprxqq = sprxqq;
                              break label180;
                           } catch (Exception exception13) {
                              exception13.printStackTrace();
                              break label181;
                           }
                        }

                        sprxqq = sprxqq;
                     }

                     try {
                        sprxqq.spr_u2020_ = sprinq.spr_u201C__u2514_/* $VF was: spr“└ */();
                        break label182;
                     } catch (Exception exception12) {
                        exception12.printStackTrace();
                     }
                  }

                  try {
                     sprxqq = sprxqq;
                     break label183;
                  } catch (Exception exception11) {
                     exception11.printStackTrace();
                     break label184;
                  }
               }

               sprxqq = sprxqq;
            }

            try {
               sprxqq.spr_u2026_ = sprinq.spr_u201C__u2514_/* $VF was: spr“└ */();
            } catch (Exception exception3) {
               exception3.printStackTrace();
            }
         }

         int k = 0;

         try {
            k = sprinq.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
         } catch (Exception exception2) {
            exception2.printStackTrace();
         }

         int l = 0;

         try {
            l = sprinq.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
         } catch (Exception exception1) {
            exception1.printStackTrace();
         }

         String s = "ISO-8859-1";
         if ((sprxqq.spr_u201D_ & 65535) == sprhoq.spr_u2031_.spr_u2540_/* $VF was: spr╀ */()) {
            s = sprjtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rx\u001e!I:\u001ai");
         } else if ((sprxqq.spr_u201D_ & 65535) != sprhoq.spr_u201C_.spr_u2540_/* $VF was: spr╀ */()) {
            if ((sprxqq.spr_u201D_ & 65535) == sprhoq.spr_u2020_.spr_u2540_/* $VF was: spr╀ */()) {
               s = sprkpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("mp~))2za");
            } else {
               if ((sprxqq.spr_u201D_ & 65535) != sprhoq.spr_u203C_.spr_u2540_/* $VF was: spr╀ */()) {
                  String s1 = sprjtba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "o\u0017y\u0014hXb\u0017xX~\u001dm\u001c,\u0016m\u0015i\u000b,\u001ec\n,\u0003<\u0005,\b`\u0019x\u001ec\na"
                  );
                  Object[] aobject = new Object[1];
                  flag = true;
                  aobject[0] = sprxqq.spr_u201D_;
                  spronq.spr_u2020__u252C_/* $VF was: spr†┬ */(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject));
                  continue;
               }

               if ((sprxqq.spr_u2018_ & 65535) == 0) {
                  s = sprjtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r\u007fUm\u000bo\u0011e");
               } else if ((sprxqq.spr_u2018_ & 65535) == 1) {
                  s = sprkpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("MKK55(2,25Q[W56");
               } else if ((sprxqq.spr_u2018_ & 65535) == 2) {
                  s = "ISO-8859-1";
               }
            }
         }

         long i1 = 0L;

         label224: {
            label147: {
               label146: {
                  label145: {
                     label144: {
                        try {
                           i1 = sprinq.spr_u25A6_/* $VF was: spr▦ */();
                        } catch (Exception exception10) {
                           exception10.printStackTrace();

                           try {
                              sprinq = sprinq;
                              break label144;
                           } catch (Exception exception9) {
                              exception9.printStackTrace();
                              break label145;
                           }
                        }

                        sprinq = sprinq;
                     }

                     try {
                        sprinq.spr_u233C__u252D_/* $VF was: spr⌼┭ */((this.spr_u257B__u00A7_/* $VF was: spr╻§ */() & 4294967295L) + (i & 65535) + l);
                        break label146;
                     } catch (Exception exception8) {
                        exception8.printStackTrace();
                     }
                  }

                  try {
                     sprxqq = sprxqq;
                     break label147;
                  } catch (Exception exception7) {
                     sprjnq = this;
                     exception7.printStackTrace();
                     break label224;
                  }
               }

               sprxqq = sprxqq;
            }

            try {
               sprxqq.spr_u203C_ = sprinq.spr_u2242__u252D_/* $VF was: spr≂┭ */(k, s, true);
            } catch (Exception exception6) {
               sprjnq = this;
               exception6.printStackTrace();
               break label224;
            }

            sprjnq = this;
         }

         sprjnq.spr_u232D__u252E_/* $VF was: spr⌭┮ */(sprxqq, true);

         try {
            sprinq.spr_u233C__u252D_/* $VF was: spr⌼┭ */(i1);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      super.spr_u2547__u252E_/* $VF was: spr╇┮ */(sprinq);
   }

   public sprjnq(sprelq sprelq, long i, long j, long k) {
      super(sprelq, i, j, k);
      this.spr_u203C_ = new sprtyo<>();
      byte[] abyte = new byte[(int)this.spr_u2031__u2013_/* $VF was: spr‱– */()];
      boolean flag = true;
      this.spr_u2020_ = abyte;
      spreen a = sprelq.spr_u25A7__u252E_/* $VF was: spr▧┮ */().spr_u2514__u252D_/* $VF was: spr└┭ */().spr_u2545__u252D_/* $VF was: spr╅┭ */();
      long ax = a.spr_u25A6_/* $VF was: spr▦ */();
      a.spr_u25CF__u2501_/* $VF was: spr●━ */(j);
      a.spr_u2586__u00AC_/* $VF was: spr▆¬ */(this.spr_u2020_, 0, (int)(k & 4294967295L));
      a.spr_u25CF__u2501_/* $VF was: spr●━ */(ax);
      a.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   public void spr_uFEFF__u2014__u252D_/* $VF was: spr﻿—┭ */(sprwsq sprwsq, String s) {
      this.spr_u2504__u252D_/* $VF was: spr┄┭ */(sprwsq.spr_u2540_/* $VF was: spr╀ */(), s, true);
      this.spr_u21AE__u252E_/* $VF was: spr↮┮ */(sprwsq.spr_u2540_/* $VF was: spr╀ */(), s, true);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u232E__u252E_/* $VF was: spr⌮┮ */(byte[][] abyte, long[] along, long[] along1) {
      if (this.spr_u2447__u252E_/* $VF was: spr⑇┮ */()) {
         sprpdja sprpdja = new sprpdja();
         boolean flag1 = false /* VF: Semaphore variable */;

         sprpdja sprpdjax;
         label268: {
            try {
               flag1 = true;
               sprmnq a = new sprmnq(sprpdja, true);
               boolean flag2 = false /* VF: Semaphore variable */;

               try {
                  flag2 = true;
                  boolean ax = false;
                  String axx;
                  if ((axx = this.spr_u2579__u252E_/* $VF was: spr╹┮ */(sprwsq.spr_u2031_)) == null) {
                     axx = this.spr_u2579__u252E_/* $VF was: spr╹┮ */(sprwsq.spr_uFE3B_);
                  }

                  String axxx;
                  if (axx == null && (axxx = this.spr_u2579__u252E_/* $VF was: spr╹┮ */(sprwsq.spr_u2023_)) != null && axxx.length() > 7 && axxx.charAt(6) == '+') {
                     axx = axxx.substring(7);
                     ax = true;
                  }

                  if (axx == null) {
                     axx = sprlzia.spr_u25A8__u2326__uFEFF__u2014_/* $VF was: spr▨⌦﻿— */().toString();
                  }

                  this.spr_u2504__u252D_/* $VF was: spr┄┭ */(sprwsq.spr_u203C_.spr_u2540_/* $VF was: spr╀ */(), axx, ax);
                  this.spr_u2504__u252D_/* $VF was: spr┄┭ */(sprwsq.spr_uFE3B_.spr_u2540_/* $VF was: spr╀ */(), axx, ax);
                  this.spr_u2504__u252D_/* $VF was: spr┄┭ */(sprwsq.spr_u00AE_.spr_u2540_/* $VF was: spr╀ */(), sprkpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("V}cmhyv"), ax);
                  this.spr_u2504__u252D_/* $VF was: spr┄┭ */(sprwsq.spr_u2031_.spr_u2540_/* $VF was: spr╀ */(), axx, ax);
                  this.spr_u2504__u252D_/* $VF was: spr┄┭ */(sprwsq.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */(), sprjtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u001d~\u000be\u0017bX=V="), ax);
                  this.spr_u2504__u252D_/* $VF was: spr┄┭ */(sprwsq.spr_u2023_.spr_u2540_/* $VF was: spr╀ */(), axx.replace(" ", ""), ax);
                  this.spr_u21AE__u252E_/* $VF was: spr↮┮ */(sprwsq.spr_uFE3B_.spr_u2540_/* $VF was: spr╀ */(), axx, ax);
                  this.spr_u21AE__u252E_/* $VF was: spr↮┮ */(sprwsq.spr_u00AE_.spr_u2540_/* $VF was: spr╀ */(), sprkpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("V}cmhyv"), ax);
                  this.spr_u21AE__u252E_/* $VF was: spr↮┮ */(sprwsq.spr_u203C_.spr_u2540_/* $VF was: spr╀ */(), axx, ax);
                  this.spr_u21AE__u252E_/* $VF was: spr↮┮ */(sprwsq.spr_u2031_.spr_u2540_/* $VF was: spr╀ */(), axx, ax);
                  this.spr_u21AE__u252E_/* $VF was: spr↮┮ */(sprwsq.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */(), sprjtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u001d~\u000be\u0017bX=V="), ax);
                  this.spr_u21AE__u252E_/* $VF was: spr↮┮ */(sprwsq.spr_u2023_.spr_u2540_/* $VF was: spr╀ */(), axx.replace(" ", ""), ax);
                  ArrayList arraylist = new ArrayList();
                  Iterator axxxx;
                  Iterator iterator1 = axxxx = this.spr_u2026_.spr_u257C__u00AC_/* $VF was: spr╼¬ */().iterator();

                  while (iterator1.hasNext()) {
                     String s2 = (String)axxxx.next();
                     if ((this.spr_u2026_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s2).spr_u201D_ & 65535) == sprhoq.spr_u203C_.spr_u2540_/* $VF was: spr╀ */()) {
                        iterator1 = axxxx;
                     } else {
                        arraylist.add(s2);
                        iterator1 = axxxx;
                     }
                  }

                  Collections.sort(arraylist);
                  int k = 0;
                  int l = 12;
                  int i = 6;
                  a.spr_u251B__u2517_/* $VF was: spr┛┗ */(0);
                  a.spr_u251B__u2517_/* $VF was: spr┛┗ */(arraylist.size());
                  a.spr_u251B__u2517_/* $VF was: spr┛┗ */(l * arraylist.size() + i);
                  int axxxxx = 0;

                  for (int i1 = axxxxx; i1 < arraylist.size(); i1 = ++axxxxx) {
                     sprxqq axxxxxx;
                     if ((axxxxxx = this.spr_u2026_.spr_u2447__u00A9_/* $VF was: spr⑇© */((String)arraylist.get(axxxxx))).spr_u203C_ == null) {
                        axxxxxx.spr_u203C_ = axx;
                     }

                     a.spr_u251B__u2517_/* $VF was: spr┛┗ */(axxxxxx.spr_u201D_);
                     a.spr_u251B__u2517_/* $VF was: spr┛┗ */(axxxxxx.spr_u2018_);
                     a.spr_u251B__u2517_/* $VF was: spr┛┗ */(axxxxxx.spr_u2020_);
                     a.spr_u251B__u2517_/* $VF was: spr┛┗ */(axxxxxx.spr_u2026_);
                     if ((axxxxxx.spr_u201D_ & 65535) == sprhoq.spr_u2020_.spr_u2540_/* $VF was: spr╀ */() || (axxxxxx.spr_u201D_ & 65535) == sprhoq.spr_u2031_.spr_u2540_/* $VF was: spr╀ */()) {
                        a.spr_u251B__u2517_/* $VF was: spr┛┗ */(axxxxxx.spr_u203C_.length() * 2);
                        a.spr_u251B__u2517_/* $VF was: spr┛┗ */(k);
                        k += axxxxxx.spr_u203C_.length() * 2;
                     } else if ((axxxxxx.spr_u201D_ & 65535) != sprhoq.spr_u203C_.spr_u2540_/* $VF was: spr╀ */()) {
                        a.spr_u251B__u2517_/* $VF was: spr┛┗ */(axxxxxx.spr_u203C_.length());
                        a.spr_u251B__u2517_/* $VF was: spr┛┗ */(k);
                        k += axxxxxx.spr_u203C_.length();
                     }
                  }

                  for (int j1 = axxxxx = 0; j1 < arraylist.size(); j1 = ++axxxxx) {
                     sprxqq sprxqqx;
                     if (((sprxqqx = this.spr_u2026_.spr_u2447__u00A9_/* $VF was: spr⑇© */((String)arraylist.get(axxxxx))).spr_u201D_ & 65535) == sprhoq.spr_u2020_.spr_u2540_/* $VF was: spr╀ */()
                        )
                      {
                        a.spr_u2512__u252D_/* $VF was: spr┒┭ */(sprxqqx.spr_u203C_, sprkpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("mp~))2za"));
                     } else if ((sprxqqx.spr_u201D_ & 65535) == sprhoq.spr_u2031_.spr_u2540_/* $VF was: spr╀ */()) {
                        a.spr_u2512__u252D_/* $VF was: spr┒┭ */(sprxqqx.spr_u203C_, sprjtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rx\u001e!I:\u001ai"));
                     } else if ((sprxqqx.spr_u201D_ & 65535) != sprhoq.spr_u203C_.spr_u2540_/* $VF was: spr╀ */()
                        && (sprxqqx.spr_u201D_ & 65535) == sprhoq.spr_u201C_.spr_u2540_/* $VF was: spr╀ */()) {
                        a.spr_u2512__u252D_/* $VF was: spr┒┭ */(sprxqqx.spr_u203C_, sprkpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("EKGQM"));
                     }
                  }

                  this.spr_u215E__u252E_/* $VF was: spr⅞┮ */(a, sprpdja, abyte, along, along1);
                  flag2 = false;
               } finally {
                  if (flag2) {
                     if (a != null) {
                        a.dispose();
                     }
                  }
               }

               if (a != null) {
                  sprpdjax = sprpdja;
                  a.dispose();
                  flag1 = false;
                  break label268;
               }

               flag1 = false;
            } finally {
               if (flag1) {
                  if (sprpdja != null) {
                     sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                  }
               }
            }

            sprpdjax = sprpdja;
         }

         if (sprpdjax != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            return;
         }
      } else {
         super.spr_u232E__u252E_/* $VF was: spr⌮┮ */(abyte, along, along1);
      }
   }

   public void spr_u2503__u252E_/* $VF was: spr┃┮ */(String s) {
      this.spr_u2026_.clear();
      this.spr_u203C_.clear();
      this.spr_uFEFF__u2014__u252D_/* $VF was: spr﻿—┭ */(sprwsq.spr_uFE3B_, s);
      this.spr_uFEFF__u2014__u252D_/* $VF was: spr﻿—┭ */(sprwsq.spr_u2031_, s);
      this.spr_uFEFF__u2014__u252D_/* $VF was: spr﻿—┭ */(sprwsq.spr_u2023_, s.replace(" ", ""));
      this.spr_u2122__u252E_/* $VF was: spr™┮ */(true);
   }

   public spryyq spr_uFE3B__u252D_/* $VF was: spr︻┭ */(sprwsq sprwsq) {
      if (!this.spr_u203C_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(sprwsq.spr_u2585__u252E_/* $VF was: spr▅┮ */(sprwsq))) {
         return null;
      }

      spryyq spryyq = new spryyq();
      ArrayList arraylist = this.spr_u203C_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprwsq.spr_u2585__u252E_/* $VF was: spr▅┮ */(sprwsq));
      sprtyo sprtyo = new sprtyo();

      for (Object __recoveredObject520 : arraylist) { sprxqq sprxqq = (sprxqq)__recoveredObject520;
         if (!sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(sprxqq.spr_u2022__u252D_/* $VF was: spr•┭ */(sprxqq))) {
            sprtyo.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprxqq.spr_u2022__u252D_/* $VF was: spr•┭ */(sprxqq), "");
            if ((sprxqq.spr_u201D_ & 65535) == sprpbr.spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u246B__u252C_/* $VF was: spr⑫┬ */()) {
               spryyq.spr_u2528__u252C_/* $VF was: spr┨┬ */(sprxqq.spr_u203C_, sprxqq.spr_u2020_ & 65535);
            }
         }
      }

      return spryyq;
   }

   public sprtyo<String, sprxqq> spr_u25A4__u252E_/* $VF was: spr▤┮ */() {
      return this.spr_u2026_;
   }

   private void spr_u2504__u252D_(int nameId, String storedString, boolean replaceIfExists) {
      this.spr_u2525__u252E_(spreqq.spr_u00B6_.spr_u2540_() & '\uffff', nameId, sprhoq.spr_u2020_.spr_u2540_() & '\uffff', sprloq.spr_u2018_.spr_u2540_() & '\uffff', storedString, (boolean)replaceIfExists);
   }

   private void spr_u21AE__u252E_(int nameId, String storedString, boolean replaceIfExists) {
      this.spr_u2525__u252E_(sprykq.spr_u21AE_.spr_u2540_() & '\uffff', nameId, sprhoq.spr_u201C_.spr_u2540_() & '\uffff', sprsqq.spr_uFEFF__u2014_.spr_u2540_() & '\uffff', storedString, (boolean)replaceIfExists);
   }

   private void spr_u2525__u252E_(int languageId, int nameId, int platformId, int platformSpecificId, String storedString, boolean replaceIfExists) {
      sprxqq a = new sprxqq((sprklq)null);
      a.spr_u2020_ = languageId;
      a.spr_u2026_ = nameId;
      a.spr_u201D_ = platformId;
      a.spr_u2018_ = platformSpecificId;
      a.spr_u203C_ = storedString;
      this.spr_u232D__u252E_(a, (boolean)replaceIfExists);
   }
   private void spr_u232D__u252E_(sprxqq winNameRecord, boolean replaceIfExists) {
      String key = sprxqq.spr_u2022__u252D_(winNameRecord);
      if (this.spr_u2026_.spr_u215F__u00AC_(key)) {
         if (replaceIfExists) {
            this.spr_u2026_.spr_u250F__u00A9_(key);
            this.spr_u2026_.spr_u2545__u00AC_(key, winNameRecord);
         }
      } else {
         this.spr_u2026_.spr_u2545__u00AC_(key, winNameRecord);
      }
      if (!this.spr_u203C_.spr_u215F__u00AC_(winNameRecord.spr_u2026_)) {
         this.spr_u203C_.spr_u2545__u00AC_(winNameRecord.spr_u2026_, new ArrayList());
      }
      sprovja.spr_u25D0__u2444__uFEFF__u2014_(
         (ArrayList)this.spr_u203C_.spr_u2447__u00A9_(winNameRecord.spr_u2026_),
         winNameRecord
      );
   }

}
