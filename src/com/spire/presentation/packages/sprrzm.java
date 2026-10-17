package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprrzm extends FilterInputStream implements sprpo {
   private final boolean spr_u21A1_;
   private final int spr_u2328_;
   private final byte[][] spr_u2031_;

   public com.spire.presentation.packages.sprrvm spr_u252A__u2502_(com.spire.presentation.packages.sprmfn arg0) throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.sprmfn)(arg0)).spr_u257A__u21C6_();
      int recoveredValue1 = recoveredValue0;
      if (recoveredValue0 >= 1) {
         com.spire.presentation.packages.sprrzm recoveredValue5 = new com.spire.presentation.packages.sprrzm((java.io.InputStream)(arg0), (int)(recoveredValue1), (boolean)((this.spr_u21A1_)), (byte[][])((this.spr_u2031_)));
         com.spire.presentation.packages.sprrvm recoveredValue6 = ((com.spire.presentation.packages.sprrzm)(recoveredValue5)).spr_u2581__u21C6_();
         return (com.spire.presentation.packages.sprrvm)(recoveredValue6);
      } else {
         com.spire.presentation.packages.sprrvm recoveredValue8 = new com.spire.presentation.packages.sprrvm((int)(0));
         return (com.spire.presentation.packages.sprrvm)(recoveredValue8);
      }
   }

   

   public sprgbf spr_u2536__u2502_/* $VF was: spr┶│ */(sprrvm sprrvm) throws IOException {
      sprgbf[] asprgbf1 = new sprgbf[sprrvm.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprgbf[] asprgbf = asprgbf1;

      int i;
      for (int j = i = 0; j != asprgbf.length; j = ++i) {
         sprco sprco;
         if (!((sprco = sprrvm.spr_u2534_/* $VF was: spr┴ */(i)) instanceof sprgbf)) {
            throw new sprign(
               new StringBuilder()
                  .insert(0, sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("o=q=u$tsu1p6y':6t0u&t'\u007f!\u007f7::tsy<t n!o0n6~sX\u001aNsI\u0007H\u001aT\u0014 s"))
                  .append(sprco.getClass())
                  .toString()
            );
         }

         asprgbf[i] = (sprgbf)sprco;
      }

      return new sprwwm(asprgbf);
   }

   

   public sprxgf spr_u2505__u2502_/* $VF was: spr┅│ */(int i, int j, boolean k, sprmfn sprmfn) throws IOException {
      if (!k) {
         byte[] abyte = sprmfn.spr_u21C7_/* $VF was: spr⇇ */();
         return sprnvm.spr_u06E9__u2503_/* $VF was: spr۩┃ */(i, j, abyte);
      } else {
         sprrvm sprrvm = this.spr_u252A__u2502_/* $VF was: spr┪│ */(sprmfn);
         return sprnvm.spr_u25A6__u2502_/* $VF was: spr▦│ */(i, j, sprrvm);
      }
   }

   public sproug spr_u21A1__u2502_/* $VF was: spr↡│ */(sprrvm sprrvm) throws IOException {
      sproug[] asproug1 = new sproug[sprrvm.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sproug[] asproug = asproug1;

      int i;
      for (int j = i = 0; j != asproug.length; j = ++i) {
         sprco sprco;
         if (!((sprco = sprrvm.spr_u2534_/* $VF was: spr┴ */(i)) instanceof sproug)) {
            throw new sprign(
               new StringBuilder()
                  .insert(0, sprccb.spr_u2156__u201C_/* $VF was: spr⅖“ */("p9n9j kwj5o2f#%2k4j\"k#`%`3%>kwf8k$q%p4q2awJ\u0014Q\u0012QwV\u0003W\u001eK\u0010?w"))
                  .append(sprco.getClass())
                  .toString()
            );
         }

         asproug[i] = (sproug)sprco;
      }

      return new sprfwm(asproug);
   }

   public void spr_u21A0__u00A9_/* $VF was: spr↠© */(byte[] abyte) throws IOException {
      if (sprkqe.spr_u2542__u201D_/* $VF was: spr╂” */(this, abyte, 0, abyte.length) != abyte.length) {
         throw new EOFException(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016U\u0015:6t0u&t'\u007f!\u007f7::tsw:~7v6:<|su1p6y'"));
      }
   }

   public sprxgf spr_u203C__u222B_/* $VF was: spr‼∫ */(int i, int j, int k) throws IOException {
      sprmfn sprmfn = new sprmfn(this, k, this.spr_u2328_);
      if (0 == (i & 224)) {
         return spr_u232B__u2502_/* $VF was: spr⌫│ */(j, sprmfn, this.spr_u2031_);
      }

      int l = i & 192;
      if (0 != l) {
         boolean flag = (i & 32) != 0;
         return this.spr_u2505__u2502_/* $VF was: spr┅│ */(l, j, flag, sprmfn);
      }

      switch (j) {
         case 3:

            return this.spr_u2536__u2502_/* $VF was: spr┶│ */(this.spr_u252A__u2502_/* $VF was: spr┪│ */(sprmfn));
         case 4:
            return this.spr_u21A1__u2502_/* $VF was: spr↡│ */(this.spr_u252A__u2502_/* $VF was: spr┪│ */(sprmfn));
         case 5:
         case 6:
         case 7:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         default:
            throw new IOException(
               new StringBuilder()
                  .insert(0, sprccb.spr_u2156__u201C_/* $VF was: spr⅖“ */("p9n9j kwq6bw"))
                  .append(j)
                  .append(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */(":6t0u&t'\u007f!\u007f7"))
                  .toString()
            );
         case 8:
            return sprcan.spr_u2018__u2503_/* $VF was: spr‘┃ */(this.spr_u252A__u2502_/* $VF was: spr┪│ */(sprmfn)).spr_uFE34__u2502_/* $VF was: spr︴│ */();
         case 16:
            if (sprmfn.spr_u257A__u21C6_/* $VF was: spr╺⇆ */() < 1) {
               return sprcan.spr_u2031_;
            } else {
               if (this.spr_u21A1_) {
                  return new sprdcn(sprmfn.spr_u21C7_/* $VF was: spr⇇ */());
               }

               return sprcan.spr_u2018__u2503_/* $VF was: spr‘┃ */(this.spr_u252A__u2502_/* $VF was: spr┪│ */(sprmfn));
            }
         case 17:
            return sprcan.spr_u2595__u2502_/* $VF was: spr▕│ */(this.spr_u252A__u2502_/* $VF was: spr┪│ */(sprmfn));
      }
   }

   

   public sprrvm spr_u2581__u21C6_/* $VF was: spr▁⇆ */() throws IOException {
      sprxgf sprxgf = this.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
      if (null == sprxgf) {
         return new sprrvm(0);
      }

      sprrvm sprrvm = new sprrvm();

      do {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprxgf);
      } while ((sprxgf = this.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) != null);

      return sprrvm;
   }

   

   public sprxgf spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */() throws IOException {
      int i;
      if ((i = this.read()) <= 0) {
         if (i == 0) {
            throw new IOException(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("&t6b#\u007f0n6~s\u007f=~~u570u=n6t'isw2h8\u007f!"));
         } else {
            return null;
         }
      } else {
         int j = spr_u2586__u21C6_/* $VF was: spr▆⇆ */(this, i);
         int k;
         if ((k = this.spr_u2526__u222B_/* $VF was: spr┦∫ */()) >= 0) {
            try {
               return this.spr_u203C__u222B_/* $VF was: spr‼∫ */(i, j, k);
            } catch (IllegalArgumentException illegalargumentexception) {
               throw new sprign(sprccb.spr_u2156__u201C_/* $VF was: spr⅖“ */("4j%w\"u#`3%$q%`6hwa2q2f#`3"), illegalargumentexception);
            }
         } else {
            if (0 == (i & 32)) {
               throw new IOException(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("s=~6|:t:n67?\u007f=}'rsj!s>s's%\u007fs\u007f=y<~:t4:6t0u&t'\u007f!\u007f7"));
            }

            sprozm sprozm = new sprozm(this, this.spr_u2328_);
            sprden sprden = new sprden(sprozm, this.spr_u2328_, this.spr_u2031_);
            int l = i & 192;
            if (0 != l) {
               return sprden.spr_u257D__u2502_/* $VF was: spr╽│ */(l, j);
            }

            switch (j) {
               case 3:

                  return sprrfn.spr_u2538__u2502_/* $VF was: spr┸│ */(sprden);
               case 4:
                  return sproxm.spr_u2538__u2502_/* $VF was: spr┸│ */(sprden);
               case 5:
               case 6:
               case 7:
               case 9:
               case 10:
               case 11:
               case 12:
               case 13:
               case 14:
               case 15:
               default:
                  throw new IOException(sprccb.spr_u2156__u201C_/* $VF was: spr⅖“ */("p9n9j kwG\u0012Wwj5o2f#%2k4j\"k#`%`3"));
               case 8:
                  return sprpcn.spr_u2538__u2502_/* $VF was: spr┸│ */(sprden);
               case 16:
                  return sprdfn.spr_u2538__u2502_/* $VF was: spr┸│ */(sprden);
               case 17:
                  return sprccn.spr_u2538__u2502_/* $VF was: spr┸│ */(sprden);
            }
         }
      }
   }

   public int spr_u2526__u222B_/* $VF was: spr┦∫ */() throws IOException {
      return spr_u258F__u2501_/* $VF was: spr▏━ */(this, this.spr_u2328_, false);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static sprxgf spr_u232B__u2502_/* $VF was: spr⌫│ */(int i, sprmfn sprmfn, byte[][] abyte) throws IOException {
      label253: {
         label252: {
            label251: {
               label250: {
                  label249: {
                     label248: {
                        label247: {
                           label246: {
                              label245: {
                                 label244: {
                                    label243: {
                                       label242: {
                                          label241: {
                                             label240: {
                                                label239: {
                                                   label238: {
                                                      label237: {
                                                         label236: {
                                                            label235: {
                                                               label234: {
                                                                  label233: {
                                                                     label255: {
                                                                        try {
                                                                           switch (i) {
                                                                              case 1:
                                                                                 break;
                                                                              case 2:
                                                                                 break label233;
                                                                              case 3:
                                                                                 return sprgbf.spr_u2557__u222D_/* $VF was: spr╗∭ */(sprmfn.spr_u21C7_/* $VF was: spr⇇ */());
                                                                              case 4:
                                                                                 break label234;
                                                                              case 5:
                                                                                 break label235;
                                                                              case 6:
                                                                                 break label236;
                                                                              case 7:
                                                                                 break label237;
                                                                              case 8:
                                                                              case 9:
                                                                              case 11:
                                                                              case 15:
                                                                              case 16:
                                                                              case 17:
                                                                              case 29:
                                                                              default:
                                                                                 break label255;
                                                                              case 10:
                                                                                 break label238;
                                                                              case 12:
                                                                                 break label239;
                                                                              case 13:
                                                                                 break label240;
                                                                              case 14:
                                                                              case 31:
                                                                              case 32:
                                                                              case 33:
                                                                              case 34:
                                                                              case 35:
                                                                              case 36:
                                                                                 break label241;
                                                                              case 18:
                                                                                 break label242;
                                                                              case 19:
                                                                                 break label243;
                                                                              case 20:
                                                                                 break label244;
                                                                              case 21:
                                                                                 break label245;
                                                                              case 22:
                                                                                 break label246;
                                                                              case 23:
                                                                                 break label247;
                                                                              case 24:
                                                                                 break label248;
                                                                              case 25:
                                                                                 break label249;
                                                                              case 26:
                                                                                 break label250;
                                                                              case 27:
                                                                                 break label251;
                                                                              case 28:
                                                                                 break label252;
                                                                              case 30:
                                                                                 break label253;
                                                                           }
                                                                        } catch (IllegalArgumentException illegalargumentexception24) {
                                                                           throw new sprign(illegalargumentexception24.getMessage(), illegalargumentexception24);
                                                                        } catch (IllegalStateException illegalstateexception24) {
                                                                           throw new sprign(illegalstateexception24.getMessage(), illegalstateexception24);
                                                                        }

                                                                        sprmfn sprmfnx;
                                                                        try {
                                                                           sprmfnx = sprmfn;
                                                                        } catch (IllegalArgumentException illegalargumentexception21) {
                                                                           throw new sprign(illegalargumentexception21.getMessage(), illegalargumentexception21);
                                                                        } catch (IllegalStateException illegalstateexception21) {
                                                                           throw new sprign(illegalstateexception21.getMessage(), illegalstateexception21);
                                                                        }

                                                                        while (true) {
                                                                           try {
                                                                              if (true) {
                                                                                 return sprbxm.spr_u2557__u222D_/* $VF was: spr╗∭ */(
                                                                                    spr_u2121__u2502_/* $VF was: spr℡│ */(sprmfnx, abyte)
                                                                                 );
                                                                              }
                                                                           } catch (IllegalArgumentException illegalargumentexception23) {
                                                                              throw new sprign(
                                                                                 illegalargumentexception23.getMessage(), illegalargumentexception23
                                                                              );
                                                                           } catch (IllegalStateException illegalstateexception23) {
                                                                              throw new sprign(illegalstateexception23.getMessage(), illegalstateexception23);
                                                                           }
                                                                        }
                                                                     }

                                                                     try {
                                                                        throw new IOException(
                                                                           new StringBuilder()
                                                                              .insert(0, sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("o=q=u$tsn2}s"))
                                                                              .append(i)
                                                                              .append(sprccb.spr_u2156__u201C_/* $VF was: spr⅖“ */("%2k4j\"k#`%`3"))
                                                                              .toString()
                                                                        );
                                                                     } catch (IllegalArgumentException illegalargumentexception22) {
                                                                        throw new sprign(illegalargumentexception22.getMessage(), illegalargumentexception22);
                                                                     } catch (IllegalStateException illegalstateexception22) {
                                                                        throw new sprign(illegalstateexception22.getMessage(), illegalstateexception22);
                                                                     }
                                                                  }

                                                                  try {
                                                                     return sprktm.spr_u2557__u222D_/* $VF was: spr╗∭ */(sprmfn.spr_u21C7_/* $VF was: spr⇇ */());
                                                                  } catch (IllegalArgumentException illegalargumentexception20) {
                                                                     throw new sprign(illegalargumentexception20.getMessage(), illegalargumentexception20);
                                                                  } catch (IllegalStateException illegalstateexception20) {
                                                                     throw new sprign(illegalstateexception20.getMessage(), illegalstateexception20);
                                                                  }
                                                               }

                                                               try {
                                                                  return sproug.spr_u2557__u222D_/* $VF was: spr╗∭ */(sprmfn.spr_u21C7_/* $VF was: spr⇇ */());
                                                               } catch (IllegalArgumentException illegalargumentexception19) {
                                                                  throw new sprign(illegalargumentexception19.getMessage(), illegalargumentexception19);
                                                               } catch (IllegalStateException illegalstateexception19) {
                                                                  throw new sprign(illegalstateexception19.getMessage(), illegalstateexception19);
                                                               }
                                                            }

                                                            try {
                                                               return sprfan.spr_u2557__u222D_/* $VF was: spr╗∭ */(sprmfn.spr_u21C7_/* $VF was: spr⇇ */());
                                                            } catch (IllegalArgumentException illegalargumentexception18) {
                                                               throw new sprign(illegalargumentexception18.getMessage(), illegalargumentexception18);
                                                            } catch (IllegalStateException illegalstateexception18) {
                                                               throw new sprign(illegalstateexception18.getMessage(), illegalstateexception18);
                                                            }
                                                         }

                                                         try {
                                                            return sprlem.spr_u222B__u232D_/* $VF was: spr∫⌭ */(spr_u2121__u2502_/* $VF was: spr℡│ */(sprmfn, abyte), true);
                                                         } catch (IllegalArgumentException illegalargumentexception17) {
                                                            throw new sprign(illegalargumentexception17.getMessage(), illegalargumentexception17);
                                                         } catch (IllegalStateException illegalstateexception17) {
                                                            throw new sprign(illegalstateexception17.getMessage(), illegalstateexception17);
                                                         }
                                                      }

                                                      try {
                                                         return sprtwm.spr_u2557__u222D_/* $VF was: spr╗∭ */(sprmfn.spr_u21C7_/* $VF was: spr⇇ */());
                                                      } catch (IllegalArgumentException illegalargumentexception16) {
                                                         throw new sprign(illegalargumentexception16.getMessage(), illegalargumentexception16);
                                                      } catch (IllegalStateException illegalstateexception16) {
                                                         throw new sprign(illegalstateexception16.getMessage(), illegalstateexception16);
                                                      }
                                                   }

                                                   try {
                                                      return sprqvg.spr_u222B__u232D_/* $VF was: spr∫⌭ */(spr_u2121__u2502_/* $VF was: spr℡│ */(sprmfn, abyte), true);
                                                   } catch (IllegalArgumentException illegalargumentexception15) {
                                                      throw new sprign(illegalargumentexception15.getMessage(), illegalargumentexception15);
                                                   } catch (IllegalStateException illegalstateexception15) {
                                                      throw new sprign(illegalstateexception15.getMessage(), illegalstateexception15);
                                                   }
                                                }

                                                try {
                                                   return sprkgn.spr_u2557__u222D_/* $VF was: spr╗∭ */(sprmfn.spr_u21C7_/* $VF was: spr⇇ */());
                                                } catch (IllegalArgumentException illegalargumentexception14) {
                                                   throw new sprign(illegalargumentexception14.getMessage(), illegalargumentexception14);
                                                } catch (IllegalStateException illegalstateexception14) {
                                                   throw new sprign(illegalstateexception14.getMessage(), illegalstateexception14);
                                                }
                                             }

                                             try {
                                                return sprjzm.spr_u222B__u232D_/* $VF was: spr∫⌭ */(sprmfn.spr_u21C7_/* $VF was: spr⇇ */(), false);
                                             } catch (IllegalArgumentException illegalargumentexception13) {
                                                throw new sprign(illegalargumentexception13.getMessage(), illegalargumentexception13);
                                             } catch (IllegalStateException illegalstateexception13) {
                                                throw new sprign(illegalstateexception13.getMessage(), illegalstateexception13);
                                             }
                                          }

                                          try {
                                             throw new IOException(
                                                new StringBuilder()
                                                   .insert(0, sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("o=i&j#u!n6~sn2}s"))
                                                   .append(i)
                                                   .append(sprccb.spr_u2156__u201C_/* $VF was: spr⅖“ */("%2k4j\"k#`%`3"))
                                                   .toString()
                                             );
                                          } catch (IllegalArgumentException illegalargumentexception12) {
                                             throw new sprign(illegalargumentexception12.getMessage(), illegalargumentexception12);
                                          } catch (IllegalStateException illegalstateexception12) {
                                             throw new sprign(illegalstateexception12.getMessage(), illegalstateexception12);
                                          }
                                       }

                                       try {
                                          return sprhan.spr_u2557__u222D_/* $VF was: spr╗∭ */(sprmfn.spr_u21C7_/* $VF was: spr⇇ */());
                                       } catch (IllegalArgumentException illegalargumentexception11) {
                                          throw new sprign(illegalargumentexception11.getMessage(), illegalargumentexception11);
                                       } catch (IllegalStateException illegalstateexception11) {
                                          throw new sprign(illegalstateexception11.getMessage(), illegalstateexception11);
                                       }
                                    }

                                    try {
                                       return sprpfn.spr_u2557__u222D_/* $VF was: spr╗∭ */(sprmfn.spr_u21C7_/* $VF was: spr⇇ */());
                                    } catch (IllegalArgumentException illegalargumentexception10) {
                                       throw new sprign(illegalargumentexception10.getMessage(), illegalargumentexception10);
                                    } catch (IllegalStateException illegalstateexception10) {
                                       throw new sprign(illegalstateexception10.getMessage(), illegalstateexception10);
                                    }
                                 }

                                 try {
                                    return sprwfn.spr_u2557__u222D_/* $VF was: spr╗∭ */(sprmfn.spr_u21C7_/* $VF was: spr⇇ */());
                                 } catch (IllegalArgumentException illegalargumentexception9) {
                                    throw new sprign(illegalargumentexception9.getMessage(), illegalargumentexception9);
                                 } catch (IllegalStateException illegalstateexception9) {
                                    throw new sprign(illegalstateexception9.getMessage(), illegalstateexception9);
                                 }
                              }

                              try {
                                 return sprxcn.spr_u2557__u222D_/* $VF was: spr╗∭ */(sprmfn.spr_u21C7_/* $VF was: spr⇇ */());
                              } catch (IllegalArgumentException illegalargumentexception8) {
                                 throw new sprign(illegalargumentexception8.getMessage(), illegalargumentexception8);
                              } catch (IllegalStateException illegalstateexception8) {
                                 throw new sprign(illegalstateexception8.getMessage(), illegalstateexception8);
                              }
                           }

                           try {
                              return sprupm.spr_u2557__u222D_/* $VF was: spr╗∭ */(sprmfn.spr_u21C7_/* $VF was: spr⇇ */());
                           } catch (IllegalArgumentException illegalargumentexception7) {
                              throw new sprign(illegalargumentexception7.getMessage(), illegalargumentexception7);
                           } catch (IllegalStateException illegalstateexception7) {
                              throw new sprign(illegalstateexception7.getMessage(), illegalstateexception7);
                           }
                        }

                        try {
                           return sprgen.spr_u2557__u222D_/* $VF was: spr╗∭ */(sprmfn.spr_u21C7_/* $VF was: spr⇇ */());
                        } catch (IllegalArgumentException illegalargumentexception6) {
                           throw new sprign(illegalargumentexception6.getMessage(), illegalargumentexception6);
                        } catch (IllegalStateException illegalstateexception6) {
                           throw new sprign(illegalstateexception6.getMessage(), illegalstateexception6);
                        }
                     }

                     try {
                        return sprjfn.spr_u2557__u222D_/* $VF was: spr╗∭ */(sprmfn.spr_u21C7_/* $VF was: spr⇇ */());
                     } catch (IllegalArgumentException illegalargumentexception5) {
                        throw new sprign(illegalargumentexception5.getMessage(), illegalargumentexception5);
                     } catch (IllegalStateException illegalstateexception5) {
                        throw new sprign(illegalstateexception5.getMessage(), illegalstateexception5);
                     }
                  }

                  try {
                     return spruwm.spr_u2557__u222D_/* $VF was: spr╗∭ */(sprmfn.spr_u21C7_/* $VF was: spr⇇ */());
                  } catch (IllegalArgumentException illegalargumentexception4) {
                     throw new sprign(illegalargumentexception4.getMessage(), illegalargumentexception4);
                  } catch (IllegalStateException illegalstateexception4) {
                     throw new sprign(illegalstateexception4.getMessage(), illegalstateexception4);
                  }
               }

               try {
                  return sprpan.spr_u2557__u222D_/* $VF was: spr╗∭ */(sprmfn.spr_u21C7_/* $VF was: spr⇇ */());
               } catch (IllegalArgumentException illegalargumentexception3) {
                  throw new sprign(illegalargumentexception3.getMessage(), illegalargumentexception3);
               } catch (IllegalStateException illegalstateexception3) {
                  throw new sprign(illegalstateexception3.getMessage(), illegalstateexception3);
               }
            }

            try {
               return sprwzm.spr_u2557__u222D_/* $VF was: spr╗∭ */(sprmfn.spr_u21C7_/* $VF was: spr⇇ */());
            } catch (IllegalArgumentException illegalargumentexception2) {
               throw new sprign(illegalargumentexception2.getMessage(), illegalargumentexception2);
            } catch (IllegalStateException illegalstateexception2) {
               throw new sprign(illegalstateexception2.getMessage(), illegalstateexception2);
            }
         }

         try {
            return sprian.spr_u2557__u222D_/* $VF was: spr╗∭ */(sprmfn.spr_u21C7_/* $VF was: spr⇇ */());
         } catch (IllegalArgumentException illegalargumentexception1) {
            throw new sprign(illegalargumentexception1.getMessage(), illegalargumentexception1);
         } catch (IllegalStateException illegalstateexception1) {
            throw new sprign(illegalstateexception1.getMessage(), illegalstateexception1);
         }
      }

      try {
         return sprfcn.spr_u2580__u2502_/* $VF was: spr▀│ */(spr_u21C6__u2502_/* $VF was: spr⇆│ */(sprmfn));
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new sprign(illegalargumentexception.getMessage(), illegalargumentexception);
      } catch (IllegalStateException illegalstateexception) {
         throw new sprign(illegalstateexception.getMessage(), illegalstateexception);
      }
   }

   

   public int spr_u2589__u222B_/* $VF was: spr▉∫ */() {
      return this.spr_u2328_;
   }

   public static int spr_u2586__u21C6_/* $VF was: spr▆⇆ */(InputStream inputstream, int i) throws IOException {
      int j;
      if ((j = i & 31) == 31) {
         int k;
         if ((k = inputstream.read()) < 31) {
            if (k < 0) {
               throw new EOFException(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016U\u0015:5u&t7::t s7\u007fsn2}sl2v&\u007f}"));
            }

            throw new IOException(sprccb.spr_u2156__u201C_/* $VF was: spr⅖“ */("4j%w\"u#`3%$q%`6hw(wm>b?%#d0%9p:g2ww9w6f%1j\"k3"));
         }

         j = k & 127;
         if (0 == j) {
            throw new IOException(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("y<h!o#n6~si'h6{>:~::t%{?s7:;s4rsn2}st&w1\u007f!:5u&t7"));
         }

         int l = k;

         while ((l & 128) != 0) {
            if (j >>> 24 != 0) {
               throw new IOException(sprccb.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q6bwk\"h5`%%:j%`wq?d9%d4wg>q$"));
            }

            j <<= 7;
            if ((k = inputstream.read()) < 0) {
               throw new EOFException(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016U\u0015:5u&t7::t s7\u007fsn2}sl2v&\u007f}"));
            }

            j |= k & 127;
            l = k;
         }
      }

      return j;
   }

   public static int spr_u258F__u2501_/* $VF was: spr▏━ */(InputStream inputstream, int i, boolean j) throws IOException {
      int k = inputstream.read();
      if (0 == k >>> 7) {
         return k;
      }

      if (128 == k) {
         return -1;
      }

      if (k < 0) {
         throw new EOFException(sprccb.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0018Cwc8p9awr?`9%;`9b#mw`/u2f#`3"));
      }

      if (255 == k) {
         throw new IOException(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("s=l2v:~sv<t4:5u!ws~6|:t:n67?\u007f=}'rs*+\\\u0015"));
      }

      int l = k & 127;
      int i1 = 0;
      k = 0;

      int j1;
      while ((j1 = inputstream.read()) >= 0) {
         if (k >>> 23 != 0) {
            throw new IOException(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("?u=}s|<h>:7\u007f5s=s'\u007f~v6t4n;:>u!\u007fsn;{=:`+sx:n "));
         }

         int k1 = k << 8;
         i1++;
         k = k1 + j1;
         if (i1 >= l) {
            if (k >= i && !j) {
               throw new IOException(
                  new StringBuilder()
                     .insert(0, sprccb.spr_u2156__u201C_/* $VF was: spr⅖“ */("4j%w\"u#`3%$q%`6hw(wj\"qwj1%5j\"k3vwi2k0q?%1j\"k3?w"))
                     .append(k)
                     .append(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */(":m's"))
                     .append(i)
                     .toString()
               );
            }

            return k;
         }
      }

      throw new EOFException(sprccb.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0018Cwc8p9aww2d3l9bwi2k0q?"));
   }

   

   private static byte[] spr_u2121__u2502_(sprmfn arg0, byte[][] arg1) throws IOException {
      int var2;
      if ((var2 = arg0.spr_u257A__u21C6_()) >= arg1.length) {
         return arg0.spr_u21C7_();
      } else {
         byte[] var3;
         if ((var3 = arg1[var2]) == null) {
            byte[] var10002 = new byte[var2];
            boolean var10004 = true;
            var3 = arg1[var2] = var10002;
         }

         arg0.spr_u2547__u2502_(var3);
         return var3;
      }
   }

   private static char[] spr_u21C6__u2502_(com.spire.presentation.packages.sprmfn arg0) throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.sprmfn)(arg0)).spr_u257A__u21C6_();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (recoveredValue1 & 1);
      if (!(0 == recoveredValue2)) {
         java.io.IOException recoveredValue6 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprccb.spr_u2156__u201C_((java.lang.String)(("h6i1j%h2awG\u001aU\u0004q%l9bw`9f8a>k0%2k4j\"k#`%`3"))))));
         throw recoveredValue6;
      }
      int recoveredValue7 = (recoveredValue1 / 2);
      char[] recoveredValue8 = new char[recoveredValue7];
      char[] recoveredValue9 = recoveredValue8;
      int recoveredValue10 = 0;
      byte[] recoveredValue11 = new byte[8];
      byte[] recoveredValue12 = recoveredValue11;
      int recoveredValue13 = (int)(recoveredValue1);
      int recoveredValue14 = (int)(recoveredValue10);
      int recoveredValue15 = (int)(recoveredValue1);
      looprecoveredValue16: while (true) {
         if (recoveredValue15 < 8) {
            if (recoveredValue13 <= 0) {
               int recoveredValue17 = ((com.spire.presentation.packages.sprmfn)(arg0)).spr_u257A__u21C6_();
               if (0 != recoveredValue17) {
                  java.lang.IllegalStateException recoveredValue19 = new java.lang.IllegalStateException();
                  throw recoveredValue19;
               } else {
                  int recoveredValue20 = recoveredValue9.length;
                  if (!(recoveredValue20 == recoveredValue14)) {
                     java.lang.IllegalStateException recoveredValue22 = new java.lang.IllegalStateException();
                     throw recoveredValue22;
                  }
                  return (char[])(recoveredValue9);
               }
            } else {
               int recoveredValue23 = com.spire.presentation.packages.sprkqe.spr_u2542__u201D_((java.io.InputStream)(arg0), (byte[])(recoveredValue12), (int)(0), (int)(recoveredValue13));
               if (!(recoveredValue23 == recoveredValue13)) {
                  java.io.EOFException recoveredValue27 = new java.io.EOFException((java.lang.String)((com.spire.presentation.packages.sprccb.spr_u2156__u201C_((java.lang.String)(("@\u0018Cw`9f8p9q2w2awl9%:l3a;`wj1%\u0015H\u0007V#w>k0"))))));
                  throw recoveredValue27;
               }
               int recoveredValue28 = 0;
               int recoveredValue29 = (int)(recoveredValue14);
               int recoveredValue30 = (int)(recoveredValue28);
               looprecoveredValue31: while (true) {
                  byte recoveredValue32 = recoveredValue12[recoveredValue30];
                  int recoveredValue33 = (recoveredValue32 << 8);
                  int recoveredValue34 = recoveredValue30 + (1);
                  int recoveredValue35 = recoveredValue33;
                  byte recoveredValue36 = recoveredValue12[recoveredValue34];
                  int recoveredValue37 = (recoveredValue36 & 255);
                  int recoveredValue38 = recoveredValue34 + (1);
                  int recoveredValue39 = recoveredValue37;
                  int recoveredValue40 = (recoveredValue35 | recoveredValue39);
                  int recoveredValue41 = recoveredValue29 + (1);
                  char recoveredValue42 = (char)(recoveredValue40);
                  recoveredValue9[recoveredValue29] = recoveredValue42;
                  if (recoveredValue38 < recoveredValue13) {
                     int recoveredValue43 = (int)(recoveredValue41);
                     int recoveredValue44 = (int)(recoveredValue38);
                     recoveredValue29 = recoveredValue43;
                     recoveredValue30 = recoveredValue44;
                     continue looprecoveredValue31;
                  } else {
                     int recoveredValue45 = ((com.spire.presentation.packages.sprmfn)(arg0)).spr_u257A__u21C6_();
                     if (0 != recoveredValue45) {
                        java.lang.IllegalStateException recoveredValue47 = new java.lang.IllegalStateException();
                        throw recoveredValue47;
                     } else {
                        int recoveredValue48 = recoveredValue9.length;
                        if (!(recoveredValue48 == recoveredValue41)) {
                           java.lang.IllegalStateException recoveredValue50 = new java.lang.IllegalStateException();
                           throw recoveredValue50;
                        }
                        return (char[])(recoveredValue9);
                     }
                  }
               }
            }
         } else {
            int recoveredValue51 = com.spire.presentation.packages.sprkqe.spr_u2542__u201D_((java.io.InputStream)(arg0), (byte[])(recoveredValue12), (int)(0), (int)(8));
            if (!(recoveredValue51 == 8)) {
               java.io.EOFException recoveredValue55 = new java.io.EOFException((java.lang.String)((com.spire.presentation.packages.sprdfj.spr_u2156__u201C_((java.lang.String)(("_\u001c\\s\u007f=y<o=n6h6~ss=:>s7~?\u007fsu5:\u0011W\u0003I'h:t4"))))));
               throw recoveredValue55;
            }
            byte recoveredValue56 = recoveredValue12[0];
            int recoveredValue57 = (recoveredValue56 << 8);
            byte recoveredValue58 = recoveredValue12[1];
            int recoveredValue59 = (recoveredValue58 & 255);
            int recoveredValue60 = (recoveredValue57 | recoveredValue59);
            char recoveredValue61 = (char)(recoveredValue60);
            recoveredValue9[recoveredValue14] = recoveredValue61;
            int recoveredValue62 = (recoveredValue14 + 1);
            byte recoveredValue63 = recoveredValue12[2];
            int recoveredValue64 = (recoveredValue63 << 8);
            byte recoveredValue65 = recoveredValue12[3];
            int recoveredValue66 = (recoveredValue65 & 255);
            int recoveredValue67 = (recoveredValue64 | recoveredValue66);
            char recoveredValue68 = (char)(recoveredValue67);
            recoveredValue9[recoveredValue62] = recoveredValue68;
            int recoveredValue69 = (recoveredValue14 + 2);
            byte recoveredValue70 = recoveredValue12[4];
            int recoveredValue71 = (recoveredValue70 << 8);
            byte recoveredValue72 = recoveredValue12[5];
            int recoveredValue73 = (recoveredValue72 & 255);
            int recoveredValue74 = (recoveredValue71 | recoveredValue73);
            char recoveredValue75 = (char)(recoveredValue74);
            recoveredValue9[recoveredValue69] = recoveredValue75;
            int recoveredValue76 = (recoveredValue14 + 3);
            byte recoveredValue77 = recoveredValue12[6];
            int recoveredValue78 = (recoveredValue77 << 8);
            byte recoveredValue79 = recoveredValue12[7];
            int recoveredValue80 = (recoveredValue79 & 255);
            int recoveredValue81 = (recoveredValue78 | recoveredValue80);
            char recoveredValue82 = (char)(recoveredValue81);
            int recoveredValue83 = recoveredValue14 + (4);
            recoveredValue9[recoveredValue76] = recoveredValue82;
            int recoveredValue84 = recoveredValue13 + (-8);
            int recoveredValue85 = (int)(recoveredValue84);
            int recoveredValue86 = (int)(recoveredValue83);
            int recoveredValue87 = (int)(recoveredValue84);
            recoveredValue13 = recoveredValue85;
            recoveredValue14 = recoveredValue86;
            recoveredValue15 = recoveredValue87;
            continue looprecoveredValue16;
         }
      }
   }


   public sprrzm(java.io.InputStream arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprwbn.spr_u2594__u21C6_((java.io.InputStream)(arg0));
      this((java.io.InputStream)(arg0), (int)(recoveredValue0));
      return;
   }

   public sprrzm(java.io.InputStream arg0, int arg1, boolean arg2) {
      byte[][] recoveredValue0 = new byte[11][];
      this((java.io.InputStream)(arg0), (int)(arg1), (boolean)(arg2), (byte[][])(recoveredValue0));
      return;
   }

   public sprrzm(java.io.InputStream arg0, boolean arg1) {
      int recoveredValue0 = com.spire.presentation.packages.sprwbn.spr_u2594__u21C6_((java.io.InputStream)(arg0));
      this((java.io.InputStream)(arg0), (int)(recoveredValue0), (boolean)(arg1));
      return;
   }

   public sprrzm(java.io.InputStream arg0, int arg1) {
      this((java.io.InputStream)(arg0), (int)(arg1), (boolean)(((0 & 1) != 0)));
      return;
   }

   public sprrzm(byte[] arg0) {
      java.io.ByteArrayInputStream recoveredValue1 = new java.io.ByteArrayInputStream((byte[])(arg0));
      int recoveredValue2 = arg0.length;
      this((java.io.InputStream)(recoveredValue1), (int)(recoveredValue2));
      return;
   }

   private sprrzm(java.io.InputStream arg0, int arg1, boolean arg2, byte[][] arg3) {
      super((java.io.InputStream)(arg0));
      this.spr_u2328_ = arg1;
      this.spr_u21A1_ = arg2;
      this.spr_u2031_ = arg3;
      return;
   }

   public sprrzm(byte[] arg0, boolean arg1) {
      java.io.ByteArrayInputStream recoveredValue1 = new java.io.ByteArrayInputStream((byte[])(arg0));
      int recoveredValue2 = arg0.length;
      this((java.io.InputStream)(recoveredValue1), (int)(recoveredValue2), (boolean)(arg1));
      return;
   }
}
