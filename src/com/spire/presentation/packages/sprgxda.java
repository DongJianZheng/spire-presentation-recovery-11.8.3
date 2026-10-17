package com.spire.presentation.packages;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.channels.AlreadyConnectedException;
import java.nio.channels.AsynchronousCloseException;
import java.nio.channels.ConnectionPendingException;
import java.nio.channels.DatagramChannel;
import java.nio.channels.Selector;
import java.nio.channels.UnresolvedAddressException;
import java.nio.channels.UnsupportedAddressTypeException;

public class sprgxda implements sprwea {
   private InetSocketAddress spr_u203C_;
   private DatagramSocket spr_u201D_;
   private DatagramChannel spr_u2031_;

   @Override
   public int spr_u257E__u2018_/* $VF was: spr╾‘ */(sprmja sprmja, int[] aint) {
      return 0;
   }

   @Override
   public void spr_u2156__u2018_/* $VF was: spr⅖‘ */(boolean i, int[] aint) {
      aint[0] = 0;
      if (this.spr_u201D_ == null) {
         aint[0] = 10022;
      } else {
         try {
            this.spr_u2031_.configureBlocking((boolean)i);
         } catch (Exception exception) {
            aint[0] = 10022;
         }
      }
   }

   @Override
   public sprwea spr_u25CD__u2018_/* $VF was: spr◍‘ */(int[] aint) {
      throw new sprrdia();
   }

   @Override
   public sprmja spr_u21AE__u2019_/* $VF was: spr↮’ */(sprdz<sprrxja<Byte>> sprdz, int i, int[] aint, sprljda sprljda, Object object) {
      return null;
   }

   @Override
   public sprmja spr_u2506__u2019_/* $VF was: spr┆’ */(byte[] abyte, int i, int j, int k, int[] aint, sprljda sprljda, Object object) {
      return null;
   }

   @Override
   public int spr_u2521__u2018_/* $VF was: spr┡‘ */(byte[] abyte, int i, int j, int k, spryqia spryqia, int[] aint) {
      if (!this.spr_u2031_.isConnected()) {
         this.spr_u2501__u2019_/* $VF was: spr━’ */(spryqia, aint);
      }

      return this.spr_u252F__u2018_/* $VF was: spr┯‘ */(abyte, i, j, k, aint);
   }

   @Override
   public sprmja spr_u2339__u2019_/* $VF was: spr⌹’ */(sprdz<sprrxja<Byte>> sprdz, int i, int[] aint, sprljda sprljda, Object object) {
      return null;
   }

   @Override
   public int spr_u2578__u2018_/* $VF was: spr╸‘ */(int i, byte[] abyte, byte[] abyte1, int[] aint) {
      aint[0] = -1;
      throw new sprrdia();
   }

   @Override
   public int spr_u2589__u2018_/* $VF was: spr▉‘ */(byte[] abyte, int i, int j, int k, spretia[] aspretia, int[] aint) {
      return this.spr_u2556__u2018_/* $VF was: spr╖‘ */(abyte, i, j, k, aint);
   }

   @Override
   public spryqia spr_u258B__u2018_/* $VF was: spr▋‘ */(int[] aint) {
      aint[0] = 0;
      InetSocketAddress inetsocketaddress = null;

      try {
         if (this.spr_u203C_ != null) {
            inetsocketaddress = this.spr_u203C_;
         } else {
            inetsocketaddress = (InetSocketAddress)this.spr_u201D_.getLocalSocketAddress();
         }
      } catch (Exception exception) {
         inetsocketaddress = null;
      }

      if (inetsocketaddress != null && inetsocketaddress.getAddress() != null && inetsocketaddress.getPort() >= 0) {
         sprhtia sprhtia = spryvia.spr_u25A7__u2533_/* $VF was: spr▧┳ */(inetsocketaddress.getHostName());
         return new sprwxia(sprhtia.spr_u233A__u2328__uFEFF__u2014_/* $VF was: spr⌺⌨﻿— */()[0], inetsocketaddress.getPort());
      } else {
         return null;
      }
   }

