package com.spire.presentation.packages;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class sprfad implements sprgc {
   public static final int spr_u2018_ = 20;
   public final int spr_u2020_;
   public static final int spr_u2026_ = 8;
   public final DatagramSocket spr_u203C_;
   public final int spr_u201D_;
   public static final int spr_u2031_ = 84;

   @Override
   public int spr_u253F_/* $VF was: spr┿ */(byte[] abyte, int i, int j, int k) throws IOException {
      this.spr_u203C_.setSoTimeout(k);
      DatagramPacket datagrampacket = new DatagramPacket(abyte, i, j);
      this.spr_u203C_.receive(datagrampacket);
      return datagrampacket.getLength();
   }

   @Override
   public int spr_u224B__uFEFF__u2014_/* $VF was: spr≋﻿— */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u2520__uFEFF__u2014_/* $VF was: spr┠﻿— */(byte[] abyte, int i, int j) throws IOException {
      if (j > this.spr_u2533_/* $VF was: spr┳ */()) {
         throw new spryad((short)80);
      }

      DatagramPacket datagrampacket = new DatagramPacket(abyte, i, j);
      this.spr_u203C_.send(datagrampacket);
   }

   public sprfad(DatagramSocket datagramsocket, int i) throws IOException {
      if (datagramsocket.isBound() && datagramsocket.isConnected()) {
         this.spr_u203C_ = datagramsocket;
         this.spr_u2020_ = i - 20 - 8;
         this.spr_u201D_ = i - 84 - 8;
      } else {
         throw new IllegalArgumentException(sprfvca.spr_u2156__u201C_/* $VF was: spr⅖“ */("u^=N9H&\nr@'^&\r0HrO=X<IrL<IrN=C<H1Y7I"));
      }
   }

   @Override
   public int spr_u2533_/* $VF was: spr┳ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() throws IOException {
      this.spr_u203C_.close();
   }
}
