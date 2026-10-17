package com.spire.presentation.packages;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

public class sprutia extends sprctia {
   public NetworkInterface spr_u2031_;

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_.getDisplayName();
   }

   @Override
   public int spr_u2449__u2531_/* $VF was: spr⑉┱ */() {
      try {
         if (this.spr_u2031_.isUp()) {
            return 1;
         }
      } catch (SocketException socketexception) {
         socketexception.printStackTrace();
      }

      return 4;
   }

   @Override
   public sprpnia spr_u2339__u224C__uFEFF__u2014_/* $VF was: spr⌹≌﻿— */() {
      throw new sprrdia();
   }

   @Override
   public boolean spr_uFE34__u2247__uFEFF__u2014_/* $VF was: spr︴≇﻿— */(int i) {
      Enumeration enumeration = this.spr_u2031_.getInetAddresses();
      switch (i) {
         case 0:
            while (true) {
               if (!enumeration.hasMoreElements()) {
                  break;
               }

               if ((InetAddress)enumeration.nextElement() instanceof Inet4Address) {
                  return true;
               }
            }
            break;
         case 1:
            while (enumeration.hasMoreElements()) {
               if ((InetAddress)enumeration.nextElement() instanceof Inet6Address) {
                  return true;
               }
            }
      }

      return false;
   }

   @Override
   public long spr_u2523__u2530_/* $VF was: spr┣┰ */() {
      try {
         if (!this.spr_u2031_.isUp()) {
            return 0L;
         }
      } catch (SocketException socketexception) {
         socketexception.printStackTrace();
      }

      throw new sprrdia();
   }

   @Override
   public boolean spr_u2021__u2247__uFEFF__u2014_/* $VF was: spr‡≇﻿— */() {
      return false;
   }

   public sprutia(NetworkInterface networkinterface) {
      this.spr_u2031_ = networkinterface;
   }

   @Override
   public String spr_u2517__u00A9_/* $VF was: spr┗© */() {
      return this.spr_u2031_.getDisplayName();
   }

   @Override
   public String spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      throw new sprrdia(sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("aO{\u0000|U\u007fP`R{Ek"));
   }

   @Override
   public spreuia spr_u25A4__u224C__uFEFF__u2014_/* $VF was: spr▤≌﻿— */() {
      try {
         return new spreuia(this.spr_u2031_.getHardwareAddress());
      } catch (SocketException socketexception) {
         socketexception.printStackTrace();
         byte[] abyte = new byte[0];
         boolean flag = true;
         return new spreuia(abyte);
      }
   }

   @Override
   public int spr_u2578__u2531_/* $VF was: spr╸┱ */() {
      try {
         if (this.spr_u2031_.isPointToPoint()) {
            return 23;
         }

         if (this.spr_u2031_.isLoopback()) {
            return 24;
         }

         if (this.spr_u2031_.getName().startsWith(sprxwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("}jp"))) {
            return 6;
         }
      } catch (SocketException socketexception) {
         socketexception.printStackTrace();
      }

      return 1;
   }

   @Override
   public boolean spr_u2446__u2531_/* $VF was: spr⑆┱ */() {
      try {
         return this.spr_u2031_.supportsMulticast();
      } catch (SocketException socketexception) {
         return false;
      }
   }

   @Override
   public NetworkInterface spr_u00A9__u224C__uFEFF__u2014_/* $VF was: spr©≌﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public sprzwia spr_u257C__u224C__uFEFF__u2014_/* $VF was: spr╼≌﻿— */() {
      throw new sprrdia();
   }
}
