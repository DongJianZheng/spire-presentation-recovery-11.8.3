package com.spire.presentation;

import com.spire.presentation.packages.spreen;
import java.io.InputStream;

public interface IAudioData {
   spreen spr_u2109__u00B6_/* $VF was: spr℉¶ */() throws Exception;

   InputStream getStream() throws Exception;

   String getPartName();

   void saveToFile(String s) throws Exception;

   byte[] getData();

   String getContentType();
}
