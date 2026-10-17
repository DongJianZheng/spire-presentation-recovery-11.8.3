package com.spire.presentation;

import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprrbca;
import java.io.OutputStream;

public abstract class _Presentation extends PptObject {
   public sprrbca spr_u2031_;

   public abstract void spr_u2510__u2154_/* $VF was: spr┐⅔ */(spreen spreen, FileFormat fileformat);

   public abstract void loadFromFile(String s, FileFormat fileformat) throws Exception;

   public abstract void saveToFile(String s, FileFormat fileformat) throws Exception;

   public abstract spreen spr_u25D1__u250D_/* $VF was: spr◑┍ */() throws Exception;

   public abstract void loadFromStream(spreen spreen, FileFormat fileformat, String s) throws Exception;

   public abstract void loadFromFile(String s, String s1) throws Exception;

   public abstract void loadFromFile(String s) throws Exception;

   public abstract void saveToFile(OutputStream outputstream, FileFormat fileformat);

   public abstract void spr_u2523__u2155_/* $VF was: spr┣⅕ */(spreen spreen, FileFormat fileformat) throws Exception;

   public abstract void loadFromFile(String s, FileFormat fileformat, String s1) throws Exception;

   public abstract byte[] getBytes() throws Exception;
}
