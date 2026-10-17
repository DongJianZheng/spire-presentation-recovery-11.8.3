package com.spire.presentation.packages;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.nio.channels.AlreadyConnectedException;
import java.nio.channels.AsynchronousCloseException;
import java.nio.channels.Channels;
import java.nio.channels.ConnectionPendingException;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.nio.channels.UnresolvedAddressException;
import java.nio.channels.UnsupportedAddressTypeException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

public class sprnaea implements sprwea {
   private ServerSocket spr_u2020_;
   private SocketChannel spr_u2026_;
   private InetSocketAddress spr_u203C_;
   private ServerSocketChannel spr_u201D_;
   private Socket spr_u2031_;

   @Override
   public void spr_u25A5__u2018_/* $VF was: spr▥‘ */(spryqia spryqia, int[] aint) {
      aint[0] = 0;
      sprwxia sprwxia;
      if ((sprwxia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spryqia, sprwxia.class)) == null) {
         aint[0] = 10044;
      } else if (this.spr_u2031_ != null && !this.spr_u2031_.isBound() && !this.spr_u2031_.isConnected() && !this.spr_u2026_.isConnectionPending()) {
         try {
            Socket socket = new Socket();
            socket.bind(new InetSocketAddress(InetAddress.getByName(sprwxia.spr_u233E__u2534_/* $VF was: spr⌾┴ */().toString()), sprwxia.spr_u253E__u2023__uFEFF__u2014_/* $VF was: spr┾‣﻿— */()));
            this.spr_u203C_ = (InetSocketAddress)socket.getLocalSocketAddress();
            socket.close();
            this.spr_u2031_.bind(this.spr_u203C_);
         } catch (Exception exception) {
            aint[0] = 10048;
         }
      } else {
         aint[0] = 10022;
      }
   }

   @Override
   public sprmja spr_u21AE__u2019_/* $VF was: spr↮’ */(sprdz<sprrxja<Byte>> sprdz, int i, int[] aint, sprljda sprljda, Object object) {
      return null;
   }

   @Override
   public int spr_u2589__u2018_/* $VF was: spr▉‘ */(byte[] abyte, int i, int j, int k, spretia[] aspretia, int[] aint) {
      return this.spr_u2556__u2018_/* $VF was: spr╖‘ */(abyte, i, j, k, aint);
   }

   @Override
   public sprmja spr_u2587__u2018_/* $VF was: spr▇‘ */(spriwia spriwia, int i, sprljda sprljda, Object object) {
      return null;
   }

   @Override
   public int spr_u257E__u2018_/* $VF was: spr╾‘ */(sprmja sprmja, int[] aint) {
      return 0;
   }

   @Override
   public void spr_u251B__u2018_/* $VF was: spr┛‘ */(int i, int j, byte[][] abyte, int[] aint) {
      aint[0] = -1;
      throw new sprrdia();
   }

   @Override
   public int spr_u2540__u2019_/* $VF was: spr╀’ */(int[] aint) {
      int i = aint[0] = 0;
      if (this.spr_u2031_ != null && this.spr_u2031_.isConnected()) {
         try {
            return this.spr_u2031_.getInputStream().available();
         } catch (Exception exception) {
            aint[0] = 10054;
            boolean flag = false;
            return 0;
         }
      } else {
         return i;
      }
   }

   @Override
   public sprwea spr_u25CD__u2018_/* $VF was: spr◍‘ */(int[] aint) {
      aint[0] = 0;
      if (this.spr_u2020_ == null) {
         throw new spreica(
            sprhxa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "n\u0015BZZ\u000fD\u000e\u0017\u0019V\u0016[Zu\u0013Y\u001e\u0017\u001bY\u001e\u00176^\tC\u001fYZU\u001fQ\u0015E\u001f\u0017\u0019V\u0016[\u0013Y\u001d\u0017;T\u0019R\nCT"
            )
         );
      }

      try {
         SocketChannel socketchannel;
         if ((socketchannel = this.spr_u201D_.accept()) == null) {
            aint[0] = 10035;
            return null;
         }

         return new sprnaea(socketchannel);
      } catch (AsynchronousCloseException asynchronouscloseexception) {
         aint[0] = 10004;
      } catch (Exception exception) {
         aint[0] = 10061;
      }

      return null;
   }

   @Override
   public int spr_u2522__u2019_/* $VF was: spr┢’ */(sprmja sprmja, int[] aint) {
      return 0;
   }

   @Override
   public spryqia spr_u258B__u2018_/* $VF was: spr▋‘ */(int[] aint) {
      aint[0] = 0;
      InetSocketAddress inetsocketaddress = null;

      try {
         if (this.spr_u203C_ != null) {
            inetsocketaddress = this.spr_u203C_;
         } else if (this.spr_u2020_ != null) {
            inetsocketaddress = (InetSocketAddress)this.spr_u2020_.getLocalSocketAddress();
         } else {
            inetsocketaddress = (InetSocketAddress)this.spr_u2031_.getLocalSocketAddress();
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

   public sprnaea() {
      try {
         this.spr_u2026_ = SocketChannel.open();
      } catch (IOException ioexception) {
         throw new RuntimeException(ioexception);
      }

      this.spr_u2031_ = this.spr_u2026_.socket();
   }

   @Override
   public int hashCode() {
      if (this.spr_u2031_ == null && this.spr_u2020_ == null) {
         return -1;
      } else {
         return this.spr_u2020_ != null ? this.spr_u2020_.toString().hashCode() : this.spr_u2031_.toString().hashCode();
      }
   }

   @Override
   public com.spire.presentation.packages.sprwea spr_u21A0__u2019_(com.spire.presentation.packages.spryqia arg0) {
      java.net.Socket recoveredValue0 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
      if (!(recoveredValue0 != null)) {
         com.spire.presentation.packages.spreica recoveredValue4 = new com.spire.presentation.packages.spreica((java.lang.String)((com.spire.presentation.packages.sprwbf.spr_u2156__u201C_((java.lang.String)(("c)RaB/S$E-N(Y&\u00172X\"\\$Ca^2\u0017/B-["))))));
         throw recoveredValue4;
      }
      java.nio.channels.SocketChannel recoveredValue5 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2026_;
      boolean recoveredValue6 = ((java.nio.channels.SocketChannel)(recoveredValue5)).isBlocking();
      if (!((recoveredValue6 ? 1 : 0) != 0)) {
         com.spire.presentation.packages.sprrdia recoveredValue10 = new com.spire.presentation.packages.sprrdia((java.lang.String)((com.spire.presentation.packages.sprhxa.spr_u2156__u201C_((java.lang.String)(("._\u001f\u0017)d6\u0017)X\u0019\\\u001fCZQ\u0015EZY\u0015YWU\u0016X\u0019\\\u0013Y\u001d\u0017\u0017X\u001eRZ^\t\u0017\u0014X\u000e\u0017\tB\nG\u0015E\u000eR\u001e"))))));
         throw recoveredValue10;
      }
      javax.net.ssl.SSLSocketFactory recoveredValue11 = this.spr_u06E9__u2122_();
      javax.net.ssl.SSLSocketFactory recoveredValue12 = recoveredValue11;
      if (!(recoveredValue11 != null)) {
         com.spire.presentation.packages.sprkoq recoveredValue16 = new com.spire.presentation.packages.sprkoq((java.lang.String)((com.spire.presentation.packages.sprwbf.spr_u2156__u201C_((java.lang.String)(("\u0002V/\u00105\u0017&R5\u0017\u0012d\r\u0017\u0012X\"\\$Caq T5X3N"))))));
         throw recoveredValue16;
      }
      int recoveredValue17 = 0;
      java.lang.Object recoveredValue18 = null;
      java.lang.Class recoveredValue19 = com.spire.presentation.packages.sprwxia.class;
      java.lang.Object recoveredValue20 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(arg0), (java.lang.Class)(recoveredValue19));
      com.spire.presentation.packages.sprwxia recoveredValue21 = (com.spire.presentation.packages.sprwxia)((java.lang.Object)(recoveredValue20));
      com.spire.presentation.packages.sprwxia recoveredValue22 = recoveredValue21;
      int recoveredValue35;
      com.spire.presentation.packages.sprwxia recoveredValue36;
      joinrecoveredValue23: {
if (recoveredValue21 != null) {
         recoveredValue35 = (int)(recoveredValue17);
recoveredValue36 = (com.spire.presentation.packages.sprwxia)(recoveredValue22);
         break joinrecoveredValue23;
      } else {
         int[] recoveredValue25 = new int[1];
         recoveredValue25[0] = recoveredValue17;
         int[] recoveredValue26 = recoveredValue25;
         com.spire.presentation.packages.spryqia recoveredValue27 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2547__u2018_((int[])(recoveredValue26));
         com.spire.presentation.packages.sprwxia recoveredValue28 = (com.spire.presentation.packages.sprwxia)((java.lang.Object)(recoveredValue27));
         com.spire.presentation.packages.sprwxia recoveredValue29 = recoveredValue28;
         int recoveredValue30 = recoveredValue26[0];
         int recoveredValue31 = recoveredValue30;
         if (recoveredValue30 == 0) {
            recoveredValue35 = (int)(recoveredValue31);
recoveredValue36 = (com.spire.presentation.packages.sprwxia)(recoveredValue29);
            break joinrecoveredValue23;
         } else {
            java.lang.Object recoveredValue33 = null;
            recoveredValue35 = (int)(recoveredValue31);
recoveredValue36 = (com.spire.presentation.packages.sprwxia)((com.spire.presentation.packages.sprwxia)(recoveredValue33));
            break joinrecoveredValue23;
         }
      }
      }
      java.lang.Object recoveredValue37 = null;
      java.net.Socket recoveredValue77;
      java.net.Socket recoveredValue78;
      tryExitrecoveredValue38: {
tryExitrecoveredValue39: {
try {
         if (recoveredValue36 == null) {
            java.net.Socket recoveredValue40 = ((javax.net.ssl.SSLSocketFactory)(recoveredValue12)).createSocket();
            java.net.Socket recoveredValue41 = recoveredValue40;
            recoveredValue77 = (java.net.Socket)(recoveredValue41);
            break tryExitrecoveredValue38;
         } else {
            java.net.Socket recoveredValue62;
            java.net.Socket recoveredValue63;
            joinrecoveredValue43: {
      if (recoveredValue18 == null) {
               java.net.Socket recoveredValue44 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
               com.spire.presentation.packages.sprdyia recoveredValue45 = ((com.spire.presentation.packages.sprwxia)(recoveredValue36)).spr_u233E__u2534_();
               java.lang.String recoveredValue46 = ((com.spire.presentation.packages.sprdyia)(recoveredValue45)).toString();
               int recoveredValue47 = ((com.spire.presentation.packages.sprwxia)(recoveredValue36)).spr_u253E__u2023__uFEFF__u2014_();
               java.net.Socket recoveredValue48 = ((javax.net.ssl.SSLSocketFactory)(recoveredValue12)).createSocket((java.net.Socket)(recoveredValue44), (java.lang.String)(recoveredValue46), (int)(recoveredValue47), (boolean)(((0 & 1) != 0)));
               java.net.Socket recoveredValue49 = recoveredValue48;
               recoveredValue62 = (java.net.Socket)(recoveredValue49);
      recoveredValue63 = (java.net.Socket)(recoveredValue48);
               break joinrecoveredValue43;
            } else {
               com.spire.presentation.packages.sprdyia recoveredValue51 = ((com.spire.presentation.packages.sprwxia)(recoveredValue36)).spr_u233E__u2534_();
               java.lang.String recoveredValue52 = ((com.spire.presentation.packages.sprdyia)(recoveredValue51)).toString();
               java.net.InetAddress recoveredValue53 = java.net.InetAddress.getByName((java.lang.String)(recoveredValue52));
               int recoveredValue54 = ((com.spire.presentation.packages.sprwxia)(recoveredValue36)).spr_u253E__u2023__uFEFF__u2014_();
               com.spire.presentation.packages.sprdyia recoveredValue55 = ((com.spire.presentation.packages.sprwxia)(recoveredValue18)).spr_u233E__u2534_();
               java.lang.String recoveredValue56 = ((com.spire.presentation.packages.sprdyia)(recoveredValue55)).toString();
               java.net.InetAddress recoveredValue57 = java.net.InetAddress.getByName((java.lang.String)(recoveredValue56));
               int recoveredValue58 = ((com.spire.presentation.packages.sprwxia)(recoveredValue18)).spr_u253E__u2023__uFEFF__u2014_();
               java.net.Socket recoveredValue59 = ((javax.net.ssl.SSLSocketFactory)(recoveredValue12)).createSocket((java.net.InetAddress)(recoveredValue53), (int)(recoveredValue54), (java.net.InetAddress)(recoveredValue57), (int)(recoveredValue58));
               java.net.Socket recoveredValue60 = recoveredValue59;
               recoveredValue62 = (java.net.Socket)(recoveredValue60);
      recoveredValue63 = (java.net.Socket)(recoveredValue59);
               break joinrecoveredValue43;
            }
            }
            if (recoveredValue63 == null) {
               recoveredValue78 = (java.net.Socket)(recoveredValue62);
               break tryExitrecoveredValue39;
            } else {
               java.lang.String[] recoveredValue65 = new java.lang.String[2];
               java.lang.String recoveredValue66 = ".{)AK";
               java.lang.String recoveredValue67 = com.spire.presentation.packages.sprhxa.spr_u2156__u201C_((java.lang.String)(recoveredValue66));
               ((java.lang.Object[])(recoveredValue65))[0] = recoveredValue67;
               java.lang.String recoveredValue68 = "d\u0012{7\u0004";
               java.lang.String recoveredValue69 = com.spire.presentation.packages.sprwbf.spr_u2156__u201C_((java.lang.String)(recoveredValue68));
               ((java.lang.Object[])(recoveredValue65))[1] = recoveredValue69;
               java.lang.String[] recoveredValue70 = recoveredValue65;
               javax.net.ssl.SSLSocket recoveredValue71 = (javax.net.ssl.SSLSocket)((java.lang.Object)(recoveredValue62));
               ((javax.net.ssl.SSLSocket)(recoveredValue71)).setUseClientMode((boolean)(((1 & 1) != 0)));
               javax.net.ssl.SSLSocket recoveredValue72 = (javax.net.ssl.SSLSocket)((java.lang.Object)(recoveredValue62));
               ((javax.net.ssl.SSLSocket)(recoveredValue72)).startHandshake();
               recoveredValue78 = (java.net.Socket)(recoveredValue62);
               break tryExitrecoveredValue39;
            }
         }
      } catch (java.lang.Exception recoveredValue74) {
         java.lang.Object recoveredValue75 = null;
         recoveredValue78 = (java.net.Socket)((java.net.Socket)(recoveredValue75));
         break tryExitrecoveredValue39;
      }
      }
      if (!(recoveredValue78 != null)) {
         return (com.spire.presentation.packages.sprwea)(null);
      }
      com.spire.presentation.packages.sprytda recoveredValue80 = new com.spire.presentation.packages.sprytda((java.net.Socket)(recoveredValue78));
      return (com.spire.presentation.packages.sprwea)(recoveredValue80);

      }
      if (!(recoveredValue77 != null)) {
         return (com.spire.presentation.packages.sprwea)(null);
      }
      com.spire.presentation.packages.sprytda recoveredValue82 = new com.spire.presentation.packages.sprytda((java.net.Socket)(recoveredValue77));
      return (com.spire.presentation.packages.sprwea)(recoveredValue82);

   }

   @Override
   public boolean spr_u2159__u2018_/* $VF was: spr⅙‘ */() {
      return false;
   }

   @Override
   public int spr_u252F__u2018_/* $VF was: spr┯‘ */(byte[] abyte, int i, int j, int k, int[] aint) {
      int l = aint[0] = 0;
      if (this.spr_u2031_ == null) {
         aint[0] = 10057;
         return l;
      }

      try {
         if (this.spr_u2026_.isConnectionPending()) {
            if (!this.spr_u2026_.finishConnect()) {
               aint[0] = 10022;
               return 0;
            }
         } else if (!this.spr_u2026_.isConnected()) {
            aint[0] = 10057;
            return l;
         }

         ByteBuffer bytebuffer = ByteBuffer.wrap(sprnzda.spr_u2550__u215F_/* $VF was: spr═⅟ */(abyte), i, j);
         if ((l = this.spr_u2026_.write(bytebuffer)) < 0) {
            l = 0;
         }
      } catch (Exception exception) {
         aint[0] = 10054;
         l = 0;
      }

      if (l == 0 && !this.spr_u2026_.isBlocking()) {
         aint[0] = 10035;
      }

      return l;
   }

   @Override
   public void spr_u2514__u2018_/* $VF was: spr└‘ */(int i, int j, Object object, byte[] abyte, int k, int[] aint) {
      aint[0] = 0;
      if (abyte != null) {
         aint[0] = -1;
         throw new sprrdia();
      }

      if (this.spr_u2031_ == null && this.spr_u2020_ == null) {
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
               if (j == 1) {
                  aint[0] = 10042;
                  return;
               }

               aint[0] = 10022;
               return;
            case 41:
               aint[0] = 10042;
               return;
         }

         try {
            boolean flag = false;
            int l = 0;
            switch (j) {
               case -129:

                  this.spr_u2031_.setSoLinger(false, 0);
                  return;
               case 1:
                  sprnaea sprnaea;
                  if (object != null) {
                     flag = spresca.spr_u2517__u2158_/* $VF was: spr┗⅘ */(object, int.class) != 0;
                     sprnaea = this;
                  } else {
                     flag = k != 0;
                     sprnaea = this;
                  }

                  sprnaea.spr_u2031_.setTcpNoDelay(flag);
                  return;
               case 4:
                  sprnaea sprnaeax;
                  if (object != null) {
                     flag = spresca.spr_u2517__u2158_/* $VF was: spr┗⅘ */(object, int.class) != 0;
                     sprnaeax = this;
                  } else {
                     flag = k != 0;
                     sprnaeax = this;
                  }

                  if (sprnaeax.spr_u2020_ != null) {
                     this.spr_u2020_.setReuseAddress(flag);
                     return;
                  }

                  this.spr_u2031_.setReuseAddress(flag);
                  return;
               case 8:
                  sprnaea sprnaeaxx;
                  if (object != null) {
                     flag = spresca.spr_u2517__u2158_/* $VF was: spr┗⅘ */(object, int.class) != 0;
                     sprnaeaxx = this;
                  } else {
                     flag = k != 0;
                     sprnaeaxx = this;
                  }

                  sprnaeaxx.spr_u2031_.setKeepAlive(flag);
                  return;
               case 128:
                  sprxria sprxria;
                  if ((sprxria = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprxria.class)) != null) {
                     this.spr_u2031_.setSoLinger(sprxria.spr_u2153__u2530_/* $VF was: spr⅓┰ */(), sprxria.spr_u257A__u224C__uFEFF__u2014_/* $VF was: spr╺≌﻿— */());
                     return;
                  }

                  aint[0] = 10022;
                  return;
               case 256:
                  sprnaea sprnaeaxxx;
                  if (object != null) {
                     flag = spresca.spr_u2517__u2158_/* $VF was: spr┗⅘ */(object, int.class) != 0;
                     sprnaeaxxx = this;
                  } else {
                     flag = k != 0;
                     sprnaeaxxx = this;
                  }

                  sprnaeaxxx.spr_u2031_.setOOBInline(flag);
                  return;
               case 4097:
                  l = k;
                  if (object != null) {
                     l = spresca.spr_u2517__u2158_/* $VF was: spr┗⅘ */(object, int.class);
                  }

                  this.spr_u2031_.setSendBufferSize(l);
                  return;
               case 4098:
                  l = k;
                  if (object != null) {
                     l = spresca.spr_u2517__u2158_/* $VF was: spr┗⅘ */(object, int.class);
                  }

                  if (this.spr_u2020_ != null) {
                     this.spr_u2020_.setReceiveBufferSize(l);
                     return;
                  }

                  this.spr_u2031_.setReceiveBufferSize(l);
                  return;
               case 4102:
                  l = k;
                  if (object != null) {
                     l = spresca.spr_u2517__u2158_/* $VF was: spr┗⅘ */(object, int.class);
                  }

                  if (this.spr_u2020_ != null) {
                     this.spr_u2020_.setSoTimeout(l);
                     return;
                  }

                  this.spr_u2031_.setSoTimeout(l);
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
   public boolean spr_uFEFF__u2014__u2019_/* $VF was: spr﻿—’ */() {
      boolean flag = true;
      if (this.spr_u2031_ != null && this.spr_u2026_.isConnectionPending()) {
         try {
            return this.spr_u2026_.finishConnect();
         } catch (Exception exception) {
            flag = false;
         }
      }

      return flag;
   }

   @Override
   public spriwia spr_u2520__u2019_/* $VF was: spr┠’ */(byte[][] abyte, int[] aint, sprmja sprmja) {
      return null;
   }

   @Override
   public int spr_u2578__u2018_/* $VF was: spr╸‘ */(int i, byte[] abyte, byte[] abyte1, int[] aint) {
      aint[0] = -1;
      throw new sprrdia();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u2505__u2018_/* $VF was: spr┅‘ */(int[] aint) {
      aint[0] = 0;
      if (this.spr_u2020_ != null) {
         sprnaea sprnaeax;
         label58: {
            label40: {
               try {
                  this.spr_u2020_.close();
               } catch (Exception exception2) {
                  aint[0] = 10022;

                  try {
                     sprnaeax = this;
                     break label40;
                  } catch (Exception exception1) {
                     sprnaeax = this;
                     aint[0] = 10022;
                     break label58;
                  }
               }

               sprnaeax = this;
            }

            try {
               sprnaeax.spr_u201D_.close();
            } catch (Exception exception) {
               sprnaeax = this;
               aint[0] = 10022;
               break label58;
            }

            sprnaeax = this;
         }

         sprnaeax.spr_u2020_ = null;
         this.spr_u201D_ = null;
      } else {
         if (this.spr_u2031_ != null) {
            sprnaea sprnaea;
            label59: {
               label51: {
                  try {
                     this.spr_u2031_.close();
                  } catch (Exception exception5) {
                     aint[0] = 10022;

                     try {
                        sprnaea = this;
                        break label51;
                     } catch (Exception exception4) {
                        sprnaea = this;
                        aint[0] = 10022;
                        break label59;
                     }
                  }

                  sprnaea = this;
               }

               try {
                  sprnaea.spr_u2026_.close();
               } catch (Exception exception3) {
                  sprnaea = this;
                  aint[0] = 10022;
                  break label59;
               }

               sprnaea = this;
            }

            sprnaea.spr_u2031_ = null;
            this.spr_u2026_ = null;
         }
      }
   }

   @Override
   public void spr_u2156__u2018_/* $VF was: spr⅖‘ */(boolean i, int[] aint) {
      aint[0] = 0;
      if (this.spr_u2031_ == null && this.spr_u2020_ == null) {
         aint[0] = 10022;
      } else {
         try {
            if (this.spr_u2020_ != null) {
               this.spr_u201D_.configureBlocking((boolean)i);
            } else {
               this.spr_u2026_.configureBlocking((boolean)i);
            }
         } catch (Exception exception) {
            aint[0] = 10022;
         }
      }
   }

   public sprnaea(SocketChannel socketchannel) {
      this.spr_u2026_ = socketchannel;
      this.spr_u2031_ = this.spr_u2026_.socket();
   }

   @Override
   public boolean spr_u251C__u2019_/* $VF was: spr├’ */(int i, int j, spriwia spriwia, int[] aint) {
      int i1;
      aint[0] = 0;
      if (i == 2 && !this.spr_u2026_.isConnectionPending()) {
         return false;
      }

      Selector selector = null;

      sprnaea sprnaea;
      label83: {
         try {
            selector = Selector.open();
         } catch (IOException ioexception) {
            sprnaea = this;
            aint[0] = 0;
            break label83;
         }

         sprnaea = this;
      }

      byte b0;
      spriwia spriwiax;
      if (i == 0) {
         b0 = 0;
         spriwiax = spriwia;
      } else {
         b0 = 1;
         spriwiax = spriwia;
      }

      sprnaea.spr_u3020__u2018_/* $VF was: spr〠‘ */(selector, b0, spriwiax, aint);
      if (aint[0] != 0) {
         aint[0] = 0;
         sprpuda.spr_u2514__u2122_/* $VF was: spr└™ */(selector);
         return i == 2;
      }

      boolean flag = false;
      long k = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(1, 9);
      if (j < 0) {
         k = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(0, 9);
      } else if (j > 999) {
         k = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(j / 1000, 9);
      }

      int l = 0;

      label75: {
         try {
            l = selector.select(k);
         } catch (Exception exception1) {
            i1 = l;
            aint[0] = 10022;
            break label75;
         }

         i1 = l;
      }

      if (i1 > 0) {
         if (this.spr_u2031_ != null && this.spr_u2026_.isConnectionPending()) {
            boolean flag1 = false;
            label64: {
               try {
                  flag1 = this.spr_u2026_.finishConnect();
               } catch (Exception exception) {
                  
                  break label64;
               }

               
            }

            if (flag1) {
               flag = i != 2;
            } else {
               flag = i == 2;
            }
         } else {
            flag = true;
         }
      }

      sprpuda.spr_u2514__u2122_/* $VF was: spr└™ */(selector);
      return flag;
   }

   @Override
   public sprmja spr_u2339__u2019_/* $VF was: spr⌹’ */(sprdz<sprrxja<Byte>> sprdz, int i, int[] aint, sprljda sprljda, Object object) {
      return null;
   }

   @Override
   public boolean spr_u233A__u2019_/* $VF was: spr⌺’ */() {
      return false;
   }

   @Override
   public void spr_u253C__u2018_(int arg0, int arg1, java.lang.Object[] arg2, int[] arg3) {
      ((java.lang.Object[])(arg2))[0] = null;
      arg3[0] = 0;
      java.net.Socket recoveredValue0 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
      if (recoveredValue0 != null) {
         switch ((int)(arg0)) {
            case 0: {
            int recoveredValue1 = (int)(arg1);
            looprecoveredValue2: while (true) {
               if (0 != 0) {
                  int recoveredValue3 = (int)(recoveredValue1);
                  recoveredValue1 = recoveredValue3;
                  continue looprecoveredValue2;
               } else {
                  if (!(recoveredValue1 == 1)) {
                     arg3[0] = 10042;
                     return;
                  }
                  try {
                     int recoveredValue4 = 0;
                     int recoveredValue5 = 0;
                     switch ((int)(arg1)) {
                        case -129: {
                        int recoveredValue6 = (int)(recoveredValue4);
                        int recoveredValue7 = (int)(recoveredValue5);
                        com.spire.presentation.packages.sprnaea recoveredValue8 = (com.spire.presentation.packages.sprnaea)(this);
                        looprecoveredValue9: while (true) {
                           if (!(0 != 0)) {
                              java.net.Socket recoveredValue10 = ((com.spire.presentation.packages.sprnaea)(recoveredValue8)).spr_u2031_;
                              int recoveredValue11 = ((java.net.Socket)(recoveredValue10)).getSoLinger();
                              int recoveredValue12 = recoveredValue11;
                              if (!(recoveredValue11 != -1)) {
                                 java.lang.Integer recoveredValue13 = java.lang.Integer.valueOf((int)(1));
                                 java.lang.Object recoveredValue14 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue13));
                                 ((java.lang.Object[])(arg2))[0] = recoveredValue14;
                                 return;
                              }
                              java.lang.Integer recoveredValue15 = java.lang.Integer.valueOf((int)(0));
                              java.lang.Object recoveredValue16 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue15));
                              ((java.lang.Object[])(arg2))[0] = recoveredValue16;
                              return;
                           }
                           int recoveredValue17 = (int)(recoveredValue6);
                           int recoveredValue18 = (int)(recoveredValue7);
                           com.spire.presentation.packages.sprnaea recoveredValue19 = (com.spire.presentation.packages.sprnaea)(recoveredValue8);
                           recoveredValue6 = recoveredValue17;
                           recoveredValue7 = recoveredValue18;
                           recoveredValue8 = recoveredValue19;
                           continue looprecoveredValue9;
                        }
                        }
                        case 1: {
                        java.net.Socket recoveredValue20 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                        boolean recoveredValue21 = ((java.net.Socket)(recoveredValue20)).getTcpNoDelay();
                        boolean recoveredValue22 = recoveredValue21;
                        if ((recoveredValue22 ? 1 : 0) == 0) {
                           java.lang.Integer recoveredValue23 = java.lang.Integer.valueOf((int)(0));
                           java.lang.Object recoveredValue24 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue23));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue24;
                           return;
                        } else {
                           java.lang.Integer recoveredValue25 = java.lang.Integer.valueOf((int)(1));
                           java.lang.Object recoveredValue26 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue25));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue26;
                           return;
                        }
                        }
                        case 4: {
                        java.net.ServerSocket recoveredValue27 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                        if (recoveredValue27 == null) {
                           java.net.Socket recoveredValue28 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                           boolean recoveredValue29 = ((java.net.Socket)(recoveredValue28)).getReuseAddress();
                           boolean recoveredValue30 = recoveredValue29;
                           if ((recoveredValue30 ? 1 : 0) == 0) {
                              java.lang.Integer recoveredValue31 = java.lang.Integer.valueOf((int)(0));
                              java.lang.Object recoveredValue32 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue31));
                              ((java.lang.Object[])(arg2))[0] = recoveredValue32;
                              return;
                           } else {
                              java.lang.Integer recoveredValue33 = java.lang.Integer.valueOf((int)(1));
                              java.lang.Object recoveredValue34 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue33));
                              ((java.lang.Object[])(arg2))[0] = recoveredValue34;
                              return;
                           }
                        } else {
                           java.net.ServerSocket recoveredValue35 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                           boolean recoveredValue36 = ((java.net.ServerSocket)(recoveredValue35)).getReuseAddress();
                           boolean recoveredValue37 = recoveredValue36;
                           if ((recoveredValue37 ? 1 : 0) == 0) {
                              java.lang.Integer recoveredValue38 = java.lang.Integer.valueOf((int)(0));
                              java.lang.Object recoveredValue39 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue38));
                              ((java.lang.Object[])(arg2))[0] = recoveredValue39;
                              return;
                           } else {
                              java.lang.Integer recoveredValue40 = java.lang.Integer.valueOf((int)(1));
                              java.lang.Object recoveredValue41 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue40));
                              ((java.lang.Object[])(arg2))[0] = recoveredValue41;
                              return;
                           }
                        }
                        }
                        case 8: {
                        java.net.Socket recoveredValue42 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                        boolean recoveredValue43 = ((java.net.Socket)(recoveredValue42)).getKeepAlive();
                        boolean recoveredValue44 = recoveredValue43;
                        if ((recoveredValue44 ? 1 : 0) == 0) {
                           java.lang.Integer recoveredValue45 = java.lang.Integer.valueOf((int)(0));
                           java.lang.Object recoveredValue46 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue45));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue46;
                           return;
                        } else {
                           java.lang.Integer recoveredValue47 = java.lang.Integer.valueOf((int)(1));
                           java.lang.Object recoveredValue48 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue47));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue48;
                           return;
                        }
                        }
                        case 128: {
                        java.net.Socket recoveredValue49 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                        int recoveredValue50 = ((java.net.Socket)(recoveredValue49)).getSoLinger();
                        int recoveredValue51 = recoveredValue50;
                        if (recoveredValue50 != -1) {
                           if (recoveredValue51 == 0) {
                              com.spire.presentation.packages.sprxria recoveredValue53 = new com.spire.presentation.packages.sprxria((boolean)(((0 & 1) != 0)), (int)(recoveredValue51));
                              com.spire.presentation.packages.sprxria recoveredValue54 = recoveredValue53;
                              ((java.lang.Object[])(arg2))[0] = recoveredValue54;
                              return;
                           } else {
                              com.spire.presentation.packages.sprxria recoveredValue55 = new com.spire.presentation.packages.sprxria((boolean)(((1 & 1) != 0)), (int)(recoveredValue51));
                              com.spire.presentation.packages.sprxria recoveredValue56 = recoveredValue55;
                              ((java.lang.Object[])(arg2))[0] = recoveredValue56;
                              return;
                           }
                        } else {
                           int recoveredValue57 = 0;
                           if (recoveredValue57 == 0) {
                              com.spire.presentation.packages.sprxria recoveredValue59 = new com.spire.presentation.packages.sprxria((boolean)(((0 & 1) != 0)), (int)(recoveredValue57));
                              com.spire.presentation.packages.sprxria recoveredValue60 = recoveredValue59;
                              ((java.lang.Object[])(arg2))[0] = recoveredValue60;
                              return;
                           } else {
                              com.spire.presentation.packages.sprxria recoveredValue61 = new com.spire.presentation.packages.sprxria((boolean)(((1 & 1) != 0)), (int)(recoveredValue57));
                              com.spire.presentation.packages.sprxria recoveredValue62 = recoveredValue61;
                              ((java.lang.Object[])(arg2))[0] = recoveredValue62;
                              return;
                           }
                        }
                        }
                        case 256: {
                        java.net.Socket recoveredValue63 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                        boolean recoveredValue64 = ((java.net.Socket)(recoveredValue63)).getOOBInline();
                        boolean recoveredValue65 = recoveredValue64;
                        if ((recoveredValue65 ? 1 : 0) == 0) {
                           java.lang.Integer recoveredValue66 = java.lang.Integer.valueOf((int)(0));
                           java.lang.Object recoveredValue67 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue66));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue67;
                           return;
                        } else {
                           java.lang.Integer recoveredValue68 = java.lang.Integer.valueOf((int)(1));
                           java.lang.Object recoveredValue69 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue68));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue69;
                           return;
                        }
                        }
                        case 4097: {
                        java.net.Socket recoveredValue70 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                        int recoveredValue71 = ((java.net.Socket)(recoveredValue70)).getSendBufferSize();
                        int recoveredValue72 = recoveredValue71;
                        java.lang.Integer recoveredValue73 = java.lang.Integer.valueOf((int)(recoveredValue72));
                        java.lang.Object recoveredValue74 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue73));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue74;
                        return;
                        }
                        case 4098: {
                        java.net.ServerSocket recoveredValue75 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                        if (recoveredValue75 == null) {
                           java.net.Socket recoveredValue76 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                           int recoveredValue77 = ((java.net.Socket)(recoveredValue76)).getReceiveBufferSize();
                           int recoveredValue78 = recoveredValue77;
                           java.lang.Integer recoveredValue79 = java.lang.Integer.valueOf((int)(recoveredValue78));
                           java.lang.Object recoveredValue80 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue79));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue80;
                           return;
                        } else {
                           java.net.ServerSocket recoveredValue81 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                           int recoveredValue82 = ((java.net.ServerSocket)(recoveredValue81)).getReceiveBufferSize();
                           int recoveredValue83 = recoveredValue82;
                           java.lang.Integer recoveredValue84 = java.lang.Integer.valueOf((int)(recoveredValue83));
                           java.lang.Object recoveredValue85 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue84));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue85;
                           return;
                        }
                        }
                        case 4102: {
                        java.net.ServerSocket recoveredValue86 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                        if (recoveredValue86 == null) {
                           java.net.Socket recoveredValue87 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                           int recoveredValue88 = ((java.net.Socket)(recoveredValue87)).getSoTimeout();
                           int recoveredValue89 = recoveredValue88;
                           java.lang.Integer recoveredValue90 = java.lang.Integer.valueOf((int)(recoveredValue89));
                           java.lang.Object recoveredValue91 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue90));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue91;
                           return;
                        } else {
                           java.net.ServerSocket recoveredValue92 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                           int recoveredValue93 = ((java.net.ServerSocket)(recoveredValue92)).getSoTimeout();
                           int recoveredValue94 = recoveredValue93;
                           java.lang.Integer recoveredValue95 = java.lang.Integer.valueOf((int)(recoveredValue94));
                           java.lang.Object recoveredValue96 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue95));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue96;
                           return;
                        }
                        }
                        default: {
                        arg3[0] = 10022;
                        return;
                        }
                     }
                  } catch (java.lang.Exception recoveredValue97) {
                     arg3[0] = 10022;
                     ((java.lang.Object[])(arg2))[0] = null;
                     return;
                  }
               }
            }
            }
            case 6: {
            if (!(arg1 == 1)) {
               arg3[0] = 10022;
               return;
            }
            try {
               int recoveredValue98 = 0;
               int recoveredValue99 = 0;
               switch ((int)(arg1)) {
                  case -129: {
                  int recoveredValue100 = (int)(recoveredValue98);
                  int recoveredValue101 = (int)(recoveredValue99);
                  com.spire.presentation.packages.sprnaea recoveredValue102 = (com.spire.presentation.packages.sprnaea)(this);
                  looprecoveredValue103: while (true) {
                     if (!(0 != 0)) {
                        java.net.Socket recoveredValue104 = ((com.spire.presentation.packages.sprnaea)(recoveredValue102)).spr_u2031_;
                        int recoveredValue105 = ((java.net.Socket)(recoveredValue104)).getSoLinger();
                        int recoveredValue106 = recoveredValue105;
                        if (!(recoveredValue105 != -1)) {
                           java.lang.Integer recoveredValue107 = java.lang.Integer.valueOf((int)(1));
                           java.lang.Object recoveredValue108 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue107));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue108;
                           return;
                        }
                        java.lang.Integer recoveredValue109 = java.lang.Integer.valueOf((int)(0));
                        java.lang.Object recoveredValue110 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue109));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue110;
                        return;
                     }
                     int recoveredValue111 = (int)(recoveredValue100);
                     int recoveredValue112 = (int)(recoveredValue101);
                     com.spire.presentation.packages.sprnaea recoveredValue113 = (com.spire.presentation.packages.sprnaea)(recoveredValue102);
                     recoveredValue100 = recoveredValue111;
                     recoveredValue101 = recoveredValue112;
                     recoveredValue102 = recoveredValue113;
                     continue looprecoveredValue103;
                  }
                  }
                  case 1: {
                  java.net.Socket recoveredValue114 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                  boolean recoveredValue115 = ((java.net.Socket)(recoveredValue114)).getTcpNoDelay();
                  boolean recoveredValue116 = recoveredValue115;
                  if ((recoveredValue116 ? 1 : 0) == 0) {
                     java.lang.Integer recoveredValue117 = java.lang.Integer.valueOf((int)(0));
                     java.lang.Object recoveredValue118 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue117));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue118;
                     return;
                  } else {
                     java.lang.Integer recoveredValue119 = java.lang.Integer.valueOf((int)(1));
                     java.lang.Object recoveredValue120 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue119));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue120;
                     return;
                  }
                  }
                  case 4: {
                  java.net.ServerSocket recoveredValue121 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                  if (recoveredValue121 == null) {
                     java.net.Socket recoveredValue122 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                     boolean recoveredValue123 = ((java.net.Socket)(recoveredValue122)).getReuseAddress();
                     boolean recoveredValue124 = recoveredValue123;
                     if ((recoveredValue124 ? 1 : 0) == 0) {
                        java.lang.Integer recoveredValue125 = java.lang.Integer.valueOf((int)(0));
                        java.lang.Object recoveredValue126 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue125));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue126;
                        return;
                     } else {
                        java.lang.Integer recoveredValue127 = java.lang.Integer.valueOf((int)(1));
                        java.lang.Object recoveredValue128 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue127));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue128;
                        return;
                     }
                  } else {
                     java.net.ServerSocket recoveredValue129 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                     boolean recoveredValue130 = ((java.net.ServerSocket)(recoveredValue129)).getReuseAddress();
                     boolean recoveredValue131 = recoveredValue130;
                     if ((recoveredValue131 ? 1 : 0) == 0) {
                        java.lang.Integer recoveredValue132 = java.lang.Integer.valueOf((int)(0));
                        java.lang.Object recoveredValue133 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue132));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue133;
                        return;
                     } else {
                        java.lang.Integer recoveredValue134 = java.lang.Integer.valueOf((int)(1));
                        java.lang.Object recoveredValue135 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue134));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue135;
                        return;
                     }
                  }
                  }
                  case 8: {
                  java.net.Socket recoveredValue136 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                  boolean recoveredValue137 = ((java.net.Socket)(recoveredValue136)).getKeepAlive();
                  boolean recoveredValue138 = recoveredValue137;
                  if ((recoveredValue138 ? 1 : 0) == 0) {
                     java.lang.Integer recoveredValue139 = java.lang.Integer.valueOf((int)(0));
                     java.lang.Object recoveredValue140 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue139));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue140;
                     return;
                  } else {
                     java.lang.Integer recoveredValue141 = java.lang.Integer.valueOf((int)(1));
                     java.lang.Object recoveredValue142 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue141));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue142;
                     return;
                  }
                  }
                  case 128: {
                  java.net.Socket recoveredValue143 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                  int recoveredValue144 = ((java.net.Socket)(recoveredValue143)).getSoLinger();
                  int recoveredValue145 = recoveredValue144;
                  if (recoveredValue144 != -1) {
                     if (recoveredValue145 == 0) {
                        com.spire.presentation.packages.sprxria recoveredValue147 = new com.spire.presentation.packages.sprxria((boolean)(((0 & 1) != 0)), (int)(recoveredValue145));
                        com.spire.presentation.packages.sprxria recoveredValue148 = recoveredValue147;
                        ((java.lang.Object[])(arg2))[0] = recoveredValue148;
                        return;
                     } else {
                        com.spire.presentation.packages.sprxria recoveredValue149 = new com.spire.presentation.packages.sprxria((boolean)(((1 & 1) != 0)), (int)(recoveredValue145));
                        com.spire.presentation.packages.sprxria recoveredValue150 = recoveredValue149;
                        ((java.lang.Object[])(arg2))[0] = recoveredValue150;
                        return;
                     }
                  } else {
                     int recoveredValue151 = 0;
                     if (recoveredValue151 == 0) {
                        com.spire.presentation.packages.sprxria recoveredValue153 = new com.spire.presentation.packages.sprxria((boolean)(((0 & 1) != 0)), (int)(recoveredValue151));
                        com.spire.presentation.packages.sprxria recoveredValue154 = recoveredValue153;
                        ((java.lang.Object[])(arg2))[0] = recoveredValue154;
                        return;
                     } else {
                        com.spire.presentation.packages.sprxria recoveredValue155 = new com.spire.presentation.packages.sprxria((boolean)(((1 & 1) != 0)), (int)(recoveredValue151));
                        com.spire.presentation.packages.sprxria recoveredValue156 = recoveredValue155;
                        ((java.lang.Object[])(arg2))[0] = recoveredValue156;
                        return;
                     }
                  }
                  }
                  case 256: {
                  java.net.Socket recoveredValue157 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                  boolean recoveredValue158 = ((java.net.Socket)(recoveredValue157)).getOOBInline();
                  boolean recoveredValue159 = recoveredValue158;
                  if ((recoveredValue159 ? 1 : 0) == 0) {
                     java.lang.Integer recoveredValue160 = java.lang.Integer.valueOf((int)(0));
                     java.lang.Object recoveredValue161 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue160));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue161;
                     return;
                  } else {
                     java.lang.Integer recoveredValue162 = java.lang.Integer.valueOf((int)(1));
                     java.lang.Object recoveredValue163 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue162));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue163;
                     return;
                  }
                  }
                  case 4097: {
                  java.net.Socket recoveredValue164 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                  int recoveredValue165 = ((java.net.Socket)(recoveredValue164)).getSendBufferSize();
                  int recoveredValue166 = recoveredValue165;
                  java.lang.Integer recoveredValue167 = java.lang.Integer.valueOf((int)(recoveredValue166));
                  java.lang.Object recoveredValue168 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue167));
                  ((java.lang.Object[])(arg2))[0] = recoveredValue168;
                  return;
                  }
                  case 4098: {
                  java.net.ServerSocket recoveredValue169 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                  if (recoveredValue169 == null) {
                     java.net.Socket recoveredValue170 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                     int recoveredValue171 = ((java.net.Socket)(recoveredValue170)).getReceiveBufferSize();
                     int recoveredValue172 = recoveredValue171;
                     java.lang.Integer recoveredValue173 = java.lang.Integer.valueOf((int)(recoveredValue172));
                     java.lang.Object recoveredValue174 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue173));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue174;
                     return;
                  } else {
                     java.net.ServerSocket recoveredValue175 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                     int recoveredValue176 = ((java.net.ServerSocket)(recoveredValue175)).getReceiveBufferSize();
                     int recoveredValue177 = recoveredValue176;
                     java.lang.Integer recoveredValue178 = java.lang.Integer.valueOf((int)(recoveredValue177));
                     java.lang.Object recoveredValue179 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue178));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue179;
                     return;
                  }
                  }
                  case 4102: {
                  java.net.ServerSocket recoveredValue180 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                  if (recoveredValue180 == null) {
                     java.net.Socket recoveredValue181 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                     int recoveredValue182 = ((java.net.Socket)(recoveredValue181)).getSoTimeout();
                     int recoveredValue183 = recoveredValue182;
                     java.lang.Integer recoveredValue184 = java.lang.Integer.valueOf((int)(recoveredValue183));
                     java.lang.Object recoveredValue185 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue184));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue185;
                     return;
                  } else {
                     java.net.ServerSocket recoveredValue186 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                     int recoveredValue187 = ((java.net.ServerSocket)(recoveredValue186)).getSoTimeout();
                     int recoveredValue188 = recoveredValue187;
                     java.lang.Integer recoveredValue189 = java.lang.Integer.valueOf((int)(recoveredValue188));
                     java.lang.Object recoveredValue190 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue189));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue190;
                     return;
                  }
                  }
                  default: {
                  arg3[0] = 10022;
                  return;
                  }
               }
            } catch (java.lang.Exception recoveredValue191) {
               arg3[0] = 10022;
               ((java.lang.Object[])(arg2))[0] = null;
               return;
            }
            }
            case 17: {
            if (!(arg1 != 1)) {
               arg3[0] = 10042;
               return;
            }
            arg3[0] = 10022;
            return;
            }
            case 41: {
            arg3[0] = 10042;
            return;
            }
            default: {
            try {
               int recoveredValue192 = 0;
               int recoveredValue193 = 0;
               switch ((int)(arg1)) {
                  case -129: {
                  int recoveredValue194 = (int)(recoveredValue192);
                  int recoveredValue195 = (int)(recoveredValue193);
                  com.spire.presentation.packages.sprnaea recoveredValue196 = (com.spire.presentation.packages.sprnaea)(this);
                  looprecoveredValue197: while (true) {
                     if (!(0 != 0)) {
                        java.net.Socket recoveredValue198 = ((com.spire.presentation.packages.sprnaea)(recoveredValue196)).spr_u2031_;
                        int recoveredValue199 = ((java.net.Socket)(recoveredValue198)).getSoLinger();
                        int recoveredValue200 = recoveredValue199;
                        if (!(recoveredValue199 != -1)) {
                           java.lang.Integer recoveredValue201 = java.lang.Integer.valueOf((int)(1));
                           java.lang.Object recoveredValue202 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue201));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue202;
                           return;
                        }
                        java.lang.Integer recoveredValue203 = java.lang.Integer.valueOf((int)(0));
                        java.lang.Object recoveredValue204 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue203));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue204;
                        return;
                     }
                     int recoveredValue205 = (int)(recoveredValue194);
                     int recoveredValue206 = (int)(recoveredValue195);
                     com.spire.presentation.packages.sprnaea recoveredValue207 = (com.spire.presentation.packages.sprnaea)(recoveredValue196);
                     recoveredValue194 = recoveredValue205;
                     recoveredValue195 = recoveredValue206;
                     recoveredValue196 = recoveredValue207;
                     continue looprecoveredValue197;
                  }
                  }
                  case 1: {
                  java.net.Socket recoveredValue208 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                  boolean recoveredValue209 = ((java.net.Socket)(recoveredValue208)).getTcpNoDelay();
                  boolean recoveredValue210 = recoveredValue209;
                  if ((recoveredValue210 ? 1 : 0) == 0) {
                     java.lang.Integer recoveredValue211 = java.lang.Integer.valueOf((int)(0));
                     java.lang.Object recoveredValue212 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue211));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue212;
                     return;
                  } else {
                     java.lang.Integer recoveredValue213 = java.lang.Integer.valueOf((int)(1));
                     java.lang.Object recoveredValue214 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue213));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue214;
                     return;
                  }
                  }
                  case 4: {
                  java.net.ServerSocket recoveredValue215 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                  if (recoveredValue215 == null) {
                     java.net.Socket recoveredValue216 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                     boolean recoveredValue217 = ((java.net.Socket)(recoveredValue216)).getReuseAddress();
                     boolean recoveredValue218 = recoveredValue217;
                     if ((recoveredValue218 ? 1 : 0) == 0) {
                        java.lang.Integer recoveredValue219 = java.lang.Integer.valueOf((int)(0));
                        java.lang.Object recoveredValue220 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue219));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue220;
                        return;
                     } else {
                        java.lang.Integer recoveredValue221 = java.lang.Integer.valueOf((int)(1));
                        java.lang.Object recoveredValue222 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue221));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue222;
                        return;
                     }
                  } else {
                     java.net.ServerSocket recoveredValue223 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                     boolean recoveredValue224 = ((java.net.ServerSocket)(recoveredValue223)).getReuseAddress();
                     boolean recoveredValue225 = recoveredValue224;
                     if ((recoveredValue225 ? 1 : 0) == 0) {
                        java.lang.Integer recoveredValue226 = java.lang.Integer.valueOf((int)(0));
                        java.lang.Object recoveredValue227 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue226));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue227;
                        return;
                     } else {
                        java.lang.Integer recoveredValue228 = java.lang.Integer.valueOf((int)(1));
                        java.lang.Object recoveredValue229 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue228));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue229;
                        return;
                     }
                  }
                  }
                  case 8: {
                  java.net.Socket recoveredValue230 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                  boolean recoveredValue231 = ((java.net.Socket)(recoveredValue230)).getKeepAlive();
                  boolean recoveredValue232 = recoveredValue231;
                  if ((recoveredValue232 ? 1 : 0) == 0) {
                     java.lang.Integer recoveredValue233 = java.lang.Integer.valueOf((int)(0));
                     java.lang.Object recoveredValue234 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue233));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue234;
                     return;
                  } else {
                     java.lang.Integer recoveredValue235 = java.lang.Integer.valueOf((int)(1));
                     java.lang.Object recoveredValue236 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue235));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue236;
                     return;
                  }
                  }
                  case 128: {
                  java.net.Socket recoveredValue237 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                  int recoveredValue238 = ((java.net.Socket)(recoveredValue237)).getSoLinger();
                  int recoveredValue239 = recoveredValue238;
                  if (recoveredValue238 != -1) {
                     if (recoveredValue239 == 0) {
                        com.spire.presentation.packages.sprxria recoveredValue241 = new com.spire.presentation.packages.sprxria((boolean)(((0 & 1) != 0)), (int)(recoveredValue239));
                        com.spire.presentation.packages.sprxria recoveredValue242 = recoveredValue241;
                        ((java.lang.Object[])(arg2))[0] = recoveredValue242;
                        return;
                     } else {
                        com.spire.presentation.packages.sprxria recoveredValue243 = new com.spire.presentation.packages.sprxria((boolean)(((1 & 1) != 0)), (int)(recoveredValue239));
                        com.spire.presentation.packages.sprxria recoveredValue244 = recoveredValue243;
                        ((java.lang.Object[])(arg2))[0] = recoveredValue244;
                        return;
                     }
                  } else {
                     int recoveredValue245 = 0;
                     if (recoveredValue245 == 0) {
                        com.spire.presentation.packages.sprxria recoveredValue247 = new com.spire.presentation.packages.sprxria((boolean)(((0 & 1) != 0)), (int)(recoveredValue245));
                        com.spire.presentation.packages.sprxria recoveredValue248 = recoveredValue247;
                        ((java.lang.Object[])(arg2))[0] = recoveredValue248;
                        return;
                     } else {
                        com.spire.presentation.packages.sprxria recoveredValue249 = new com.spire.presentation.packages.sprxria((boolean)(((1 & 1) != 0)), (int)(recoveredValue245));
                        com.spire.presentation.packages.sprxria recoveredValue250 = recoveredValue249;
                        ((java.lang.Object[])(arg2))[0] = recoveredValue250;
                        return;
                     }
                  }
                  }
                  case 256: {
                  java.net.Socket recoveredValue251 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                  boolean recoveredValue252 = ((java.net.Socket)(recoveredValue251)).getOOBInline();
                  boolean recoveredValue253 = recoveredValue252;
                  if ((recoveredValue253 ? 1 : 0) == 0) {
                     java.lang.Integer recoveredValue254 = java.lang.Integer.valueOf((int)(0));
                     java.lang.Object recoveredValue255 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue254));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue255;
                     return;
                  } else {
                     java.lang.Integer recoveredValue256 = java.lang.Integer.valueOf((int)(1));
                     java.lang.Object recoveredValue257 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue256));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue257;
                     return;
                  }
                  }
                  case 4097: {
                  java.net.Socket recoveredValue258 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                  int recoveredValue259 = ((java.net.Socket)(recoveredValue258)).getSendBufferSize();
                  int recoveredValue260 = recoveredValue259;
                  java.lang.Integer recoveredValue261 = java.lang.Integer.valueOf((int)(recoveredValue260));
                  java.lang.Object recoveredValue262 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue261));
                  ((java.lang.Object[])(arg2))[0] = recoveredValue262;
                  return;
                  }
                  case 4098: {
                  java.net.ServerSocket recoveredValue263 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                  if (recoveredValue263 == null) {
                     java.net.Socket recoveredValue264 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                     int recoveredValue265 = ((java.net.Socket)(recoveredValue264)).getReceiveBufferSize();
                     int recoveredValue266 = recoveredValue265;
                     java.lang.Integer recoveredValue267 = java.lang.Integer.valueOf((int)(recoveredValue266));
                     java.lang.Object recoveredValue268 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue267));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue268;
                     return;
                  } else {
                     java.net.ServerSocket recoveredValue269 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                     int recoveredValue270 = ((java.net.ServerSocket)(recoveredValue269)).getReceiveBufferSize();
                     int recoveredValue271 = recoveredValue270;
                     java.lang.Integer recoveredValue272 = java.lang.Integer.valueOf((int)(recoveredValue271));
                     java.lang.Object recoveredValue273 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue272));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue273;
                     return;
                  }
                  }
                  case 4102: {
                  java.net.ServerSocket recoveredValue274 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                  if (recoveredValue274 == null) {
                     java.net.Socket recoveredValue275 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                     int recoveredValue276 = ((java.net.Socket)(recoveredValue275)).getSoTimeout();
                     int recoveredValue277 = recoveredValue276;
                     java.lang.Integer recoveredValue278 = java.lang.Integer.valueOf((int)(recoveredValue277));
                     java.lang.Object recoveredValue279 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue278));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue279;
                     return;
                  } else {
                     java.net.ServerSocket recoveredValue280 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                     int recoveredValue281 = ((java.net.ServerSocket)(recoveredValue280)).getSoTimeout();
                     int recoveredValue282 = recoveredValue281;
                     java.lang.Integer recoveredValue283 = java.lang.Integer.valueOf((int)(recoveredValue282));
                     java.lang.Object recoveredValue284 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue283));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue284;
                     return;
                  }
                  }
                  default: {
                  arg3[0] = 10022;
                  return;
                  }
               }
            } catch (java.lang.Exception recoveredValue285) {
               arg3[0] = 10022;
               ((java.lang.Object[])(arg2))[0] = null;
               return;
            }
            }
         }
      } else {
         java.net.ServerSocket recoveredValue286 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
         if (!(recoveredValue286 != null)) {
            arg3[0] = 10022;
            return;
         }
         switch ((int)(arg0)) {
            case 0: {
            int recoveredValue287 = (int)(arg1);
            looprecoveredValue288: while (true) {
               if (0 != 0) {
                  int recoveredValue289 = (int)(recoveredValue287);
                  recoveredValue287 = recoveredValue289;
                  continue looprecoveredValue288;
               } else {
                  if (!(recoveredValue287 == 1)) {
                     arg3[0] = 10042;
                     return;
                  }
                  try {
                     int recoveredValue290 = 0;
                     int recoveredValue291 = 0;
                     switch ((int)(arg1)) {
                        case -129: {
                        int recoveredValue292 = (int)(recoveredValue290);
                        int recoveredValue293 = (int)(recoveredValue291);
                        com.spire.presentation.packages.sprnaea recoveredValue294 = (com.spire.presentation.packages.sprnaea)(this);
                        looprecoveredValue295: while (true) {
                           if (!(0 != 0)) {
                              java.net.Socket recoveredValue296 = ((com.spire.presentation.packages.sprnaea)(recoveredValue294)).spr_u2031_;
                              int recoveredValue297 = ((java.net.Socket)(recoveredValue296)).getSoLinger();
                              int recoveredValue298 = recoveredValue297;
                              if (!(recoveredValue297 != -1)) {
                                 java.lang.Integer recoveredValue299 = java.lang.Integer.valueOf((int)(1));
                                 java.lang.Object recoveredValue300 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue299));
                                 ((java.lang.Object[])(arg2))[0] = recoveredValue300;
                                 return;
                              }
                              java.lang.Integer recoveredValue301 = java.lang.Integer.valueOf((int)(0));
                              java.lang.Object recoveredValue302 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue301));
                              ((java.lang.Object[])(arg2))[0] = recoveredValue302;
                              return;
                           }
                           int recoveredValue303 = (int)(recoveredValue292);
                           int recoveredValue304 = (int)(recoveredValue293);
                           com.spire.presentation.packages.sprnaea recoveredValue305 = (com.spire.presentation.packages.sprnaea)(recoveredValue294);
                           recoveredValue292 = recoveredValue303;
                           recoveredValue293 = recoveredValue304;
                           recoveredValue294 = recoveredValue305;
                           continue looprecoveredValue295;
                        }
                        }
                        case 1: {
                        java.net.Socket recoveredValue306 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                        boolean recoveredValue307 = ((java.net.Socket)(recoveredValue306)).getTcpNoDelay();
                        boolean recoveredValue308 = recoveredValue307;
                        if ((recoveredValue308 ? 1 : 0) == 0) {
                           java.lang.Integer recoveredValue309 = java.lang.Integer.valueOf((int)(0));
                           java.lang.Object recoveredValue310 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue309));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue310;
                           return;
                        } else {
                           java.lang.Integer recoveredValue311 = java.lang.Integer.valueOf((int)(1));
                           java.lang.Object recoveredValue312 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue311));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue312;
                           return;
                        }
                        }
                        case 4: {
                        java.net.ServerSocket recoveredValue313 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                        if (recoveredValue313 == null) {
                           java.net.Socket recoveredValue314 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                           boolean recoveredValue315 = ((java.net.Socket)(recoveredValue314)).getReuseAddress();
                           boolean recoveredValue316 = recoveredValue315;
                           if ((recoveredValue316 ? 1 : 0) == 0) {
                              java.lang.Integer recoveredValue317 = java.lang.Integer.valueOf((int)(0));
                              java.lang.Object recoveredValue318 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue317));
                              ((java.lang.Object[])(arg2))[0] = recoveredValue318;
                              return;
                           } else {
                              java.lang.Integer recoveredValue319 = java.lang.Integer.valueOf((int)(1));
                              java.lang.Object recoveredValue320 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue319));
                              ((java.lang.Object[])(arg2))[0] = recoveredValue320;
                              return;
                           }
                        } else {
                           java.net.ServerSocket recoveredValue321 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                           boolean recoveredValue322 = ((java.net.ServerSocket)(recoveredValue321)).getReuseAddress();
                           boolean recoveredValue323 = recoveredValue322;
                           if ((recoveredValue323 ? 1 : 0) == 0) {
                              java.lang.Integer recoveredValue324 = java.lang.Integer.valueOf((int)(0));
                              java.lang.Object recoveredValue325 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue324));
                              ((java.lang.Object[])(arg2))[0] = recoveredValue325;
                              return;
                           } else {
                              java.lang.Integer recoveredValue326 = java.lang.Integer.valueOf((int)(1));
                              java.lang.Object recoveredValue327 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue326));
                              ((java.lang.Object[])(arg2))[0] = recoveredValue327;
                              return;
                           }
                        }
                        }
                        case 8: {
                        java.net.Socket recoveredValue328 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                        boolean recoveredValue329 = ((java.net.Socket)(recoveredValue328)).getKeepAlive();
                        boolean recoveredValue330 = recoveredValue329;
                        if ((recoveredValue330 ? 1 : 0) == 0) {
                           java.lang.Integer recoveredValue331 = java.lang.Integer.valueOf((int)(0));
                           java.lang.Object recoveredValue332 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue331));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue332;
                           return;
                        } else {
                           java.lang.Integer recoveredValue333 = java.lang.Integer.valueOf((int)(1));
                           java.lang.Object recoveredValue334 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue333));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue334;
                           return;
                        }
                        }
                        case 128: {
                        java.net.Socket recoveredValue335 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                        int recoveredValue336 = ((java.net.Socket)(recoveredValue335)).getSoLinger();
                        int recoveredValue337 = recoveredValue336;
                        if (recoveredValue336 != -1) {
                           if (recoveredValue337 == 0) {
                              com.spire.presentation.packages.sprxria recoveredValue339 = new com.spire.presentation.packages.sprxria((boolean)(((0 & 1) != 0)), (int)(recoveredValue337));
                              com.spire.presentation.packages.sprxria recoveredValue340 = recoveredValue339;
                              ((java.lang.Object[])(arg2))[0] = recoveredValue340;
                              return;
                           } else {
                              com.spire.presentation.packages.sprxria recoveredValue341 = new com.spire.presentation.packages.sprxria((boolean)(((1 & 1) != 0)), (int)(recoveredValue337));
                              com.spire.presentation.packages.sprxria recoveredValue342 = recoveredValue341;
                              ((java.lang.Object[])(arg2))[0] = recoveredValue342;
                              return;
                           }
                        } else {
                           int recoveredValue343 = 0;
                           if (recoveredValue343 == 0) {
                              com.spire.presentation.packages.sprxria recoveredValue345 = new com.spire.presentation.packages.sprxria((boolean)(((0 & 1) != 0)), (int)(recoveredValue343));
                              com.spire.presentation.packages.sprxria recoveredValue346 = recoveredValue345;
                              ((java.lang.Object[])(arg2))[0] = recoveredValue346;
                              return;
                           } else {
                              com.spire.presentation.packages.sprxria recoveredValue347 = new com.spire.presentation.packages.sprxria((boolean)(((1 & 1) != 0)), (int)(recoveredValue343));
                              com.spire.presentation.packages.sprxria recoveredValue348 = recoveredValue347;
                              ((java.lang.Object[])(arg2))[0] = recoveredValue348;
                              return;
                           }
                        }
                        }
                        case 256: {
                        java.net.Socket recoveredValue349 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                        boolean recoveredValue350 = ((java.net.Socket)(recoveredValue349)).getOOBInline();
                        boolean recoveredValue351 = recoveredValue350;
                        if ((recoveredValue351 ? 1 : 0) == 0) {
                           java.lang.Integer recoveredValue352 = java.lang.Integer.valueOf((int)(0));
                           java.lang.Object recoveredValue353 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue352));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue353;
                           return;
                        } else {
                           java.lang.Integer recoveredValue354 = java.lang.Integer.valueOf((int)(1));
                           java.lang.Object recoveredValue355 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue354));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue355;
                           return;
                        }
                        }
                        case 4097: {
                        java.net.Socket recoveredValue356 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                        int recoveredValue357 = ((java.net.Socket)(recoveredValue356)).getSendBufferSize();
                        int recoveredValue358 = recoveredValue357;
                        java.lang.Integer recoveredValue359 = java.lang.Integer.valueOf((int)(recoveredValue358));
                        java.lang.Object recoveredValue360 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue359));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue360;
                        return;
                        }
                        case 4098: {
                        java.net.ServerSocket recoveredValue361 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                        if (recoveredValue361 == null) {
                           java.net.Socket recoveredValue362 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                           int recoveredValue363 = ((java.net.Socket)(recoveredValue362)).getReceiveBufferSize();
                           int recoveredValue364 = recoveredValue363;
                           java.lang.Integer recoveredValue365 = java.lang.Integer.valueOf((int)(recoveredValue364));
                           java.lang.Object recoveredValue366 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue365));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue366;
                           return;
                        } else {
                           java.net.ServerSocket recoveredValue367 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                           int recoveredValue368 = ((java.net.ServerSocket)(recoveredValue367)).getReceiveBufferSize();
                           int recoveredValue369 = recoveredValue368;
                           java.lang.Integer recoveredValue370 = java.lang.Integer.valueOf((int)(recoveredValue369));
                           java.lang.Object recoveredValue371 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue370));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue371;
                           return;
                        }
                        }
                        case 4102: {
                        java.net.ServerSocket recoveredValue372 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                        if (recoveredValue372 == null) {
                           java.net.Socket recoveredValue373 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                           int recoveredValue374 = ((java.net.Socket)(recoveredValue373)).getSoTimeout();
                           int recoveredValue375 = recoveredValue374;
                           java.lang.Integer recoveredValue376 = java.lang.Integer.valueOf((int)(recoveredValue375));
                           java.lang.Object recoveredValue377 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue376));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue377;
                           return;
                        } else {
                           java.net.ServerSocket recoveredValue378 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                           int recoveredValue379 = ((java.net.ServerSocket)(recoveredValue378)).getSoTimeout();
                           int recoveredValue380 = recoveredValue379;
                           java.lang.Integer recoveredValue381 = java.lang.Integer.valueOf((int)(recoveredValue380));
                           java.lang.Object recoveredValue382 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue381));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue382;
                           return;
                        }
                        }
                        default: {
                        arg3[0] = 10022;
                        return;
                        }
                     }
                  } catch (java.lang.Exception recoveredValue383) {
                     arg3[0] = 10022;
                     ((java.lang.Object[])(arg2))[0] = null;
                     return;
                  }
               }
            }
            }
            case 6: {
            if (!(arg1 == 1)) {
               arg3[0] = 10022;
               return;
            }
            try {
               int recoveredValue384 = 0;
               int recoveredValue385 = 0;
               switch ((int)(arg1)) {
                  case -129: {
                  int recoveredValue386 = (int)(recoveredValue384);
                  int recoveredValue387 = (int)(recoveredValue385);
                  com.spire.presentation.packages.sprnaea recoveredValue388 = (com.spire.presentation.packages.sprnaea)(this);
                  looprecoveredValue389: while (true) {
                     if (!(0 != 0)) {
                        java.net.Socket recoveredValue390 = ((com.spire.presentation.packages.sprnaea)(recoveredValue388)).spr_u2031_;
                        int recoveredValue391 = ((java.net.Socket)(recoveredValue390)).getSoLinger();
                        int recoveredValue392 = recoveredValue391;
                        if (!(recoveredValue391 != -1)) {
                           java.lang.Integer recoveredValue393 = java.lang.Integer.valueOf((int)(1));
                           java.lang.Object recoveredValue394 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue393));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue394;
                           return;
                        }
                        java.lang.Integer recoveredValue395 = java.lang.Integer.valueOf((int)(0));
                        java.lang.Object recoveredValue396 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue395));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue396;
                        return;
                     }
                     int recoveredValue397 = (int)(recoveredValue386);
                     int recoveredValue398 = (int)(recoveredValue387);
                     com.spire.presentation.packages.sprnaea recoveredValue399 = (com.spire.presentation.packages.sprnaea)(recoveredValue388);
                     recoveredValue386 = recoveredValue397;
                     recoveredValue387 = recoveredValue398;
                     recoveredValue388 = recoveredValue399;
                     continue looprecoveredValue389;
                  }
                  }
                  case 1: {
                  java.net.Socket recoveredValue400 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                  boolean recoveredValue401 = ((java.net.Socket)(recoveredValue400)).getTcpNoDelay();
                  boolean recoveredValue402 = recoveredValue401;
                  if ((recoveredValue402 ? 1 : 0) == 0) {
                     java.lang.Integer recoveredValue403 = java.lang.Integer.valueOf((int)(0));
                     java.lang.Object recoveredValue404 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue403));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue404;
                     return;
                  } else {
                     java.lang.Integer recoveredValue405 = java.lang.Integer.valueOf((int)(1));
                     java.lang.Object recoveredValue406 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue405));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue406;
                     return;
                  }
                  }
                  case 4: {
                  java.net.ServerSocket recoveredValue407 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                  if (recoveredValue407 == null) {
                     java.net.Socket recoveredValue408 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                     boolean recoveredValue409 = ((java.net.Socket)(recoveredValue408)).getReuseAddress();
                     boolean recoveredValue410 = recoveredValue409;
                     if ((recoveredValue410 ? 1 : 0) == 0) {
                        java.lang.Integer recoveredValue411 = java.lang.Integer.valueOf((int)(0));
                        java.lang.Object recoveredValue412 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue411));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue412;
                        return;
                     } else {
                        java.lang.Integer recoveredValue413 = java.lang.Integer.valueOf((int)(1));
                        java.lang.Object recoveredValue414 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue413));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue414;
                        return;
                     }
                  } else {
                     java.net.ServerSocket recoveredValue415 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                     boolean recoveredValue416 = ((java.net.ServerSocket)(recoveredValue415)).getReuseAddress();
                     boolean recoveredValue417 = recoveredValue416;
                     if ((recoveredValue417 ? 1 : 0) == 0) {
                        java.lang.Integer recoveredValue418 = java.lang.Integer.valueOf((int)(0));
                        java.lang.Object recoveredValue419 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue418));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue419;
                        return;
                     } else {
                        java.lang.Integer recoveredValue420 = java.lang.Integer.valueOf((int)(1));
                        java.lang.Object recoveredValue421 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue420));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue421;
                        return;
                     }
                  }
                  }
                  case 8: {
                  java.net.Socket recoveredValue422 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                  boolean recoveredValue423 = ((java.net.Socket)(recoveredValue422)).getKeepAlive();
                  boolean recoveredValue424 = recoveredValue423;
                  if ((recoveredValue424 ? 1 : 0) == 0) {
                     java.lang.Integer recoveredValue425 = java.lang.Integer.valueOf((int)(0));
                     java.lang.Object recoveredValue426 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue425));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue426;
                     return;
                  } else {
                     java.lang.Integer recoveredValue427 = java.lang.Integer.valueOf((int)(1));
                     java.lang.Object recoveredValue428 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue427));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue428;
                     return;
                  }
                  }
                  case 128: {
                  java.net.Socket recoveredValue429 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                  int recoveredValue430 = ((java.net.Socket)(recoveredValue429)).getSoLinger();
                  int recoveredValue431 = recoveredValue430;
                  if (recoveredValue430 != -1) {
                     if (recoveredValue431 == 0) {
                        com.spire.presentation.packages.sprxria recoveredValue433 = new com.spire.presentation.packages.sprxria((boolean)(((0 & 1) != 0)), (int)(recoveredValue431));
                        com.spire.presentation.packages.sprxria recoveredValue434 = recoveredValue433;
                        ((java.lang.Object[])(arg2))[0] = recoveredValue434;
                        return;
                     } else {
                        com.spire.presentation.packages.sprxria recoveredValue435 = new com.spire.presentation.packages.sprxria((boolean)(((1 & 1) != 0)), (int)(recoveredValue431));
                        com.spire.presentation.packages.sprxria recoveredValue436 = recoveredValue435;
                        ((java.lang.Object[])(arg2))[0] = recoveredValue436;
                        return;
                     }
                  } else {
                     int recoveredValue437 = 0;
                     if (recoveredValue437 == 0) {
                        com.spire.presentation.packages.sprxria recoveredValue439 = new com.spire.presentation.packages.sprxria((boolean)(((0 & 1) != 0)), (int)(recoveredValue437));
                        com.spire.presentation.packages.sprxria recoveredValue440 = recoveredValue439;
                        ((java.lang.Object[])(arg2))[0] = recoveredValue440;
                        return;
                     } else {
                        com.spire.presentation.packages.sprxria recoveredValue441 = new com.spire.presentation.packages.sprxria((boolean)(((1 & 1) != 0)), (int)(recoveredValue437));
                        com.spire.presentation.packages.sprxria recoveredValue442 = recoveredValue441;
                        ((java.lang.Object[])(arg2))[0] = recoveredValue442;
                        return;
                     }
                  }
                  }
                  case 256: {
                  java.net.Socket recoveredValue443 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                  boolean recoveredValue444 = ((java.net.Socket)(recoveredValue443)).getOOBInline();
                  boolean recoveredValue445 = recoveredValue444;
                  if ((recoveredValue445 ? 1 : 0) == 0) {
                     java.lang.Integer recoveredValue446 = java.lang.Integer.valueOf((int)(0));
                     java.lang.Object recoveredValue447 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue446));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue447;
                     return;
                  } else {
                     java.lang.Integer recoveredValue448 = java.lang.Integer.valueOf((int)(1));
                     java.lang.Object recoveredValue449 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue448));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue449;
                     return;
                  }
                  }
                  case 4097: {
                  java.net.Socket recoveredValue450 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                  int recoveredValue451 = ((java.net.Socket)(recoveredValue450)).getSendBufferSize();
                  int recoveredValue452 = recoveredValue451;
                  java.lang.Integer recoveredValue453 = java.lang.Integer.valueOf((int)(recoveredValue452));
                  java.lang.Object recoveredValue454 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue453));
                  ((java.lang.Object[])(arg2))[0] = recoveredValue454;
                  return;
                  }
                  case 4098: {
                  java.net.ServerSocket recoveredValue455 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                  if (recoveredValue455 == null) {
                     java.net.Socket recoveredValue456 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                     int recoveredValue457 = ((java.net.Socket)(recoveredValue456)).getReceiveBufferSize();
                     int recoveredValue458 = recoveredValue457;
                     java.lang.Integer recoveredValue459 = java.lang.Integer.valueOf((int)(recoveredValue458));
                     java.lang.Object recoveredValue460 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue459));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue460;
                     return;
                  } else {
                     java.net.ServerSocket recoveredValue461 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                     int recoveredValue462 = ((java.net.ServerSocket)(recoveredValue461)).getReceiveBufferSize();
                     int recoveredValue463 = recoveredValue462;
                     java.lang.Integer recoveredValue464 = java.lang.Integer.valueOf((int)(recoveredValue463));
                     java.lang.Object recoveredValue465 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue464));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue465;
                     return;
                  }
                  }
                  case 4102: {
                  java.net.ServerSocket recoveredValue466 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                  if (recoveredValue466 == null) {
                     java.net.Socket recoveredValue467 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                     int recoveredValue468 = ((java.net.Socket)(recoveredValue467)).getSoTimeout();
                     int recoveredValue469 = recoveredValue468;
                     java.lang.Integer recoveredValue470 = java.lang.Integer.valueOf((int)(recoveredValue469));
                     java.lang.Object recoveredValue471 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue470));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue471;
                     return;
                  } else {
                     java.net.ServerSocket recoveredValue472 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                     int recoveredValue473 = ((java.net.ServerSocket)(recoveredValue472)).getSoTimeout();
                     int recoveredValue474 = recoveredValue473;
                     java.lang.Integer recoveredValue475 = java.lang.Integer.valueOf((int)(recoveredValue474));
                     java.lang.Object recoveredValue476 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue475));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue476;
                     return;
                  }
                  }
                  default: {
                  arg3[0] = 10022;
                  return;
                  }
               }
            } catch (java.lang.Exception recoveredValue477) {
               arg3[0] = 10022;
               ((java.lang.Object[])(arg2))[0] = null;
               return;
            }
            }
            case 17: {
            if (!(arg1 != 1)) {
               arg3[0] = 10042;
               return;
            }
            arg3[0] = 10022;
            return;
            }
            case 41: {
            arg3[0] = 10042;
            return;
            }
            default: {
            try {
               int recoveredValue478 = 0;
               int recoveredValue479 = 0;
               switch ((int)(arg1)) {
                  case -129: {
                  int recoveredValue480 = (int)(recoveredValue478);
                  int recoveredValue481 = (int)(recoveredValue479);
                  com.spire.presentation.packages.sprnaea recoveredValue482 = (com.spire.presentation.packages.sprnaea)(this);
                  looprecoveredValue483: while (true) {
                     if (!(0 != 0)) {
                        java.net.Socket recoveredValue484 = ((com.spire.presentation.packages.sprnaea)(recoveredValue482)).spr_u2031_;
                        int recoveredValue485 = ((java.net.Socket)(recoveredValue484)).getSoLinger();
                        int recoveredValue486 = recoveredValue485;
                        if (!(recoveredValue485 != -1)) {
                           java.lang.Integer recoveredValue487 = java.lang.Integer.valueOf((int)(1));
                           java.lang.Object recoveredValue488 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue487));
                           ((java.lang.Object[])(arg2))[0] = recoveredValue488;
                           return;
                        }
                        java.lang.Integer recoveredValue489 = java.lang.Integer.valueOf((int)(0));
                        java.lang.Object recoveredValue490 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue489));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue490;
                        return;
                     }
                     int recoveredValue491 = (int)(recoveredValue480);
                     int recoveredValue492 = (int)(recoveredValue481);
                     com.spire.presentation.packages.sprnaea recoveredValue493 = (com.spire.presentation.packages.sprnaea)(recoveredValue482);
                     recoveredValue480 = recoveredValue491;
                     recoveredValue481 = recoveredValue492;
                     recoveredValue482 = recoveredValue493;
                     continue looprecoveredValue483;
                  }
                  }
                  case 1: {
                  java.net.Socket recoveredValue494 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                  boolean recoveredValue495 = ((java.net.Socket)(recoveredValue494)).getTcpNoDelay();
                  boolean recoveredValue496 = recoveredValue495;
                  if ((recoveredValue496 ? 1 : 0) == 0) {
                     java.lang.Integer recoveredValue497 = java.lang.Integer.valueOf((int)(0));
                     java.lang.Object recoveredValue498 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue497));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue498;
                     return;
                  } else {
                     java.lang.Integer recoveredValue499 = java.lang.Integer.valueOf((int)(1));
                     java.lang.Object recoveredValue500 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue499));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue500;
                     return;
                  }
                  }
                  case 4: {
                  java.net.ServerSocket recoveredValue501 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                  if (recoveredValue501 == null) {
                     java.net.Socket recoveredValue502 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                     boolean recoveredValue503 = ((java.net.Socket)(recoveredValue502)).getReuseAddress();
                     boolean recoveredValue504 = recoveredValue503;
                     if ((recoveredValue504 ? 1 : 0) == 0) {
                        java.lang.Integer recoveredValue505 = java.lang.Integer.valueOf((int)(0));
                        java.lang.Object recoveredValue506 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue505));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue506;
                        return;
                     } else {
                        java.lang.Integer recoveredValue507 = java.lang.Integer.valueOf((int)(1));
                        java.lang.Object recoveredValue508 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue507));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue508;
                        return;
                     }
                  } else {
                     java.net.ServerSocket recoveredValue509 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                     boolean recoveredValue510 = ((java.net.ServerSocket)(recoveredValue509)).getReuseAddress();
                     boolean recoveredValue511 = recoveredValue510;
                     if ((recoveredValue511 ? 1 : 0) == 0) {
                        java.lang.Integer recoveredValue512 = java.lang.Integer.valueOf((int)(0));
                        java.lang.Object recoveredValue513 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue512));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue513;
                        return;
                     } else {
                        java.lang.Integer recoveredValue514 = java.lang.Integer.valueOf((int)(1));
                        java.lang.Object recoveredValue515 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue514));
                        ((java.lang.Object[])(arg2))[0] = recoveredValue515;
                        return;
                     }
                  }
                  }
                  case 8: {
                  java.net.Socket recoveredValue516 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                  boolean recoveredValue517 = ((java.net.Socket)(recoveredValue516)).getKeepAlive();
                  boolean recoveredValue518 = recoveredValue517;
                  if ((recoveredValue518 ? 1 : 0) == 0) {
                     java.lang.Integer recoveredValue519 = java.lang.Integer.valueOf((int)(0));
                     java.lang.Object recoveredValue520 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue519));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue520;
                     return;
                  } else {
                     java.lang.Integer recoveredValue521 = java.lang.Integer.valueOf((int)(1));
                     java.lang.Object recoveredValue522 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue521));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue522;
                     return;
                  }
                  }
                  case 128: {
                  java.net.Socket recoveredValue523 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                  int recoveredValue524 = ((java.net.Socket)(recoveredValue523)).getSoLinger();
                  int recoveredValue525 = recoveredValue524;
                  if (recoveredValue524 != -1) {
                     if (recoveredValue525 == 0) {
                        com.spire.presentation.packages.sprxria recoveredValue527 = new com.spire.presentation.packages.sprxria((boolean)(((0 & 1) != 0)), (int)(recoveredValue525));
                        com.spire.presentation.packages.sprxria recoveredValue528 = recoveredValue527;
                        ((java.lang.Object[])(arg2))[0] = recoveredValue528;
                        return;
                     } else {
                        com.spire.presentation.packages.sprxria recoveredValue529 = new com.spire.presentation.packages.sprxria((boolean)(((1 & 1) != 0)), (int)(recoveredValue525));
                        com.spire.presentation.packages.sprxria recoveredValue530 = recoveredValue529;
                        ((java.lang.Object[])(arg2))[0] = recoveredValue530;
                        return;
                     }
                  } else {
                     int recoveredValue531 = 0;
                     if (recoveredValue531 == 0) {
                        com.spire.presentation.packages.sprxria recoveredValue533 = new com.spire.presentation.packages.sprxria((boolean)(((0 & 1) != 0)), (int)(recoveredValue531));
                        com.spire.presentation.packages.sprxria recoveredValue534 = recoveredValue533;
                        ((java.lang.Object[])(arg2))[0] = recoveredValue534;
                        return;
                     } else {
                        com.spire.presentation.packages.sprxria recoveredValue535 = new com.spire.presentation.packages.sprxria((boolean)(((1 & 1) != 0)), (int)(recoveredValue531));
                        com.spire.presentation.packages.sprxria recoveredValue536 = recoveredValue535;
                        ((java.lang.Object[])(arg2))[0] = recoveredValue536;
                        return;
                     }
                  }
                  }
                  case 256: {
                  java.net.Socket recoveredValue537 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                  boolean recoveredValue538 = ((java.net.Socket)(recoveredValue537)).getOOBInline();
                  boolean recoveredValue539 = recoveredValue538;
                  if ((recoveredValue539 ? 1 : 0) == 0) {
                     java.lang.Integer recoveredValue540 = java.lang.Integer.valueOf((int)(0));
                     java.lang.Object recoveredValue541 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue540));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue541;
                     return;
                  } else {
                     java.lang.Integer recoveredValue542 = java.lang.Integer.valueOf((int)(1));
                     java.lang.Object recoveredValue543 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue542));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue543;
                     return;
                  }
                  }
                  case 4097: {
                  java.net.Socket recoveredValue544 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                  int recoveredValue545 = ((java.net.Socket)(recoveredValue544)).getSendBufferSize();
                  int recoveredValue546 = recoveredValue545;
                  java.lang.Integer recoveredValue547 = java.lang.Integer.valueOf((int)(recoveredValue546));
                  java.lang.Object recoveredValue548 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue547));
                  ((java.lang.Object[])(arg2))[0] = recoveredValue548;
                  return;
                  }
                  case 4098: {
                  java.net.ServerSocket recoveredValue549 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                  if (recoveredValue549 == null) {
                     java.net.Socket recoveredValue550 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                     int recoveredValue551 = ((java.net.Socket)(recoveredValue550)).getReceiveBufferSize();
                     int recoveredValue552 = recoveredValue551;
                     java.lang.Integer recoveredValue553 = java.lang.Integer.valueOf((int)(recoveredValue552));
                     java.lang.Object recoveredValue554 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue553));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue554;
                     return;
                  } else {
                     java.net.ServerSocket recoveredValue555 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                     int recoveredValue556 = ((java.net.ServerSocket)(recoveredValue555)).getReceiveBufferSize();
                     int recoveredValue557 = recoveredValue556;
                     java.lang.Integer recoveredValue558 = java.lang.Integer.valueOf((int)(recoveredValue557));
                     java.lang.Object recoveredValue559 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue558));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue559;
                     return;
                  }
                  }
                  case 4102: {
                  java.net.ServerSocket recoveredValue560 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                  if (recoveredValue560 == null) {
                     java.net.Socket recoveredValue561 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2031_;
                     int recoveredValue562 = ((java.net.Socket)(recoveredValue561)).getSoTimeout();
                     int recoveredValue563 = recoveredValue562;
                     java.lang.Integer recoveredValue564 = java.lang.Integer.valueOf((int)(recoveredValue563));
                     java.lang.Object recoveredValue565 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue564));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue565;
                     return;
                  } else {
                     java.net.ServerSocket recoveredValue566 = ((com.spire.presentation.packages.sprnaea)(this)).spr_u2020_;
                     int recoveredValue567 = ((java.net.ServerSocket)(recoveredValue566)).getSoTimeout();
                     int recoveredValue568 = recoveredValue567;
                     java.lang.Integer recoveredValue569 = java.lang.Integer.valueOf((int)(recoveredValue568));
                     java.lang.Object recoveredValue570 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue569));
                     ((java.lang.Object[])(arg2))[0] = recoveredValue570;
                     return;
                  }
                  }
                  default: {
                  arg3[0] = 10022;
                  return;
                  }
               }
            } catch (java.lang.Exception recoveredValue571) {
               arg3[0] = 10022;
               ((java.lang.Object[])(arg2))[0] = null;
               return;
            }
            }
         }
      }
   }

   @Override
   public void spr_u2501__u2019_/* $VF was: spr━’ */(spryqia spryqia, int[] aint) {
      aint[0] = 0;
      sprwxia sprwxia;
      if ((sprwxia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spryqia, sprwxia.class)) == null) {
         aint[0] = 10044;
      } else if (this.spr_u2031_ == null) {
         aint[0] = 10022;
      } else if (!this.spr_u2031_.isConnected() && !this.spr_u2026_.isConnectionPending()) {
         try {
            if (!this.spr_u2026_
               .connect(new InetSocketAddress(InetAddress.getByName(sprwxia.spr_u233E__u2534_/* $VF was: spr⌾┴ */().toString()), sprwxia.spr_u253E__u2023__uFEFF__u2014_/* $VF was: spr┾‣﻿— */()))) {
               aint[0] = 10035;
               return;
            }
         } catch (AlreadyConnectedException alreadyconnectedexception) {
            aint[0] = 10056;
            return;
         } catch (ConnectionPendingException connectionpendingexception) {
            aint[0] = 10036;
            return;
         } catch (UnresolvedAddressException unresolvedaddressexception) {
            aint[0] = 10039;
            return;
         } catch (UnsupportedAddressTypeException unsupportedaddresstypeexception) {
            aint[0] = 10041;
            return;
         } catch (AsynchronousCloseException asynchronouscloseexception) {
            aint[0] = 10004;
            return;
         } catch (Exception exception) {
            aint[0] = 10061;
         }
      } else {
         aint[0] = 10056;
      }
   }

   @Override
   public int spr_u2521__u2018_/* $VF was: spr┡‘ */(byte[] abyte, int i, int j, int k, spryqia spryqia, int[] aint) {
      return this.spr_u252F__u2018_/* $VF was: spr┯‘ */(abyte, i, j, k, aint);
   }

   @Override
   public int spr_u2556__u2018_/* $VF was: spr╖‘ */(byte[] abyte, int i, int j, int k, int[] aint) {
      int l = aint[0] = 0;
      if (this.spr_u2031_ == null) {
         aint[0] = 10057;
         return l;
      }

      try {
         if (this.spr_u2026_.isConnectionPending()) {
            if (!this.spr_u2026_.finishConnect()) {
               aint[0] = 10022;
               return 0;
            }
         } else if (!this.spr_u2026_.isConnected()) {
            aint[0] = 10057;
            return l;
         }

         ByteBuffer bytebuffer = ByteBuffer.wrap(sprnzda.spr_u2550__u215F_/* $VF was: spr═⅟ */(abyte), i, j);
         if ((l = Channels.newChannel(this.spr_u2026_.socket().getInputStream()).read(bytebuffer)) < 0) {
            l = 0;
         }
      } catch (Exception exception) {
         aint[0] = 10054;
         l = 0;
      }

      if (l == 0 && !this.spr_u2026_.isBlocking()) {
         aint[0] = 10035;
      }

      return l;
   }

   @Override
   public sprmja spr_u2506__u2019_/* $VF was: spr┆’ */(byte[] abyte, int i, int j, int k, int[] aint, sprljda sprljda, Object object) {
      return null;
   }

   @Override
   public sprmja spr_u2446__u2019_/* $VF was: spr⑆’ */(byte[] abyte, int i, int j, int k, int[] aint, sprljda sprljda, Object object) {
      return null;
   }

   @Override
   public spryqia spr_u2547__u2018_/* $VF was: spr╇‘ */(int[] aint) {
      aint[0] = 0;
      InetSocketAddress inetsocketaddress = null;
      if (this.spr_u2031_ != null && this.spr_u2031_.isBound()) {
         InetSocketAddress inetsocketaddress1;
         label25: {
            try {
               inetsocketaddress = (InetSocketAddress)this.spr_u2031_.getRemoteSocketAddress();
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
   public void spr_u3020__u2018_/* $VF was: spr〠‘ */(Selector selector, int i, spriwia spriwia, int[] aint) {
      aint[0] = 0;
      if (this.spr_u2020_ != null) {
         if (i == 0) {
            try {
               if (this.spr_u201D_.isBlocking()) {
                  this.spr_u201D_.configureBlocking(false);
               }

               this.spr_u201D_.register(selector, 16, spriwia);
            } catch (Exception exception) {
               aint[0] = 10022;
            }
         }
      } else {
         try {
            byte b0;
            sprnaea sprnaea;
            label39: {
               b0 = 1;
               if (i > 0) {
                  if (this.spr_u2026_.isConnectionPending()) {
                     b0 = 8;
                     sprnaea = this;
                     break label39;
                  }

                  b0 = 4;
               }

               sprnaea = this;
            }

            if (sprnaea.spr_u2026_.isBlocking()) {
               this.spr_u2026_.configureBlocking(false);
            }

            this.spr_u2026_.register(selector, b0, spriwia);
         } catch (Exception exception1) {
            aint[0] = 10022;
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u222B__u2019_/* $VF was: spr∫’ */(int i, int[] aint) {
      aint[0] = 0;
      if (this.spr_u2031_ == null || !this.spr_u2031_.isBound()) {
         aint[0] = 10022;
      } else if (!this.spr_u2031_.isConnected() && !this.spr_u2026_.isConnectionPending()) {
         boolean flag = this.spr_u2026_.isBlocking();
         boolean flag1 = false;

         sprnaea sprnaea;
         label65: {
            label54: {
               label53: {
                  label52: {
                     label51: {
                        try {
                           flag1 = this.spr_u2031_.getReuseAddress();
                        } catch (SocketException socketexception) {
                           try {
                              sprnaea = this;
                              break label51;
                           } catch (Exception exception4) {
                              break label52;
                           }
                        }

                        sprnaea = this;
                     }

                     try {
                        sprnaea.spr_u2031_.close();
                        break label53;
                     } catch (Exception exception3) {
                     }
                  }

                  try {
                     sprnaea = this;
                     break label54;
                  } catch (Exception exception2) {
                     sprnaea = this;
                     break label65;
                  }
               }

               sprnaea = this;
            }

            try {
               sprnaea.spr_u2026_.close();
            } catch (Exception exception1) {
               sprnaea = this;
               break label65;
            }

            sprnaea = this;
         }

         sprnaea.spr_u2031_ = null;
         this.spr_u2026_ = null;

         try {
            this.spr_u201D_ = ServerSocketChannel.open();
            this.spr_u2020_ = this.spr_u201D_.socket();
            this.spr_u2020_.bind(this.spr_u203C_, i);
            this.spr_u201D_.configureBlocking(flag);
            this.spr_u2020_.setReuseAddress(flag1);
         } catch (Exception exception) {
            aint[0] = 10048;
         }
      } else {
         aint[0] = 10056;
      }
   }

   @Override
   public void spr_u2504__u2019_/* $VF was: spr┄’ */(int i, int[] aint) {
      aint[0] = 0;
      if (this.spr_u2020_ == null && this.spr_u2031_ != null && this.spr_u2031_.isConnected()) {
         try {
            switch (i) {
               case 0:

                  this.spr_u2031_.shutdownInput();
                  return;
               case 1:
                  this.spr_u2031_.shutdownOutput();
                  return;
               case 2:
                  this.spr_u2031_.shutdownInput();
                  this.spr_u2031_.shutdownOutput();
            }
         } catch (Exception exception) {
            aint[0] = 10022;
         }
      } else {
         aint[0] = 10057;
      }
   }

   private javax.net.ssl.SSLSocketFactory spr_u06E9__u2122_() {
      java.lang.Object recoveredValue0 = null;
      try {
         java.lang.String recoveredValue1 = "+V7V9\u0019/R5\u00192D-\u0019*R8d5X3R";
         java.lang.String recoveredValue2 = com.spire.presentation.packages.sprwbf.spr_u2156__u201C_((java.lang.String)(recoveredValue1));
         java.lang.String recoveredValue3 = java.lang.System.getProperty((java.lang.String)(recoveredValue2));
         java.lang.String recoveredValue4 = recoveredValue3;
         java.lang.Object recoveredValue5 = null;
         if (recoveredValue4 == null) {
            java.io.FileInputStream recoveredValue6 = this.spr_u2553__u2122_();
            java.io.FileInputStream recoveredValue7 = recoveredValue6;
            java.lang.String recoveredValue8 = "]\u001bA\u001bOTY\u001fCTD\t[T\\\u001fN)C\u0015E\u001fg\u001bD\t@\u0015E\u001e";
            java.lang.String recoveredValue9 = com.spire.presentation.packages.sprhxa.spr_u2156__u201C_((java.lang.String)(recoveredValue8));
            java.lang.String recoveredValue10 = java.lang.System.getProperty((java.lang.String)(recoveredValue9));
            java.lang.String recoveredValue11 = recoveredValue10;
            if (recoveredValue10 != null) {
               char[] recoveredValue12 = com.spire.presentation.packages.sprraia.spr_u2553__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue11));
               char[] recoveredValue13 = recoveredValue12;
               java.io.PrintStream recoveredValue14 = java.lang.System.out;
               java.lang.String recoveredValue15 = "9E\u001fV\u000eRZP\u001fC)d6d\u0015T\u0011R\u000eq\u001bT\u000eX\bNT";
               java.lang.String recoveredValue16 = com.spire.presentation.packages.sprhxa.spr_u2156__u201C_((java.lang.String)(recoveredValue15));
               ((java.io.PrintStream)(recoveredValue14)).println((java.lang.String)(recoveredValue16));
               java.lang.String recoveredValue17 = "TLS";
               javax.net.ssl.SSLContext recoveredValue18 = javax.net.ssl.SSLContext.getInstance((java.lang.String)(recoveredValue17));
               javax.net.ssl.SSLContext recoveredValue19 = recoveredValue18;
               java.lang.String recoveredValue20 = javax.net.ssl.KeyManagerFactory.getDefaultAlgorithm();
               javax.net.ssl.KeyManagerFactory recoveredValue21 = javax.net.ssl.KeyManagerFactory.getInstance((java.lang.String)(recoveredValue20));
               javax.net.ssl.KeyManagerFactory recoveredValue22 = recoveredValue21;
               java.lang.String recoveredValue23 = javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm();
               javax.net.ssl.TrustManagerFactory recoveredValue24 = javax.net.ssl.TrustManagerFactory.getInstance((java.lang.String)(recoveredValue23));
               javax.net.ssl.TrustManagerFactory recoveredValue25 = recoveredValue24;
               java.lang.String recoveredValue26 = "}\nd";
               java.lang.String recoveredValue27 = com.spire.presentation.packages.sprwbf.spr_u2156__u201C_((java.lang.String)(recoveredValue26));
               java.security.KeyStore recoveredValue28 = java.security.KeyStore.getInstance((java.lang.String)(recoveredValue27));
               java.security.KeyStore recoveredValue29 = recoveredValue28;
               if (recoveredValue7 == null) {
                  ((java.security.KeyStore)(recoveredValue29)).load((java.io.InputStream)(null), (char[])(null));
                  ((javax.net.ssl.KeyManagerFactory)(recoveredValue22)).init((java.security.KeyStore)(recoveredValue29), (char[])(recoveredValue13));
                  ((javax.net.ssl.TrustManagerFactory)(recoveredValue25)).init((java.security.KeyStore)(recoveredValue29));
                  javax.net.ssl.KeyManager[] recoveredValue30 = ((javax.net.ssl.KeyManagerFactory)(recoveredValue22)).getKeyManagers();
                  javax.net.ssl.TrustManager[] recoveredValue31 = ((javax.net.ssl.TrustManagerFactory)(recoveredValue25)).getTrustManagers();
                  ((javax.net.ssl.SSLContext)(recoveredValue19)).init((javax.net.ssl.KeyManager[])(recoveredValue30), (javax.net.ssl.TrustManager[])(recoveredValue31), (java.security.SecureRandom)(null));
                  javax.net.ssl.SSLSocketFactory recoveredValue32 = ((javax.net.ssl.SSLContext)(recoveredValue19)).getSocketFactory();
                  javax.net.ssl.SSLSocketFactory recoveredValue33 = recoveredValue32;
                  return (javax.net.ssl.SSLSocketFactory)(recoveredValue33);
               } else {
                  ((java.security.KeyStore)(recoveredValue29)).load((java.io.InputStream)(recoveredValue7), (char[])(recoveredValue13));
                  ((javax.net.ssl.KeyManagerFactory)(recoveredValue22)).init((java.security.KeyStore)(recoveredValue29), (char[])(recoveredValue13));
                  ((javax.net.ssl.TrustManagerFactory)(recoveredValue25)).init((java.security.KeyStore)(recoveredValue29));
                  javax.net.ssl.KeyManager[] recoveredValue34 = ((javax.net.ssl.KeyManagerFactory)(recoveredValue22)).getKeyManagers();
                  javax.net.ssl.TrustManager[] recoveredValue35 = ((javax.net.ssl.TrustManagerFactory)(recoveredValue25)).getTrustManagers();
                  ((javax.net.ssl.SSLContext)(recoveredValue19)).init((javax.net.ssl.KeyManager[])(recoveredValue34), (javax.net.ssl.TrustManager[])(recoveredValue35), (java.security.SecureRandom)(null));
                  javax.net.ssl.SSLSocketFactory recoveredValue36 = ((javax.net.ssl.SSLContext)(recoveredValue19)).getSocketFactory();
                  javax.net.ssl.SSLSocketFactory recoveredValue37 = recoveredValue36;
                  return (javax.net.ssl.SSLSocketFactory)(recoveredValue37);
               }
            } else {
               java.lang.String recoveredValue38 = "\"_ Y&R(C";
               java.lang.String recoveredValue39 = com.spire.presentation.packages.sprwbf.spr_u2156__u201C_((java.lang.String)(recoveredValue38));
               java.lang.String recoveredValue40 = recoveredValue39;
               char[] recoveredValue41 = com.spire.presentation.packages.sprraia.spr_u2553__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue40));
               char[] recoveredValue42 = recoveredValue41;
               java.io.PrintStream recoveredValue43 = java.lang.System.out;
               java.lang.String recoveredValue44 = "9E\u001fV\u000eRZP\u001fC)d6d\u0015T\u0011R\u000eq\u001bT\u000eX\bNT";
               java.lang.String recoveredValue45 = com.spire.presentation.packages.sprhxa.spr_u2156__u201C_((java.lang.String)(recoveredValue44));
               ((java.io.PrintStream)(recoveredValue43)).println((java.lang.String)(recoveredValue45));
               java.lang.String recoveredValue46 = "TLS";
               javax.net.ssl.SSLContext recoveredValue47 = javax.net.ssl.SSLContext.getInstance((java.lang.String)(recoveredValue46));
               javax.net.ssl.SSLContext recoveredValue48 = recoveredValue47;
               java.lang.String recoveredValue49 = javax.net.ssl.KeyManagerFactory.getDefaultAlgorithm();
               javax.net.ssl.KeyManagerFactory recoveredValue50 = javax.net.ssl.KeyManagerFactory.getInstance((java.lang.String)(recoveredValue49));
               javax.net.ssl.KeyManagerFactory recoveredValue51 = recoveredValue50;
               java.lang.String recoveredValue52 = javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm();
               javax.net.ssl.TrustManagerFactory recoveredValue53 = javax.net.ssl.TrustManagerFactory.getInstance((java.lang.String)(recoveredValue52));
               javax.net.ssl.TrustManagerFactory recoveredValue54 = recoveredValue53;
               java.lang.String recoveredValue55 = "}\nd";
               java.lang.String recoveredValue56 = com.spire.presentation.packages.sprwbf.spr_u2156__u201C_((java.lang.String)(recoveredValue55));
               java.security.KeyStore recoveredValue57 = java.security.KeyStore.getInstance((java.lang.String)(recoveredValue56));
               java.security.KeyStore recoveredValue58 = recoveredValue57;
               if (recoveredValue7 == null) {
                  ((java.security.KeyStore)(recoveredValue58)).load((java.io.InputStream)(null), (char[])(null));
                  ((javax.net.ssl.KeyManagerFactory)(recoveredValue51)).init((java.security.KeyStore)(recoveredValue58), (char[])(recoveredValue42));
                  ((javax.net.ssl.TrustManagerFactory)(recoveredValue54)).init((java.security.KeyStore)(recoveredValue58));
                  javax.net.ssl.KeyManager[] recoveredValue59 = ((javax.net.ssl.KeyManagerFactory)(recoveredValue51)).getKeyManagers();
                  javax.net.ssl.TrustManager[] recoveredValue60 = ((javax.net.ssl.TrustManagerFactory)(recoveredValue54)).getTrustManagers();
                  ((javax.net.ssl.SSLContext)(recoveredValue48)).init((javax.net.ssl.KeyManager[])(recoveredValue59), (javax.net.ssl.TrustManager[])(recoveredValue60), (java.security.SecureRandom)(null));
                  javax.net.ssl.SSLSocketFactory recoveredValue61 = ((javax.net.ssl.SSLContext)(recoveredValue48)).getSocketFactory();
                  javax.net.ssl.SSLSocketFactory recoveredValue62 = recoveredValue61;
                  return (javax.net.ssl.SSLSocketFactory)(recoveredValue62);
               } else {
                  ((java.security.KeyStore)(recoveredValue58)).load((java.io.InputStream)(recoveredValue7), (char[])(recoveredValue42));
                  ((javax.net.ssl.KeyManagerFactory)(recoveredValue51)).init((java.security.KeyStore)(recoveredValue58), (char[])(recoveredValue42));
                  ((javax.net.ssl.TrustManagerFactory)(recoveredValue54)).init((java.security.KeyStore)(recoveredValue58));
                  javax.net.ssl.KeyManager[] recoveredValue63 = ((javax.net.ssl.KeyManagerFactory)(recoveredValue51)).getKeyManagers();
                  javax.net.ssl.TrustManager[] recoveredValue64 = ((javax.net.ssl.TrustManagerFactory)(recoveredValue54)).getTrustManagers();
                  ((javax.net.ssl.SSLContext)(recoveredValue48)).init((javax.net.ssl.KeyManager[])(recoveredValue63), (javax.net.ssl.TrustManager[])(recoveredValue64), (java.security.SecureRandom)(null));
                  javax.net.ssl.SSLSocketFactory recoveredValue65 = ((javax.net.ssl.SSLContext)(recoveredValue48)).getSocketFactory();
                  javax.net.ssl.SSLSocketFactory recoveredValue66 = recoveredValue65;
                  return (javax.net.ssl.SSLSocketFactory)(recoveredValue66);
               }
            }
         } else {
            java.io.File recoveredValue68 = new java.io.File((java.lang.String)(recoveredValue4));
            java.io.File recoveredValue69 = recoveredValue68;
            boolean recoveredValue70 = ((java.io.File)(recoveredValue68)).exists();
            if ((recoveredValue70 ? 1 : 0) == 0) {
               java.io.FileInputStream recoveredValue71 = this.spr_u2553__u2122_();
               java.io.FileInputStream recoveredValue72 = recoveredValue71;
               java.lang.String recoveredValue73 = "]\u001bA\u001bOTY\u001fCTD\t[T\\\u001fN)C\u0015E\u001fg\u001bD\t@\u0015E\u001e";
               java.lang.String recoveredValue74 = com.spire.presentation.packages.sprhxa.spr_u2156__u201C_((java.lang.String)(recoveredValue73));
               java.lang.String recoveredValue75 = java.lang.System.getProperty((java.lang.String)(recoveredValue74));
               java.lang.String recoveredValue76 = recoveredValue75;
               if (recoveredValue75 != null) {
                  char[] recoveredValue77 = com.spire.presentation.packages.sprraia.spr_u2553__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue76));
                  char[] recoveredValue78 = recoveredValue77;
                  java.io.PrintStream recoveredValue79 = java.lang.System.out;
                  java.lang.String recoveredValue80 = "9E\u001fV\u000eRZP\u001fC)d6d\u0015T\u0011R\u000eq\u001bT\u000eX\bNT";
                  java.lang.String recoveredValue81 = com.spire.presentation.packages.sprhxa.spr_u2156__u201C_((java.lang.String)(recoveredValue80));
                  ((java.io.PrintStream)(recoveredValue79)).println((java.lang.String)(recoveredValue81));
                  java.lang.String recoveredValue82 = "TLS";
                  javax.net.ssl.SSLContext recoveredValue83 = javax.net.ssl.SSLContext.getInstance((java.lang.String)(recoveredValue82));
                  javax.net.ssl.SSLContext recoveredValue84 = recoveredValue83;
                  java.lang.String recoveredValue85 = javax.net.ssl.KeyManagerFactory.getDefaultAlgorithm();
                  javax.net.ssl.KeyManagerFactory recoveredValue86 = javax.net.ssl.KeyManagerFactory.getInstance((java.lang.String)(recoveredValue85));
                  javax.net.ssl.KeyManagerFactory recoveredValue87 = recoveredValue86;
                  java.lang.String recoveredValue88 = javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm();
                  javax.net.ssl.TrustManagerFactory recoveredValue89 = javax.net.ssl.TrustManagerFactory.getInstance((java.lang.String)(recoveredValue88));
                  javax.net.ssl.TrustManagerFactory recoveredValue90 = recoveredValue89;
                  java.lang.String recoveredValue91 = "}\nd";
                  java.lang.String recoveredValue92 = com.spire.presentation.packages.sprwbf.spr_u2156__u201C_((java.lang.String)(recoveredValue91));
                  java.security.KeyStore recoveredValue93 = java.security.KeyStore.getInstance((java.lang.String)(recoveredValue92));
                  java.security.KeyStore recoveredValue94 = recoveredValue93;
                  if (recoveredValue72 == null) {
                     ((java.security.KeyStore)(recoveredValue94)).load((java.io.InputStream)(null), (char[])(null));
                     ((javax.net.ssl.KeyManagerFactory)(recoveredValue87)).init((java.security.KeyStore)(recoveredValue94), (char[])(recoveredValue78));
                     ((javax.net.ssl.TrustManagerFactory)(recoveredValue90)).init((java.security.KeyStore)(recoveredValue94));
                     javax.net.ssl.KeyManager[] recoveredValue95 = ((javax.net.ssl.KeyManagerFactory)(recoveredValue87)).getKeyManagers();
                     javax.net.ssl.TrustManager[] recoveredValue96 = ((javax.net.ssl.TrustManagerFactory)(recoveredValue90)).getTrustManagers();
                     ((javax.net.ssl.SSLContext)(recoveredValue84)).init((javax.net.ssl.KeyManager[])(recoveredValue95), (javax.net.ssl.TrustManager[])(recoveredValue96), (java.security.SecureRandom)(null));
                     javax.net.ssl.SSLSocketFactory recoveredValue97 = ((javax.net.ssl.SSLContext)(recoveredValue84)).getSocketFactory();
                     javax.net.ssl.SSLSocketFactory recoveredValue98 = recoveredValue97;
                     return (javax.net.ssl.SSLSocketFactory)(recoveredValue98);
                  } else {
                     ((java.security.KeyStore)(recoveredValue94)).load((java.io.InputStream)(recoveredValue72), (char[])(recoveredValue78));
                     ((javax.net.ssl.KeyManagerFactory)(recoveredValue87)).init((java.security.KeyStore)(recoveredValue94), (char[])(recoveredValue78));
                     ((javax.net.ssl.TrustManagerFactory)(recoveredValue90)).init((java.security.KeyStore)(recoveredValue94));
                     javax.net.ssl.KeyManager[] recoveredValue99 = ((javax.net.ssl.KeyManagerFactory)(recoveredValue87)).getKeyManagers();
                     javax.net.ssl.TrustManager[] recoveredValue100 = ((javax.net.ssl.TrustManagerFactory)(recoveredValue90)).getTrustManagers();
                     ((javax.net.ssl.SSLContext)(recoveredValue84)).init((javax.net.ssl.KeyManager[])(recoveredValue99), (javax.net.ssl.TrustManager[])(recoveredValue100), (java.security.SecureRandom)(null));
                     javax.net.ssl.SSLSocketFactory recoveredValue101 = ((javax.net.ssl.SSLContext)(recoveredValue84)).getSocketFactory();
                     javax.net.ssl.SSLSocketFactory recoveredValue102 = recoveredValue101;
                     return (javax.net.ssl.SSLSocketFactory)(recoveredValue102);
                  }
               } else {
                  java.lang.String recoveredValue103 = "\"_ Y&R(C";
                  java.lang.String recoveredValue104 = com.spire.presentation.packages.sprwbf.spr_u2156__u201C_((java.lang.String)(recoveredValue103));
                  java.lang.String recoveredValue105 = recoveredValue104;
                  char[] recoveredValue106 = com.spire.presentation.packages.sprraia.spr_u2553__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue105));
                  char[] recoveredValue107 = recoveredValue106;
                  java.io.PrintStream recoveredValue108 = java.lang.System.out;
                  java.lang.String recoveredValue109 = "9E\u001fV\u000eRZP\u001fC)d6d\u0015T\u0011R\u000eq\u001bT\u000eX\bNT";
                  java.lang.String recoveredValue110 = com.spire.presentation.packages.sprhxa.spr_u2156__u201C_((java.lang.String)(recoveredValue109));
                  ((java.io.PrintStream)(recoveredValue108)).println((java.lang.String)(recoveredValue110));
                  java.lang.String recoveredValue111 = "TLS";
                  javax.net.ssl.SSLContext recoveredValue112 = javax.net.ssl.SSLContext.getInstance((java.lang.String)(recoveredValue111));
                  javax.net.ssl.SSLContext recoveredValue113 = recoveredValue112;
                  java.lang.String recoveredValue114 = javax.net.ssl.KeyManagerFactory.getDefaultAlgorithm();
                  javax.net.ssl.KeyManagerFactory recoveredValue115 = javax.net.ssl.KeyManagerFactory.getInstance((java.lang.String)(recoveredValue114));
                  javax.net.ssl.KeyManagerFactory recoveredValue116 = recoveredValue115;
                  java.lang.String recoveredValue117 = javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm();
                  javax.net.ssl.TrustManagerFactory recoveredValue118 = javax.net.ssl.TrustManagerFactory.getInstance((java.lang.String)(recoveredValue117));
                  javax.net.ssl.TrustManagerFactory recoveredValue119 = recoveredValue118;
                  java.lang.String recoveredValue120 = "}\nd";
                  java.lang.String recoveredValue121 = com.spire.presentation.packages.sprwbf.spr_u2156__u201C_((java.lang.String)(recoveredValue120));
                  java.security.KeyStore recoveredValue122 = java.security.KeyStore.getInstance((java.lang.String)(recoveredValue121));
                  java.security.KeyStore recoveredValue123 = recoveredValue122;
                  if (recoveredValue72 == null) {
                     ((java.security.KeyStore)(recoveredValue123)).load((java.io.InputStream)(null), (char[])(null));
                     ((javax.net.ssl.KeyManagerFactory)(recoveredValue116)).init((java.security.KeyStore)(recoveredValue123), (char[])(recoveredValue107));
                     ((javax.net.ssl.TrustManagerFactory)(recoveredValue119)).init((java.security.KeyStore)(recoveredValue123));
                     javax.net.ssl.KeyManager[] recoveredValue124 = ((javax.net.ssl.KeyManagerFactory)(recoveredValue116)).getKeyManagers();
                     javax.net.ssl.TrustManager[] recoveredValue125 = ((javax.net.ssl.TrustManagerFactory)(recoveredValue119)).getTrustManagers();
                     ((javax.net.ssl.SSLContext)(recoveredValue113)).init((javax.net.ssl.KeyManager[])(recoveredValue124), (javax.net.ssl.TrustManager[])(recoveredValue125), (java.security.SecureRandom)(null));
                     javax.net.ssl.SSLSocketFactory recoveredValue126 = ((javax.net.ssl.SSLContext)(recoveredValue113)).getSocketFactory();
                     javax.net.ssl.SSLSocketFactory recoveredValue127 = recoveredValue126;
                     return (javax.net.ssl.SSLSocketFactory)(recoveredValue127);
                  } else {
                     ((java.security.KeyStore)(recoveredValue123)).load((java.io.InputStream)(recoveredValue72), (char[])(recoveredValue107));
                     ((javax.net.ssl.KeyManagerFactory)(recoveredValue116)).init((java.security.KeyStore)(recoveredValue123), (char[])(recoveredValue107));
                     ((javax.net.ssl.TrustManagerFactory)(recoveredValue119)).init((java.security.KeyStore)(recoveredValue123));
                     javax.net.ssl.KeyManager[] recoveredValue128 = ((javax.net.ssl.KeyManagerFactory)(recoveredValue116)).getKeyManagers();
                     javax.net.ssl.TrustManager[] recoveredValue129 = ((javax.net.ssl.TrustManagerFactory)(recoveredValue119)).getTrustManagers();
                     ((javax.net.ssl.SSLContext)(recoveredValue113)).init((javax.net.ssl.KeyManager[])(recoveredValue128), (javax.net.ssl.TrustManager[])(recoveredValue129), (java.security.SecureRandom)(null));
                     javax.net.ssl.SSLSocketFactory recoveredValue130 = ((javax.net.ssl.SSLContext)(recoveredValue113)).getSocketFactory();
                     javax.net.ssl.SSLSocketFactory recoveredValue131 = recoveredValue130;
                     return (javax.net.ssl.SSLSocketFactory)(recoveredValue131);
                  }
               }
            } else {
               java.io.FileInputStream recoveredValue133 = new java.io.FileInputStream((java.io.File)(recoveredValue69));
               java.io.FileInputStream recoveredValue134 = recoveredValue133;
               java.lang.String recoveredValue135 = "]\u001bA\u001bOTY\u001fCTD\t[T\\\u001fN)C\u0015E\u001fg\u001bD\t@\u0015E\u001e";
               java.lang.String recoveredValue136 = com.spire.presentation.packages.sprhxa.spr_u2156__u201C_((java.lang.String)(recoveredValue135));
               java.lang.String recoveredValue137 = java.lang.System.getProperty((java.lang.String)(recoveredValue136));
               java.lang.String recoveredValue138 = recoveredValue137;
               if (recoveredValue137 != null) {
                  char[] recoveredValue139 = com.spire.presentation.packages.sprraia.spr_u2553__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue138));
                  char[] recoveredValue140 = recoveredValue139;
                  java.io.PrintStream recoveredValue141 = java.lang.System.out;
                  java.lang.String recoveredValue142 = "9E\u001fV\u000eRZP\u001fC)d6d\u0015T\u0011R\u000eq\u001bT\u000eX\bNT";
                  java.lang.String recoveredValue143 = com.spire.presentation.packages.sprhxa.spr_u2156__u201C_((java.lang.String)(recoveredValue142));
                  ((java.io.PrintStream)(recoveredValue141)).println((java.lang.String)(recoveredValue143));
                  java.lang.String recoveredValue144 = "TLS";
                  javax.net.ssl.SSLContext recoveredValue145 = javax.net.ssl.SSLContext.getInstance((java.lang.String)(recoveredValue144));
                  javax.net.ssl.SSLContext recoveredValue146 = recoveredValue145;
                  java.lang.String recoveredValue147 = javax.net.ssl.KeyManagerFactory.getDefaultAlgorithm();
                  javax.net.ssl.KeyManagerFactory recoveredValue148 = javax.net.ssl.KeyManagerFactory.getInstance((java.lang.String)(recoveredValue147));
                  javax.net.ssl.KeyManagerFactory recoveredValue149 = recoveredValue148;
                  java.lang.String recoveredValue150 = javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm();
                  javax.net.ssl.TrustManagerFactory recoveredValue151 = javax.net.ssl.TrustManagerFactory.getInstance((java.lang.String)(recoveredValue150));
                  javax.net.ssl.TrustManagerFactory recoveredValue152 = recoveredValue151;
                  java.lang.String recoveredValue153 = "}\nd";
                  java.lang.String recoveredValue154 = com.spire.presentation.packages.sprwbf.spr_u2156__u201C_((java.lang.String)(recoveredValue153));
                  java.security.KeyStore recoveredValue155 = java.security.KeyStore.getInstance((java.lang.String)(recoveredValue154));
                  java.security.KeyStore recoveredValue156 = recoveredValue155;
                  if (recoveredValue134 == null) {
                     ((java.security.KeyStore)(recoveredValue156)).load((java.io.InputStream)(null), (char[])(null));
                     ((javax.net.ssl.KeyManagerFactory)(recoveredValue149)).init((java.security.KeyStore)(recoveredValue156), (char[])(recoveredValue140));
                     ((javax.net.ssl.TrustManagerFactory)(recoveredValue152)).init((java.security.KeyStore)(recoveredValue156));
                     javax.net.ssl.KeyManager[] recoveredValue157 = ((javax.net.ssl.KeyManagerFactory)(recoveredValue149)).getKeyManagers();
                     javax.net.ssl.TrustManager[] recoveredValue158 = ((javax.net.ssl.TrustManagerFactory)(recoveredValue152)).getTrustManagers();
                     ((javax.net.ssl.SSLContext)(recoveredValue146)).init((javax.net.ssl.KeyManager[])(recoveredValue157), (javax.net.ssl.TrustManager[])(recoveredValue158), (java.security.SecureRandom)(null));
                     javax.net.ssl.SSLSocketFactory recoveredValue159 = ((javax.net.ssl.SSLContext)(recoveredValue146)).getSocketFactory();
                     javax.net.ssl.SSLSocketFactory recoveredValue160 = recoveredValue159;
                     return (javax.net.ssl.SSLSocketFactory)(recoveredValue160);
                  } else {
                     ((java.security.KeyStore)(recoveredValue156)).load((java.io.InputStream)(recoveredValue134), (char[])(recoveredValue140));
                     ((javax.net.ssl.KeyManagerFactory)(recoveredValue149)).init((java.security.KeyStore)(recoveredValue156), (char[])(recoveredValue140));
                     ((javax.net.ssl.TrustManagerFactory)(recoveredValue152)).init((java.security.KeyStore)(recoveredValue156));
                     javax.net.ssl.KeyManager[] recoveredValue161 = ((javax.net.ssl.KeyManagerFactory)(recoveredValue149)).getKeyManagers();
                     javax.net.ssl.TrustManager[] recoveredValue162 = ((javax.net.ssl.TrustManagerFactory)(recoveredValue152)).getTrustManagers();
                     ((javax.net.ssl.SSLContext)(recoveredValue146)).init((javax.net.ssl.KeyManager[])(recoveredValue161), (javax.net.ssl.TrustManager[])(recoveredValue162), (java.security.SecureRandom)(null));
                     javax.net.ssl.SSLSocketFactory recoveredValue163 = ((javax.net.ssl.SSLContext)(recoveredValue146)).getSocketFactory();
                     javax.net.ssl.SSLSocketFactory recoveredValue164 = recoveredValue163;
                     return (javax.net.ssl.SSLSocketFactory)(recoveredValue164);
                  }
               } else {
                  java.lang.String recoveredValue165 = "\"_ Y&R(C";
                  java.lang.String recoveredValue166 = com.spire.presentation.packages.sprwbf.spr_u2156__u201C_((java.lang.String)(recoveredValue165));
                  java.lang.String recoveredValue167 = recoveredValue166;
                  char[] recoveredValue168 = com.spire.presentation.packages.sprraia.spr_u2553__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue167));
                  char[] recoveredValue169 = recoveredValue168;
                  java.io.PrintStream recoveredValue170 = java.lang.System.out;
                  java.lang.String recoveredValue171 = "9E\u001fV\u000eRZP\u001fC)d6d\u0015T\u0011R\u000eq\u001bT\u000eX\bNT";
                  java.lang.String recoveredValue172 = com.spire.presentation.packages.sprhxa.spr_u2156__u201C_((java.lang.String)(recoveredValue171));
                  ((java.io.PrintStream)(recoveredValue170)).println((java.lang.String)(recoveredValue172));
                  java.lang.String recoveredValue173 = "TLS";
                  javax.net.ssl.SSLContext recoveredValue174 = javax.net.ssl.SSLContext.getInstance((java.lang.String)(recoveredValue173));
                  javax.net.ssl.SSLContext recoveredValue175 = recoveredValue174;
                  java.lang.String recoveredValue176 = javax.net.ssl.KeyManagerFactory.getDefaultAlgorithm();
                  javax.net.ssl.KeyManagerFactory recoveredValue177 = javax.net.ssl.KeyManagerFactory.getInstance((java.lang.String)(recoveredValue176));
                  javax.net.ssl.KeyManagerFactory recoveredValue178 = recoveredValue177;
                  java.lang.String recoveredValue179 = javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm();
                  javax.net.ssl.TrustManagerFactory recoveredValue180 = javax.net.ssl.TrustManagerFactory.getInstance((java.lang.String)(recoveredValue179));
                  javax.net.ssl.TrustManagerFactory recoveredValue181 = recoveredValue180;
                  java.lang.String recoveredValue182 = "}\nd";
                  java.lang.String recoveredValue183 = com.spire.presentation.packages.sprwbf.spr_u2156__u201C_((java.lang.String)(recoveredValue182));
                  java.security.KeyStore recoveredValue184 = java.security.KeyStore.getInstance((java.lang.String)(recoveredValue183));
                  java.security.KeyStore recoveredValue185 = recoveredValue184;
                  if (recoveredValue134 == null) {
                     ((java.security.KeyStore)(recoveredValue185)).load((java.io.InputStream)(null), (char[])(null));
                     ((javax.net.ssl.KeyManagerFactory)(recoveredValue178)).init((java.security.KeyStore)(recoveredValue185), (char[])(recoveredValue169));
                     ((javax.net.ssl.TrustManagerFactory)(recoveredValue181)).init((java.security.KeyStore)(recoveredValue185));
                     javax.net.ssl.KeyManager[] recoveredValue186 = ((javax.net.ssl.KeyManagerFactory)(recoveredValue178)).getKeyManagers();
                     javax.net.ssl.TrustManager[] recoveredValue187 = ((javax.net.ssl.TrustManagerFactory)(recoveredValue181)).getTrustManagers();
                     ((javax.net.ssl.SSLContext)(recoveredValue175)).init((javax.net.ssl.KeyManager[])(recoveredValue186), (javax.net.ssl.TrustManager[])(recoveredValue187), (java.security.SecureRandom)(null));
                     javax.net.ssl.SSLSocketFactory recoveredValue188 = ((javax.net.ssl.SSLContext)(recoveredValue175)).getSocketFactory();
                     javax.net.ssl.SSLSocketFactory recoveredValue189 = recoveredValue188;
                     return (javax.net.ssl.SSLSocketFactory)(recoveredValue189);
                  } else {
                     ((java.security.KeyStore)(recoveredValue185)).load((java.io.InputStream)(recoveredValue134), (char[])(recoveredValue169));
                     ((javax.net.ssl.KeyManagerFactory)(recoveredValue178)).init((java.security.KeyStore)(recoveredValue185), (char[])(recoveredValue169));
                     ((javax.net.ssl.TrustManagerFactory)(recoveredValue181)).init((java.security.KeyStore)(recoveredValue185));
                     javax.net.ssl.KeyManager[] recoveredValue190 = ((javax.net.ssl.KeyManagerFactory)(recoveredValue178)).getKeyManagers();
                     javax.net.ssl.TrustManager[] recoveredValue191 = ((javax.net.ssl.TrustManagerFactory)(recoveredValue181)).getTrustManagers();
                     ((javax.net.ssl.SSLContext)(recoveredValue175)).init((javax.net.ssl.KeyManager[])(recoveredValue190), (javax.net.ssl.TrustManager[])(recoveredValue191), (java.security.SecureRandom)(null));
                     javax.net.ssl.SSLSocketFactory recoveredValue192 = ((javax.net.ssl.SSLContext)(recoveredValue175)).getSocketFactory();
                     javax.net.ssl.SSLSocketFactory recoveredValue193 = recoveredValue192;
                     return (javax.net.ssl.SSLSocketFactory)(recoveredValue193);
                  }
               }
            }
         }
      } catch (java.lang.Exception recoveredValue194) {
         java.lang.Object recoveredValue195 = null;
         return (javax.net.ssl.SSLSocketFactory)(null);
      }
   }

   private java.io.FileInputStream spr_u2553__u2122_() {
      try {
         java.lang.String recoveredValue0 = "java.home";
         java.lang.String recoveredValue1 = java.lang.System.getProperty((java.lang.String)(recoveredValue0));
         java.lang.String recoveredValue2 = recoveredValue1;
         if (!(recoveredValue1 != null)) {
            return (java.io.FileInputStream)(null);
         }
         java.lang.String[] recoveredValue3 = new java.lang.String[2];
         ((java.lang.Object[])(recoveredValue3))[0] = recoveredValue2;
         java.lang.String recoveredValue4 = "U[\u0013UUD\u001fT\u000fE\u0013C\u0003\u0018\u0019V\u0019R\bC\t";
         java.lang.String recoveredValue5 = com.spire.presentation.packages.sprhxa.spr_u2156__u201C_((java.lang.String)(recoveredValue4));
         ((java.lang.Object[])(recoveredValue3))[1] = recoveredValue5;
         java.lang.String recoveredValue6 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue3));
         java.lang.String recoveredValue7 = recoveredValue6;
         java.io.File recoveredValue9 = new java.io.File((java.lang.String)(recoveredValue7));
         java.io.File recoveredValue10 = recoveredValue9;
         boolean recoveredValue11 = ((java.io.File)(recoveredValue9)).exists();
         if (!((recoveredValue11 ? 1 : 0) != 0)) {
            return (java.io.FileInputStream)(null);
         }
         java.io.FileInputStream recoveredValue13 = new java.io.FileInputStream((java.io.File)(recoveredValue10));
         return (java.io.FileInputStream)(recoveredValue13);
      } catch (java.lang.Exception recoveredValue14) {
         return (java.io.FileInputStream)(null);
      }
   }
}
