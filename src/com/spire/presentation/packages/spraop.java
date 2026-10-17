package com.spire.presentation.packages;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

public class spraop {
   private sprhla spr_u00B6_;
   private sprdaq spr_u201C_;
   private Socket spr_u2018_;
   private String spr_u2020_;
   private boolean spr_u2026_;
   private sprsia spr_u203C_;
   private sprrha spr_u201D_;
   private sprnup spr_u2031_;

   public spraop spr_u2440__u2535_/* $VF was: spr⑀┵ */(Socket socket) throws IOException {
      return this.spr_u252F__u2535_/* $VF was: spr┯┵ */(
         socket,
         ((InetSocketAddress)socket.getRemoteSocketAddress()).getHostName(),
         sprvwp.spr_u2021__u2535_/* $VF was: spr‡┵ */(sprvwp.spr_uFE3C__u2536_/* $VF was: spr︼┶ */(socket)),
         sprvwp.spr_u2595__u252B_/* $VF was: spr▕┫ */(sprvwp.spr_u244A__u2536_/* $VF was: spr⑊┶ */(socket))
      );
   }

   public spraop(boolean i) throws IOException {
      this.spr_u2031_ = sprnup.spr_u2031_;
      this.spr_u201C_ = sprdaq.spr_u2026_;
      this.spr_u201D_ = sprrha.spr_u2031_;
      this.spr_u2026_ = (boolean)i;
   }

   public spraop spr_u2516__u2534_/* $VF was: spr┖┴ */(sprrha sprrha) {
      this.spr_u201D_ = sprrha;
      return this;
   }

   public spraop spr_uFE3B__u2535_/* $VF was: spr︻┵ */(sprnup sprnup) {
      this.spr_u2031_ = sprnup;
      return this;
   }

   public com.spire.presentation.packages.sprxvp spr_u2535__u2013_() throws java.io.IOException {
      com.spire.presentation.packages.sprxvp recoveredValue1 = new com.spire.presentation.packages.sprxvp((com.spire.presentation.packages.spraop)(this), (com.spire.presentation.packages.spryop)(null));
      return (com.spire.presentation.packages.sprxvp)(recoveredValue1);
   }

   public spraop spr_u2525__u2534_/* $VF was: spr┥┴ */(sprdaq sprdaq) {
      this.spr_u201C_ = sprdaq;
      return this;
   }

   public spraop spr_u252F__u2535_/* $VF was: spr┯┵ */(Socket socket, String s, sprsia sprsia, sprhla sprhla) {
      this.spr_u2018_ = socket;
      this.spr_u2020_ = s;
      this.spr_u203C_ = sprsia;
      this.spr_u00B6_ = sprhla;
      return this;
   }

   public static java.lang.String spr_u253A__u2535_(com.spire.presentation.packages.spraop arg0) {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.spraop)(arg0)).spr_u2020_;
      return (java.lang.String)(recoveredValue0);
   }

   public static com.spire.presentation.packages.sprnup spr_u250D__u2535_(com.spire.presentation.packages.spraop arg0) {
      com.spire.presentation.packages.sprnup recoveredValue0 = ((com.spire.presentation.packages.spraop)(arg0)).spr_u2031_;
      return (com.spire.presentation.packages.sprnup)(recoveredValue0);
   }

   public static com.spire.presentation.packages.sprhla spr_u2582__u2535_(com.spire.presentation.packages.spraop arg0) {
      com.spire.presentation.packages.sprhla recoveredValue0 = ((com.spire.presentation.packages.spraop)(arg0)).spr_u00B6_;
      return (com.spire.presentation.packages.sprhla)(recoveredValue0);
   }

   public static java.net.Socket spr_u2581__u2535_(com.spire.presentation.packages.spraop arg0) {
      java.net.Socket recoveredValue0 = ((com.spire.presentation.packages.spraop)(arg0)).spr_u2018_;
      return (java.net.Socket)(recoveredValue0);
   }

   public static com.spire.presentation.packages.sprrha spr_u251F__u2535_(com.spire.presentation.packages.spraop arg0) {
      com.spire.presentation.packages.sprrha recoveredValue0 = ((com.spire.presentation.packages.spraop)(arg0)).spr_u201D_;
      return (com.spire.presentation.packages.sprrha)(recoveredValue0);
   }

   public static com.spire.presentation.packages.sprdaq spr_u21A0__u2535_(com.spire.presentation.packages.spraop arg0) {
      com.spire.presentation.packages.sprdaq recoveredValue0 = ((com.spire.presentation.packages.spraop)(arg0)).spr_u201C_;
      return (com.spire.presentation.packages.sprdaq)(recoveredValue0);
   }

   public static boolean spr_uFE34__u2535_(com.spire.presentation.packages.spraop arg0) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.spraop)(arg0)).spr_u2026_;
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprsia spr_u250F__u2535_(com.spire.presentation.packages.spraop arg0) {
      com.spire.presentation.packages.sprsia recoveredValue0 = ((com.spire.presentation.packages.spraop)(arg0)).spr_u203C_;
      return (com.spire.presentation.packages.sprsia)(recoveredValue0);
   }
}
