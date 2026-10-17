package com.spire.presentation.packages;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;

public abstract class spreup implements Closeable {
   private Reader spr_u2031_;

   public final Reader spr_u25CF__u252B_/* $VF was: spr●┫ */() throws IOException {
      Reader reader = this.spr_u2031_;
      return this.spr_u2031_ != null ? reader : (this.spr_u2031_ = new InputStreamReader(this.spr_u2525__u2536_/* $VF was: spr┥┶ */(), this.spr_u2153__u2536_/* $VF was: spr⅓┶ */()));
   }

   public final String spr_u2529__u2536_/* $VF was: spr┩┶ */() throws IOException {
      return new String(this.spr_u2580__u2536_/* $VF was: spr▀┶ */(), this.spr_u2153__u2536_/* $VF was: spr⅓┶ */().name());
   }

   public abstract long spr_u2592__u2536_/* $VF was: spr▒┶ */() throws IOException;

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final byte[] spr_u2580__u2536_/* $VF was: spr▀┶ */() throws IOException {
      long i;
      if ((i = this.spr_u2592__u2536_/* $VF was: spr▒┶ */()) > 2147483647L) {
         throw new IOException(
            new StringBuilder().insert(0, sprbwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("^lscry=ohk{ho-xcidoh=orid-{bo-~bsyxci-qhsjie'-")).append(i).toString()
         );
      }

      sprsia sprsia = this.spr_u2508__u2536_/* $VF was: spr┈┶ */();

      byte[] abyte;
      try {
         abyte = sprsia.spr_u2021__u00AE_/* $VF was: spr‡® */();
      } catch (Throwable throwable) {
         sprtpp.spr_u25A1__u2535_/* $VF was: spr□┵ */(sprsia);
         throw throwable;
      }

      sprtpp.spr_u25A1__u2535_/* $VF was: spr□┵ */(sprsia);
      if (i != -1L && i != abyte.length) {
         throw new IOException(sprbfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("zmWv\\lM/ugWeMj\u0019cWf\u0019qMp\\cT\"UgWeMj\u0019fPqXeKg\\"));
      } else {
         return abyte;
      }
   }

   public final InputStream spr_u2525__u2536_/* $VF was: spr┥┶ */() throws IOException {
      return this.spr_u2508__u2536_/* $VF was: spr┈┶ */().spr_u2512__u00AE_/* $VF was: spr┒® */();
   }

   @Override
   public void close() throws IOException {
      this.spr_u2508__u2536_/* $VF was: spr┈┶ */().close();
   }

   public abstract sprsia spr_u2508__u2536_/* $VF was: spr┈┶ */() throws IOException;

   public static spreup spr_u203C__u2536_/* $VF was: spr‼┶ */(sprmiq sprmiq, byte[] abyte) {
      sprhrp sprhrp = new sprhrp().spr_u25A1__u00A9_/* $VF was: spr□© */(abyte);
      return spr_u2121__u252B_/* $VF was: spr℡┫ */(sprmiq, abyte.length, sprhrp);
   }

   public static spreup spr_u2121__u2536_/* $VF was: spr℡┶ */(sprmiq sprmiq, String s) {
      Charset charset = sprtpp.spr_u2031_;
      if (sprmiq != null && (charset = sprmiq.spr_u2153__u2536_/* $VF was: spr⅓┶ */()) == null) {
         charset = sprtpp.spr_u2031_;
         sprmiq = sprmiq.spr_u251E__u2512_/* $VF was: spr┞┒ */(sprmiq + sprbwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("6=nulo~xy xik05"));
      }

      sprhrp sprhrp = new sprhrp().spr_u2042__u00AE_/* $VF was: spr⁂® */(s, charset);
      return spr_u2121__u252B_/* $VF was: spr℡┫ */(sprmiq, sprhrp.spr_u2339_/* $VF was: spr⌹ */(), sprhrp);
   }

   public abstract sprmiq spr_u2527__u2536_/* $VF was: spr┧┶ */();

   public static spreup spr_u2121__u252B_/* $VF was: spr℡┫ */(sprmiq sprmiq, long i, sprsia sprsia) {
      if (sprsia == null) {
         throw new NullPointerException(sprbfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("qVwKa\\\"\u0004?\u0019lLnU"));
      } else {
         return new sprzcq(sprmiq, i, sprsia);
      }
   }

   private Charset spr_u2153__u2536_() {
      sprmiq var1;
      return (var1 = this.spr_u2527__u2536_()) != null ? var1.spr_u258F__u2533_(sprtpp.spr_u2031_) : sprtpp.spr_u2031_;
   }
}