   @Override
   public spriwia spr_u2520__u2019_/* $VF was: spr┠’ */(byte[][] abyte, int[] aint, sprmja sprmja) {
      return null;
   }

   @Override
   public boolean spr_u251C__u2019_(int arg0, int arg1, com.spire.presentation.packages.spriwia arg2, int[] arg3) {
      arg3[0] = 0;
      java.lang.Object recoveredValue0 = null;
      java.lang.Object recoveredValue1 = (java.lang.Object)((java.lang.Object)(recoveredValue0));
      java.nio.channels.Selector recoveredValue74;
      tryExitrecoveredValue2: {
try {
         java.nio.channels.Selector recoveredValue3 = java.nio.channels.Selector.open();
         java.nio.channels.Selector recoveredValue4 = recoveredValue3;
         recoveredValue1 = (java.lang.Object)(recoveredValue4);
         recoveredValue74 = (java.nio.channels.Selector)(recoveredValue4);
         break tryExitrecoveredValue2;
      } catch (java.io.IOException recoveredValue6) {
         java.lang.Object recoveredValue7 = recoveredValue1;
         arg3[0] = 0;
         if (arg0 != 0) {
            ((com.spire.presentation.packages.sprgxda)(this)).spr_u3020__u2018_((java.nio.channels.Selector)((java.nio.channels.Selector)(recoveredValue7)), (int)(1), (com.spire.presentation.packages.spriwia)(arg2), (int[])(arg3));
            int recoveredValue8 = arg3[0];
            if (!(recoveredValue8 == 0)) {
               arg3[0] = 0;
               com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)((java.nio.channels.Selector)(recoveredValue7)));
               if (!(arg0 != 2)) {
                  return ((1 & 1) != 0);
               }
               return ((0 & 1) != 0);
            }
            int recoveredValue9 = 0;
            java.lang.Integer recoveredValue10 = java.lang.Integer.valueOf((int)(1));
            long recoveredValue11 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue10), (int)(9));
            long recoveredValue12 = recoveredValue11;
            if (arg1 >= 0) {
               if (arg1 <= 999) {
                  int recoveredValue13 = 0;
                  int recoveredValue19;
                  tryExitrecoveredValue14: {
            try {
                     int recoveredValue15 = ((java.nio.channels.Selector)(recoveredValue7)).select((long)(recoveredValue12));
                     int recoveredValue16 = recoveredValue15;
                     recoveredValue19 = (int)(recoveredValue16);
                     break tryExitrecoveredValue14;
                  } catch (java.lang.Exception recoveredValue18) {
                     arg3[0] = 10022;
                     com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)((java.nio.channels.Selector)(recoveredValue7)));
                     return ((recoveredValue9 & 1) != 0);
                  }
                  }
                  com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)((java.nio.channels.Selector)(recoveredValue7)));
                  return ((recoveredValue9 & 1) != 0);
               } else {
                  int recoveredValue20 = (arg1 / 1000);
                  java.lang.Integer recoveredValue21 = java.lang.Integer.valueOf((int)(recoveredValue20));
                  long recoveredValue22 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue21), (int)(9));
                  long recoveredValue23 = recoveredValue22;
                  int recoveredValue24 = 0;
                  int recoveredValue30;
                  tryExitrecoveredValue25: {
            try {
                     int recoveredValue26 = ((java.nio.channels.Selector)(recoveredValue7)).select((long)(recoveredValue23));
                     int recoveredValue27 = recoveredValue26;
                     recoveredValue30 = (int)(recoveredValue27);
                     break tryExitrecoveredValue25;
                  } catch (java.lang.Exception recoveredValue29) {
                     arg3[0] = 10022;
                     com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)((java.nio.channels.Selector)(recoveredValue7)));
                     return ((recoveredValue9 & 1) != 0);
                  }
                  }
                  com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)((java.nio.channels.Selector)(recoveredValue7)));
                  return ((recoveredValue9 & 1) != 0);
               }
            } else {
               java.lang.Integer recoveredValue31 = java.lang.Integer.valueOf((int)(0));
               long recoveredValue32 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue31), (int)(9));
               long recoveredValue33 = recoveredValue32;
               int recoveredValue34 = 0;
               int recoveredValue40;
               tryExitrecoveredValue35: {
         try {
                  int recoveredValue36 = ((java.nio.channels.Selector)(recoveredValue7)).select((long)(recoveredValue33));
                  int recoveredValue37 = recoveredValue36;
                  recoveredValue40 = (int)(recoveredValue37);
                  break tryExitrecoveredValue35;
               } catch (java.lang.Exception recoveredValue39) {
                  arg3[0] = 10022;
                  com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)((java.nio.channels.Selector)(recoveredValue7)));
                  return ((recoveredValue9 & 1) != 0);
               }
               }
               com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)((java.nio.channels.Selector)(recoveredValue7)));
               return ((recoveredValue9 & 1) != 0);
            }
         } else {
            ((com.spire.presentation.packages.sprgxda)(this)).spr_u3020__u2018_((java.nio.channels.Selector)((java.nio.channels.Selector)(recoveredValue7)), (int)(0), (com.spire.presentation.packages.spriwia)(arg2), (int[])(arg3));
            int recoveredValue41 = arg3[0];
            if (!(recoveredValue41 == 0)) {
               arg3[0] = 0;
               com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)((java.nio.channels.Selector)(recoveredValue7)));
               if (!(arg0 != 2)) {
                  return ((1 & 1) != 0);
               }
               return ((0 & 1) != 0);
            }
            int recoveredValue42 = 0;
            java.lang.Integer recoveredValue43 = java.lang.Integer.valueOf((int)(1));
            long recoveredValue44 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue43), (int)(9));
            long recoveredValue45 = recoveredValue44;
            if (arg1 >= 0) {
               if (arg1 <= 999) {
                  int recoveredValue46 = 0;
                  int recoveredValue52;
                  tryExitrecoveredValue47: {
            try {
                     int recoveredValue48 = ((java.nio.channels.Selector)(recoveredValue7)).select((long)(recoveredValue45));
                     int recoveredValue49 = recoveredValue48;
                     recoveredValue52 = (int)(recoveredValue49);
                     break tryExitrecoveredValue47;
                  } catch (java.lang.Exception recoveredValue51) {
                     arg3[0] = 10022;
                     com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)((java.nio.channels.Selector)(recoveredValue7)));
                     return ((recoveredValue42 & 1) != 0);
                  }
                  }
                  com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)((java.nio.channels.Selector)(recoveredValue7)));
                  return ((recoveredValue42 & 1) != 0);
               } else {
                  int recoveredValue53 = (arg1 / 1000);
                  java.lang.Integer recoveredValue54 = java.lang.Integer.valueOf((int)(recoveredValue53));
                  long recoveredValue55 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue54), (int)(9));
                  long recoveredValue56 = recoveredValue55;
                  int recoveredValue57 = 0;
                  int recoveredValue63;
                  tryExitrecoveredValue58: {
            try {
                     int recoveredValue59 = ((java.nio.channels.Selector)(recoveredValue7)).select((long)(recoveredValue56));
                     int recoveredValue60 = recoveredValue59;
                     recoveredValue63 = (int)(recoveredValue60);
                     break tryExitrecoveredValue58;
                  } catch (java.lang.Exception recoveredValue62) {
                     arg3[0] = 10022;
                     com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)((java.nio.channels.Selector)(recoveredValue7)));
                     return ((recoveredValue42 & 1) != 0);
                  }
                  }
                  com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)((java.nio.channels.Selector)(recoveredValue7)));
                  return ((recoveredValue42 & 1) != 0);
               }
            } else {
               java.lang.Integer recoveredValue64 = java.lang.Integer.valueOf((int)(0));
               long recoveredValue65 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue64), (int)(9));
               long recoveredValue66 = recoveredValue65;
               int recoveredValue67 = 0;
               int recoveredValue73;
               tryExitrecoveredValue68: {
         try {
                  int recoveredValue69 = ((java.nio.channels.Selector)(recoveredValue7)).select((long)(recoveredValue66));
                  int recoveredValue70 = recoveredValue69;
                  recoveredValue73 = (int)(recoveredValue70);
                  break tryExitrecoveredValue68;
               } catch (java.lang.Exception recoveredValue72) {
                  arg3[0] = 10022;
                  com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)((java.nio.channels.Selector)(recoveredValue7)));
                  return ((recoveredValue42 & 1) != 0);
               }
               }
               com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)((java.nio.channels.Selector)(recoveredValue7)));
               return ((recoveredValue42 & 1) != 0);
            }
         }
      }
      }
      if (arg0 != 0) {
         ((com.spire.presentation.packages.sprgxda)(this)).spr_u3020__u2018_((java.nio.channels.Selector)(recoveredValue74), (int)(1), (com.spire.presentation.packages.spriwia)(arg2), (int[])(arg3));
         int recoveredValue75 = arg3[0];
         if (!(recoveredValue75 == 0)) {
            arg3[0] = 0;
            com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)(recoveredValue74));
            if (!(arg0 != 2)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
         int recoveredValue76 = 0;
         java.lang.Integer recoveredValue77 = java.lang.Integer.valueOf((int)(1));
         long recoveredValue78 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue77), (int)(9));
         long recoveredValue79 = recoveredValue78;
         if (arg1 >= 0) {
            if (arg1 <= 999) {
               int recoveredValue80 = 0;
               int recoveredValue86;
               tryExitrecoveredValue81: {
         try {
                  int recoveredValue82 = ((java.nio.channels.Selector)(recoveredValue74)).select((long)(recoveredValue79));
                  int recoveredValue83 = recoveredValue82;
                  recoveredValue86 = (int)(recoveredValue83);
                  break tryExitrecoveredValue81;
               } catch (java.lang.Exception recoveredValue85) {
                  arg3[0] = 10022;
                  com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)(recoveredValue74));
                  return ((recoveredValue76 & 1) != 0);
               }
               }
               com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)(recoveredValue74));
               return ((recoveredValue76 & 1) != 0);
            } else {
               int recoveredValue87 = (arg1 / 1000);
               java.lang.Integer recoveredValue88 = java.lang.Integer.valueOf((int)(recoveredValue87));
               long recoveredValue89 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue88), (int)(9));
               long recoveredValue90 = recoveredValue89;
               int recoveredValue91 = 0;
               int recoveredValue97;
               tryExitrecoveredValue92: {
         try {
                  int recoveredValue93 = ((java.nio.channels.Selector)(recoveredValue74)).select((long)(recoveredValue90));
                  int recoveredValue94 = recoveredValue93;
                  recoveredValue97 = (int)(recoveredValue94);
                  break tryExitrecoveredValue92;
               } catch (java.lang.Exception recoveredValue96) {
                  arg3[0] = 10022;
                  com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)(recoveredValue74));
                  return ((recoveredValue76 & 1) != 0);
               }
               }
               com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)(recoveredValue74));
               return ((recoveredValue76 & 1) != 0);
            }
         } else {
            java.lang.Integer recoveredValue98 = java.lang.Integer.valueOf((int)(0));
            long recoveredValue99 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue98), (int)(9));
            long recoveredValue100 = recoveredValue99;
            int recoveredValue101 = 0;
            int recoveredValue107;
            tryExitrecoveredValue102: {
      try {
               int recoveredValue103 = ((java.nio.channels.Selector)(recoveredValue74)).select((long)(recoveredValue100));
               int recoveredValue104 = recoveredValue103;
               recoveredValue107 = (int)(recoveredValue104);
               break tryExitrecoveredValue102;
            } catch (java.lang.Exception recoveredValue106) {
               arg3[0] = 10022;
               com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)(recoveredValue74));
               return ((recoveredValue76 & 1) != 0);
            }
            }
            com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)(recoveredValue74));
            return ((recoveredValue76 & 1) != 0);
         }
      } else {
         ((com.spire.presentation.packages.sprgxda)(this)).spr_u3020__u2018_((java.nio.channels.Selector)(recoveredValue74), (int)(0), (com.spire.presentation.packages.spriwia)(arg2), (int[])(arg3));
         int recoveredValue108 = arg3[0];
         if (!(recoveredValue108 == 0)) {
            arg3[0] = 0;
            com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)(recoveredValue74));
            if (!(arg0 != 2)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
         int recoveredValue109 = 0;
         java.lang.Integer recoveredValue110 = java.lang.Integer.valueOf((int)(1));
         long recoveredValue111 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue110), (int)(9));
         long recoveredValue112 = recoveredValue111;
         if (arg1 >= 0) {
            if (arg1 <= 999) {
               int recoveredValue113 = 0;
               int recoveredValue119;
               tryExitrecoveredValue114: {
         try {
                  int recoveredValue115 = ((java.nio.channels.Selector)(recoveredValue74)).select((long)(recoveredValue112));
                  int recoveredValue116 = recoveredValue115;
                  recoveredValue119 = (int)(recoveredValue116);
                  break tryExitrecoveredValue114;
               } catch (java.lang.Exception recoveredValue118) {
                  arg3[0] = 10022;
                  com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)(recoveredValue74));
                  return ((recoveredValue109 & 1) != 0);
               }
               }
               com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)(recoveredValue74));
               return ((recoveredValue109 & 1) != 0);
            } else {
               int recoveredValue120 = (arg1 / 1000);
               java.lang.Integer recoveredValue121 = java.lang.Integer.valueOf((int)(recoveredValue120));
               long recoveredValue122 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue121), (int)(9));
               long recoveredValue123 = recoveredValue122;
               int recoveredValue124 = 0;
               int recoveredValue130;
               tryExitrecoveredValue125: {
         try {
                  int recoveredValue126 = ((java.nio.channels.Selector)(recoveredValue74)).select((long)(recoveredValue123));
                  int recoveredValue127 = recoveredValue126;
                  recoveredValue130 = (int)(recoveredValue127);
                  break tryExitrecoveredValue125;
               } catch (java.lang.Exception recoveredValue129) {
                  arg3[0] = 10022;
                  com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)(recoveredValue74));
                  return ((recoveredValue109 & 1) != 0);
               }
               }
               com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)(recoveredValue74));
               return ((recoveredValue109 & 1) != 0);
            }
         } else {
            java.lang.Integer recoveredValue131 = java.lang.Integer.valueOf((int)(0));
            long recoveredValue132 = com.spire.presentation.packages.spresca.spr_u203B__u2158_((java.lang.Object)(recoveredValue131), (int)(9));
            long recoveredValue133 = recoveredValue132;
            int recoveredValue134 = 0;
            int recoveredValue140;
            tryExitrecoveredValue135: {
      try {
               int recoveredValue136 = ((java.nio.channels.Selector)(recoveredValue74)).select((long)(recoveredValue133));
               int recoveredValue137 = recoveredValue136;
               recoveredValue140 = (int)(recoveredValue137);
               break tryExitrecoveredValue135;
            } catch (java.lang.Exception recoveredValue139) {
               arg3[0] = 10022;
               com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)(recoveredValue74));
               return ((recoveredValue109 & 1) != 0);
            }
            }
            com.spire.presentation.packages.sprpuda.spr_u2514__u2122_((java.nio.channels.Selector)(recoveredValue74));
            return ((recoveredValue109 & 1) != 0);
         }
      }
   }

   @Override
   public void spr_u2514__u2018_/* $VF was: spr└‘ */(int i, int j, Object object, byte[] abyte, int k, int[] aint) {
      aint[0] = 0;
      if (abyte != null) {
         aint[0] = -1;
         throw new sprrdia();
      }

      if (this.spr_u201D_ == null) {
         aint[0] = 10022;
      } else {
         switch (i) {
            case 0:

               if (j != 1) {
                  aint[0] = 10042;
                  return;
               }
               break;
            case 6:
               if (j != 1) {
                  aint[0] = 10022;
                  return;
               }
               break;
            case 17:
               if (j != 1) {
                  aint[0] = 10022;
               }

               return;
            case 41:
               aint[0] = 10042;
               return;
         }

         try {
            boolean flag = false;
            int l = 0;
            switch (j) {
               case 4:

                  sprgxda sprgxda;
                  if (object != null) {
                     flag = spresca.spr_u2517__u2158_/* $VF was: spr┗⅘ */(object, int.class) != 0;
                     sprgxda = this;
                  } else {
                     flag = k != 0;
                     sprgxda = this;
                  }

                  sprgxda.spr_u201D_.setReuseAddress(flag);
                  return;
               case 4097:
                  l = k;
                  if (object != null) {
                     l = spresca.spr_u2517__u2158_/* $VF was: spr┗⅘ */(object, int.class);
                  }

                  this.spr_u201D_.setSendBufferSize(l);
                  return;
               case 4098:
                  l = k;
                  if (object != null) {
                     l = spresca.spr_u2517__u2158_/* $VF was: spr┗⅘ */(object, int.class);
                  }

                  this.spr_u201D_.setReceiveBufferSize(l);
                  return;
               case 4102:
                  l = k;
                  if (object != null) {
                     l = spresca.spr_u2517__u2158_/* $VF was: spr┗⅘ */(object, int.class);
                  }

                  this.spr_u201D_.setSoTimeout(l);
                  return;
               default:
                  aint[0] = 10022;
            }
         } catch (Exception exception) {
            aint[0] = 10022;
            object = null;
         }
      }
   }

   @Override
   public sprwea spr_u21A0__u2019_/* $VF was: spr↠’ */(spryqia spryqia) {
      throw new sprrdia();
   }

   @Override
   public boolean spr_uFEFF__u2014__u2019_/* $VF was: spr﻿—’ */() {
      return this.spr_u2031_.isConnected();
   }

   @Override
   public void spr_u222B__u2019_/* $VF was: spr∫’ */(int i, int[] aint) {
      aint[0] = 0;
      if (this.spr_u201D_ == null || !this.spr_u201D_.isBound()) {
         aint[0] = 10022;
      } else {
         if (!this.spr_u201D_.isConnected() && !this.spr_u2031_.isConnected()) {
            throw new sprtria(0);
         }

         aint[0] = 10056;
      }
   }

   public sprgxda() {
      try {
         this.spr_u2031_ = DatagramChannel.open();
      } catch (IOException ioexception) {
         throw new RuntimeException(ioexception);
      }

      this.spr_u201D_ = this.spr_u2031_.socket();
   }

   @Override
   public boolean spr_u2159__u2018_/* $VF was: spr⅙‘ */() {
      return false;
   }

   @Override
   public void spr_u3020__u2018_/* $VF was: spr〠‘ */(Selector selector, int i, spriwia spriwia, int[] aint) {
      aint[0] = 0;

      try {
         byte b0 = 1;
         if (i > 0) {
            b0 = 4;
         }

         if (this.spr_u2031_.isBlocking()) {
            this.spr_u2031_.configureBlocking(false);
         }

         this.spr_u2031_.register(selector, b0, spriwia);
      } catch (Exception exception) {
         aint[0] = 10022;
      }
   }

   @Override
   public int hashCode() {
      return this.spr_u201D_ == null ? -1 : this.spr_u201D_.toString().hashCode();
   }

   @Override
   public sprmja spr_u2587__u2018_/* $VF was: spr▇‘ */(spriwia spriwia, int i, sprljda sprljda, Object object) {
      return null;
   }

   @Override
   public void spr_u251B__u2018_/* $VF was: spr┛‘ */(int i, int j, byte[][] abyte, int[] aint) {
      aint[0] = -1;
      throw new sprrdia();
   }

   @Override
   public int spr_u2540__u2019_/* $VF was: spr╀’ */(int[] aint) {
      aint[0] = this.spr_u201D_.getChannel().isConnected() ? 0 : 10054;
      return 0;
   }

   @Override
   public int spr_u2556__u2018_/* $VF was: spr╖‘ */(byte[] abyte, int i, int j, int k, int[] aint) {
      int l = aint[0] = 0;
      if (this.spr_u201D_ == null) {
         aint[0] = 10057;
         return l;
      }

      try {
         if (!this.spr_u2031_.isConnected()) {
            aint[0] = 10057;
            return l;
         }

         DatagramPacket datagrampacket = new DatagramPacket(abyte, abyte.length);
         this.spr_u2031_.socket().receive(datagrampacket);
         if ((l = datagrampacket.getLength()) < 0) {
            l = 0;
         }
      } catch (Exception exception) {
         aint[0] = 10054;
         l = 0;
      }

      if (l == 0 && !this.spr_u2031_.isBlocking()) {
         aint[0] = 10035;
      }

      return l;
   }

   @Override
   public void spr_u2504__u2019_/* $VF was: spr┄’ */(int i, int[] aint) {
      aint[0] = 0;
      if (this.spr_u201D_ != null && this.spr_u201D_.isConnected()) {
         try {
            this.spr_u201D_.disconnect();
         } catch (Exception exception) {
            aint[0] = 10022;
         }
      } else {
         aint[0] = 10057;
      }
   }

   @Override
   public void spr_u253C__u2018_/* $VF was: spr┼‘ */(int i, int j, Object[] aobject, int[] aint) {
      aobject[0] = null;
      aint[0] = 0;
      if (this.spr_u201D_ == null) {
         aint[0] = 10022;
      } else {
         switch (i) {
            case 0:

               if (j != 1) {
                  aint[0] = 10042;
                  return;
               }
               break;
            case 6:
               if (j != 1) {
                  aint[0] = 10022;
                  return;
               }
               break;
            case 17:
               if (j != 1) {
                  aint[0] = 10022;
               }

               return;
            case 41:
               aint[0] = 10042;
               return;
         }

         try {
            boolean flag = false;
            int k = 0;
            switch (j) {
               case 4:

                  flag = this.spr_u201D_.getReuseAddress();
                  aobject[0] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(flag ? 1 : 0);
                  return;
               case 4097:
                  k = this.spr_u201D_.getSendBufferSize();
                  aobject[0] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(k);
                  return;
               case 4098:
                  k = this.spr_u201D_.getReceiveBufferSize();
                  aobject[0] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(k);
                  return;
               case 4102:
                  k = this.spr_u201D_.getSoTimeout();
                  aobject[0] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(k);
                  return;
               default:
                  aint[0] = 10022;
            }
         } catch (Exception exception) {
            aint[0] = 10022;
            aobject[0] = null;
         }
      }
   }

   @Override
   public boolean spr_u233A__u2019_/* $VF was: spr⌺’ */() {
      return false;
   }

   @Override
   public void spr_u25A5__u2018_/* $VF was: spr▥‘ */(spryqia spryqia, int[] aint) {
      aint[0] = 0;
      sprwxia sprwxia;
      if ((sprwxia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spryqia, sprwxia.class)) == null) {
         aint[0] = 10044;
      } else if (this.spr_u201D_ != null && !this.spr_u201D_.isBound() && !this.spr_u201D_.isConnected()) {
         try {
            Socket socket = new Socket();
            socket.bind(new InetSocketAddress(InetAddress.getByName(sprwxia.spr_u233E__u2534_/* $VF was: spr⌾┴ */().toString()), sprwxia.spr_u253E__u2023__uFEFF__u2014_/* $VF was: spr┾‣﻿— */()));
            this.spr_u203C_ = (InetSocketAddress)socket.getLocalSocketAddress();
            socket.close();
            this.spr_u201D_.bind(this.spr_u203C_);
         } catch (Exception exception) {
            exception.printStackTrace();
            aint[0] = 10048;
         }
      } else {
         aint[0] = 10022;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u2505__u2018_/* $VF was: spr┅‘ */(int[] aint) {
      aint[0] = 0;
      if (this.spr_u201D_ != null) {
         sprgxda sprgxda;
         label32: {
            label27: {
               try {
                  this.spr_u201D_.close();
               } catch (Exception exception2) {
                  aint[0] = 10022;

                  try {
                     sprgxda = this;
                     break label27;
                  } catch (Exception exception1) {
                     sprgxda = this;
                     aint[0] = 10022;
                     break label32;
                  }
               }

               sprgxda = this;
            }

            try {
               sprgxda.spr_u2031_.close();
            } catch (Exception exception) {
               sprgxda = this;
               aint[0] = 10022;
               break label32;
            }

            sprgxda = this;
         }

         sprgxda.spr_u201D_ = null;
         this.spr_u2031_ = null;
      }
   }

   @Override
   public int spr_u2522__u2019_/* $VF was: spr┢’ */(sprmja sprmja, int[] aint) {
      return 0;
   }

   @Override
   public spryqia spr_u2547__u2018_/* $VF was: spr╇‘ */(int[] aint) {
      aint[0] = 0;
      InetSocketAddress inetsocketaddress = null;
      if (this.spr_u201D_ != null && this.spr_u201D_.isBound()) {
         InetSocketAddress inetsocketaddress1;
         label25: {
            try {
               inetsocketaddress = (InetSocketAddress)this.spr_u201D_.getRemoteSocketAddress();
            } catch (Exception exception) {
               inetsocketaddress1 = inetsocketaddress = null;
               break label25;
            }

            inetsocketaddress1 = inetsocketaddress;
         }

         if (inetsocketaddress1 != null && inetsocketaddress.getAddress() != null && inetsocketaddress.getPort() > 0) {
            sprhtia sprhtia = spryvia.spr_u25A7__u2533_/* $VF was: spr▧┳ */(inetsocketaddress.getHostName());
            return new sprwxia(sprhtia.spr_u233A__u2328__uFEFF__u2014_/* $VF was: spr⌺⌨﻿— */()[0], inetsocketaddress.getPort());
         } else {
            aint[0] = 10057;
            return null;
         }
      } else {
         return null;
      }
   }

   @Override
   public void spr_u2501__u2019_/* $VF was: spr━’ */(spryqia spryqia, int[] aint) {
      aint[0] = 0;
      sprwxia sprwxia;
      if ((sprwxia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spryqia, sprwxia.class)) == null) {
         aint[0] = 10044;
      } else if (this.spr_u201D_ == null) {
         aint[0] = 10022;
      } else if (!this.spr_u201D_.isConnected() && !this.spr_u2031_.isConnected()) {
         try {
            this.spr_u2031_
               .connect(new InetSocketAddress(InetAddress.getByName(sprwxia.spr_u233E__u2534_/* $VF was: spr⌾┴ */().toString()), sprwxia.spr_u253E__u2023__uFEFF__u2014_/* $VF was: spr┾‣﻿— */()));
         } catch (AlreadyConnectedException alreadyconnectedexception) {
            aint[0] = 10056;
         } catch (ConnectionPendingException connectionpendingexception) {
            aint[0] = 10036;
         } catch (UnresolvedAddressException unresolvedaddressexception) {
            aint[0] = 10039;
         } catch (UnsupportedAddressTypeException unsupportedaddresstypeexception) {
            aint[0] = 10041;
         } catch (AsynchronousCloseException asynchronouscloseexception) {
            aint[0] = 10004;
         } catch (Exception exception) {
            aint[0] = 10061;
         }
      } else {
         aint[0] = 10056;
      }
   }

   @Override
   public int spr_u252F__u2018_/* $VF was: spr┯‘ */(byte[] abyte, int i, int j, int k, int[] aint) {
      int l = aint[0] = 0;
      if (this.spr_u201D_ == null) {
         aint[0] = 10057;
         return l;
      }

      try {
         if (!this.spr_u2031_.isConnected()) {
            aint[0] = 10057;
            return l;
         }

         ByteBuffer bytebuffer = ByteBuffer.wrap(sprnzda.spr_u2550__u215F_/* $VF was: spr═⅟ */(abyte), i, j);
         if ((l = this.spr_u2031_.write(bytebuffer)) < 0) {
            l = 0;
         }
      } catch (Exception exception) {
         aint[0] = 10054;
         l = 0;
      }

      if (l == 0 && !this.spr_u2031_.isBlocking()) {
         aint[0] = 10035;
      }

      return l;
   }

   @Override
   public sprmja spr_u2446__u2019_/* $VF was: spr⑆’ */(byte[] abyte, int i, int j, int k, int[] aint, sprljda sprljda, Object object) {
      return null;
   }
}
