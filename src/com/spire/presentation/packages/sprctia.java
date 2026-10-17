package com.spire.presentation.packages;

import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;

public abstract class sprctia {
   public static sprctia[] spr_u25A8__u224B__uFEFF__u2014_/* $VF was: spr▨≋﻿— */() {
      try {
         Enumeration enumeration = NetworkInterface.getNetworkInterfaces();
         sprvrx sprvrx = new sprvrx();
         Iterator iterator = Collections.list(enumeration).iterator();

         while (iterator.hasNext()) {
            NetworkInterface networkinterface;
            if ((networkinterface = (NetworkInterface)iterator.next()).getInetAddresses().hasMoreElements()) {
               sprvrx.add(new sprutia(networkinterface));
            }
         }

         sprctia[] asprctia = new sprctia[0];
         boolean flag = true;
         return (com.spire.presentation.packages.sprctia[])sprvrx.toArray(asprctia);
      } catch (SocketException socketexception) {
         socketexception.printStackTrace();
         throw new sprquia();
      }
   }

   public abstract boolean spr_uFE34__u2247__uFEFF__u2014_/* $VF was: spr︴≇﻿— */(int i);

   public abstract spreuia spr_u25A4__u224C__uFEFF__u2014_/* $VF was: spr▤≌﻿— */();

   public abstract long spr_u2523__u2530_/* $VF was: spr┣┰ */();

   public abstract String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();

   public static int spr_u2531__u224C__uFEFF__u2014_/* $VF was: spr┱≌﻿— */() {
      sprctia[] asprctia = spr_u25A8__u224B__uFEFF__u2014_/* $VF was: spr▨≋﻿— */();
      int i;
      int j = i = 0;

      while (j < asprctia.length) {
         j = ++i;
      }

      return -1;
   }

   public static boolean spr_u2511__u224C__uFEFF__u2014_/* $VF was: spr┑≌﻿— */() {
      sprctia[] asprctia = spr_u25A8__u224B__uFEFF__u2014_/* $VF was: spr▨≋﻿— */();

      int i;
      for (int j = i = 0; j < asprctia.length; j = ++i) {
         try {
            if (asprctia[i].spr_u00A9__u224C__uFEFF__u2014_/* $VF was: spr©≌﻿— */().isUp()) {
               return true;
            }
         } catch (SocketException socketexception) {
            return false;
         }
      }

      return false;
   }

   public abstract int spr_u2449__u2531_/* $VF was: spr⑉┱ */();

   public abstract String spr_u2517__u00A9_/* $VF was: spr┗© */();

   public abstract NetworkInterface spr_u00A9__u224C__uFEFF__u2014_/* $VF was: spr©≌﻿— */();

   public abstract String spr_u2539__u2018_/* $VF was: spr┹‘ */();

   public abstract sprzwia spr_u257C__u224C__uFEFF__u2014_/* $VF was: spr╼≌﻿— */();

   public abstract sprpnia spr_u2339__u224C__uFEFF__u2014_/* $VF was: spr⌹≌﻿— */();

   public abstract boolean spr_u2021__u2247__uFEFF__u2014_/* $VF was: spr‡≇﻿— */();

   public abstract int spr_u2578__u2531_/* $VF was: spr╸┱ */();

   public abstract boolean spr_u2446__u2531_/* $VF was: spr⑆┱ */();
}
