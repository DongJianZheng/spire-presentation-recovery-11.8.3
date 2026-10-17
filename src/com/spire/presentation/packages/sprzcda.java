package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class sprzcda extends sprkxca {
   public static HashMap<Integer, Integer> spr_u201D_ = new HashMap<>();
   public static HashMap<Integer, Integer> spr_u2031_ = new HashMap<>();

   @Override
   public char spr_u252E__u215B_/* $VF was: spr┮⅛ */(byte i) {
      return (char)spr_u201D_.get(i & 0xFF).intValue();
   }

   @Override
   public byte spr_u2444__u215C_/* $VF was: spr⑄⅜ */(char i) {
      if (spr_u2031_.containsKey(i)) {
         return spr_u2031_.get(i).byteValue();
      }

      short short14;
      switch (i) {
         case 167:
            short14 = 21;


            int b124 = 21;
            break;
         case 182:
            byte b123;
            short14 = b123 = 20;
            break;
         case 8252:
            byte b122;
            short14 = b122 = 19;
            break;
         case 8592:
            byte b121;
            short14 = b121 = 27;
            break;
         case 8593:
            byte b120;
            short14 = b120 = 24;
            break;
         case 8594:
            byte b119;
            short14 = b119 = 26;
            break;
         case 8595:
            byte b118;
            short14 = b118 = 25;
            break;
         case 8596:
            byte b117;
            short14 = b117 = 29;
            break;
         case 8597:
            byte b116;
            short14 = b116 = 18;
            break;
         case 8616:
            byte b115;
            short14 = b115 = 23;
            break;
         case 8735:
            byte b114;
            short14 = b114 = 28;
            break;
         case 8962:
            byte b113;
            short14 = b113 = 127;
            break;
         case 9472:
            short short13;
            short14 = short13 = 196;
            break;
         case 9474:
            short short12;
            short14 = short12 = 179;
            break;
         case 9484:
            short short11;
            short14 = short11 = 218;
            break;
         case 9488:
            short short10;
            short14 = short10 = 191;
            break;
         case 9492:
            short short9;
            short14 = short9 = 192;
            break;
         case 9496:
            short short8;
            short14 = short8 = 217;
            break;
         case 9552:
            short short7;
            short14 = short7 = 205;
            break;
         case 9553:
            short short6;
            short14 = short6 = 186;
            break;
         case 9556:
            short short5;
            short14 = short5 = 201;
            break;
         case 9559:
            short short4;
            short14 = short4 = 187;
            break;
         case 9562:
            short short3;
            short14 = short3 = 200;
            break;
         case 9565:
            short short2;
            short14 = short2 = 188;
            break;
         case 9604:
            short short1;
            short14 = short1 = 220;
            break;
         case 9644:
            byte b112;
            short14 = b112 = 22;
            break;
         case 9650:
            byte b111;
            short14 = b111 = 30;
            break;
         case 9658:
            byte b110;
            short14 = b110 = 16;
            break;
         case 9660:
            byte b109;
            short14 = b109 = 31;
            break;
         case 9668:
            byte b108;
            short14 = b108 = 17;
            break;
         case 9675:
            byte b107;
            short14 = b107 = 9;
            break;
         case 9688:
            byte b106;
            short14 = b106 = 8;
            break;
         case 9689:
            byte b105;
            short14 = b105 = 10;
            break;
         case 9786:
            byte b104;
            short14 = b104 = 1;
            break;
         case 9787:
            byte b103;
            short14 = b103 = 2;
            break;
         case 9788:
            byte b102;
            short14 = b102 = 15;
            break;
         case 9792:
            byte b101;
            short14 = b101 = 12;
            break;
         case 9794:
            byte b100;
            short14 = b100 = 11;
            break;
         case 9824:
            byte b99;
            short14 = b99 = 6;
            break;
         case 9827:
            byte b98;
            short14 = b98 = 5;
            break;
         case 9829:
            byte b97;
            short14 = b97 = 3;
            break;
         case 9830:
            byte b96;
            short14 = b96 = 4;
            break;
         case 9834:
            byte b95;
            short14 = b95 = 13;
            break;
         case 9835:
            byte b94;
            short14 = b94 = 14;
            break;
         case 65281:
            byte b93;
            short14 = b93 = 33;
            break;
         case 65282:
            byte b92;
            short14 = b92 = 34;
            break;
         case 65283:
            byte b91;
            short14 = b91 = 35;
            break;
         case 65284:
            byte b90;
            short14 = b90 = 36;
            break;
         case 65285:
            byte b89;
            short14 = b89 = 37;
            break;
         case 65286:
            byte b88;
            short14 = b88 = 38;
            break;
         case 65287:
            byte b87;
            short14 = b87 = 39;
            break;
         case 65288:
            byte b86;
            short14 = b86 = 40;
            break;
         case 65289:
            byte b85;
            short14 = b85 = 41;
            break;
         case 65290:
            byte b84;
            short14 = b84 = 42;
            break;
         case 65291:
            byte b83;
            short14 = b83 = 43;
            break;
         case 65292:
            byte b82;
            short14 = b82 = 44;
            break;
         case 65293:
            byte b81;
            short14 = b81 = 45;
            break;
         case 65294:
            byte b80;
            short14 = b80 = 46;
            break;
         case 65295:
            byte b79;
            short14 = b79 = 47;
            break;
         case 65296:
            byte b78;
            short14 = b78 = 48;
            break;
         case 65297:
            byte b77;
            short14 = b77 = 49;
            break;
         case 65298:
            byte b76;
            short14 = b76 = 50;
            break;
         case 65299:
            byte b75;
            short14 = b75 = 51;
            break;
         case 65300:
            byte b74;
            short14 = b74 = 52;
            break;
         case 65301:
            byte b73;
            short14 = b73 = 53;
            break;
         case 65302:
            byte b72;
            short14 = b72 = 54;
            break;
         case 65303:
            byte b71;
            short14 = b71 = 55;
            break;
         case 65304:
            byte b70;
            short14 = b70 = 56;
            break;
         case 65305:
            byte b69;
            short14 = b69 = 57;
            break;
         case 65306:
            byte b68;
            short14 = b68 = 58;
            break;
         case 65307:
            byte b67;
            short14 = b67 = 59;
            break;
         case 65308:
            byte b66;
            short14 = b66 = 60;
            break;
         case 65309:
            byte b65;
            short14 = b65 = 61;
            break;
         case 65310:
            byte b64;
            short14 = b64 = 62;
            break;
         case 65312:
            byte b63;
            short14 = b63 = 64;
            break;
         case 65313:
            byte b62;
            short14 = b62 = 65;
            break;
         case 65314:
            byte b61;
            short14 = b61 = 66;
            break;
         case 65315:
            byte b60;
            short14 = b60 = 67;
            break;
         case 65316:
            byte b59;
            short14 = b59 = 68;
            break;
         case 65317:
            byte b58;
            short14 = b58 = 69;
            break;
         case 65318:
            byte b57;
            short14 = b57 = 70;
            break;
         case 65319:
            byte b56;
            short14 = b56 = 71;
            break;
         case 65320:
            byte b55;
            short14 = b55 = 72;
            break;
         case 65321:
            byte b54;
            short14 = b54 = 73;
            break;
         case 65322:
            byte b53;
            short14 = b53 = 74;
            break;
         case 65323:
            byte b52;
            short14 = b52 = 75;
            break;
         case 65324:
            byte b51;
            short14 = b51 = 76;
            break;
         case 65325:
            byte b50;
            short14 = b50 = 77;
            break;
         case 65326:
            byte b49;
            short14 = b49 = 78;
            break;
         case 65327:
            byte b48;
            short14 = b48 = 79;
            break;
         case 65328:
            byte b47;
            short14 = b47 = 80;
            break;
         case 65329:
            byte b46;
            short14 = b46 = 81;
            break;
         case 65330:
            byte b45;
            short14 = b45 = 82;
            break;
         case 65331:
            byte b44;
            short14 = b44 = 83;
            break;
         case 65332:
            byte b43;
            short14 = b43 = 84;
            break;
         case 65333:
            byte b42;
            short14 = b42 = 85;
            break;
         case 65334:
            byte b41;
            short14 = b41 = 86;
            break;
         case 65335:
            byte b40;
            short14 = b40 = 87;
            break;
         case 65336:
            byte b39;
            short14 = b39 = 88;
            break;
         case 65337:
            byte b38;
            short14 = b38 = 89;
            break;
         case 65338:
            byte b37;
            short14 = b37 = 90;
            break;
         case 65339:
            byte b36;
            short14 = b36 = 91;
            break;
         case 65340:
            byte b35;
            short14 = b35 = 92;
            break;
         case 65341:
            byte b34;
            short14 = b34 = 93;
            break;
         case 65342:
            byte b33;
            short14 = b33 = 94;
            break;
         case 65343:
            byte b32;
            short14 = b32 = 95;
            break;
         case 65344:
            byte b31;
            short14 = b31 = 96;
            break;
         case 65345:
            byte b30;
            short14 = b30 = 97;
            break;
         case 65346:
            byte b29;
            short14 = b29 = 98;
            break;
         case 65347:
            byte b28;
            short14 = b28 = 99;
            break;
         case 65348:
            byte b27;
            short14 = b27 = 100;
            break;
         case 65349:
            byte b26;
            short14 = b26 = 101;
            break;
         case 65350:
            byte b25;
            short14 = b25 = 102;
            break;
         case 65351:
            byte b24;
            short14 = b24 = 103;
            break;
         case 65352:
            byte b23;
            short14 = b23 = 104;
            break;
         case 65353:
            byte b22;
            short14 = b22 = 105;
            break;
         case 65354:
            byte b21;
            short14 = b21 = 106;
            break;
         case 65355:
            byte b20;
            short14 = b20 = 107;
            break;
         case 65356:
            byte b19;
            short14 = b19 = 108;
            break;
         case 65357:
            byte b18;
            short14 = b18 = 109;
            break;
         case 65358:
            byte b17;
            short14 = b17 = 110;
            break;
         case 65359:
            byte b16;
            short14 = b16 = 111;
            break;
         case 65360:
            byte b15;
            short14 = b15 = 112;
            break;
         case 65361:
            byte b14;
            short14 = b14 = 113;
            break;
         case 65362:
            byte b13;
            short14 = b13 = 114;
            break;
         case 65363:
            byte b12;
            short14 = b12 = 115;
            break;
         case 65364:
            byte b11;
            short14 = b11 = 116;
            break;
         case 65365:
            byte b10;
            short14 = b10 = 117;
            break;
         case 65366:
            byte b9;
            short14 = b9 = 118;
            break;
         case 65367:
            byte b8;
            short14 = b8 = 119;
            break;
         case 65368:
            byte b7;
            short14 = b7 = 120;
            break;
         case 65369:
            byte b6;
            short14 = b6 = 121;
            break;
         case 65370:
            byte b5;
            short14 = b5 = 122;
            break;
         case 65371:
            byte b4;
            short14 = b4 = 123;
            break;
         case 65372:
            byte b3;
            short14 = b3 = 124;
            break;
         case 65373:
            byte b2;
            short14 = b2 = 125;
            break;
         case 65374:
            byte b1;
            short14 = b1 = 126;
            break;
         default:
            byte b0;
            short14 = b0 = 63;
      }

      return (byte)short14;
   }

   static {
      spr_u201D_.put(0, 0);
      spr_u201D_.put(1, 1);
      spr_u201D_.put(2, 2);
      spr_u201D_.put(3, 3);
      spr_u201D_.put(4, 4);
      spr_u201D_.put(5, 5);
      spr_u201D_.put(6, 6);
      spr_u201D_.put(7, 7);
      spr_u201D_.put(8, 8);
      spr_u201D_.put(9, 9);
      spr_u201D_.put(10, 10);
      spr_u201D_.put(11, 11);
      spr_u201D_.put(12, 12);
      spr_u201D_.put(13, 13);
      spr_u201D_.put(14, 14);
      spr_u201D_.put(15, 15);
      spr_u201D_.put(16, 16);
      spr_u201D_.put(17, 17);
      spr_u201D_.put(18, 18);
      spr_u201D_.put(19, 19);
      spr_u201D_.put(20, 20);
      spr_u201D_.put(21, 21);
      spr_u201D_.put(22, 22);
      spr_u201D_.put(23, 23);
      spr_u201D_.put(24, 24);
      spr_u201D_.put(25, 25);
      spr_u201D_.put(26, 26);
      spr_u201D_.put(27, 27);
      spr_u201D_.put(28, 28);
      spr_u201D_.put(29, 29);
      spr_u201D_.put(30, 30);
      spr_u201D_.put(31, 31);
      spr_u201D_.put(32, 32);
      spr_u201D_.put(33, 33);
      spr_u201D_.put(34, 34);
      spr_u201D_.put(35, 35);
      spr_u201D_.put(36, 36);
      spr_u201D_.put(37, 37);
      spr_u201D_.put(38, 38);
      spr_u201D_.put(39, 39);
      spr_u201D_.put(40, 40);
      spr_u201D_.put(41, 41);
      spr_u201D_.put(42, 42);
      spr_u201D_.put(43, 43);
      spr_u201D_.put(44, 44);
      spr_u201D_.put(45, 45);
      spr_u201D_.put(46, 46);
      spr_u201D_.put(47, 47);
      spr_u201D_.put(48, 48);
      spr_u201D_.put(49, 49);
      spr_u201D_.put(50, 50);
      spr_u201D_.put(51, 51);
      spr_u201D_.put(52, 52);
      spr_u201D_.put(53, 53);
      spr_u201D_.put(54, 54);
      spr_u201D_.put(55, 55);
      spr_u201D_.put(56, 56);
      spr_u201D_.put(57, 57);
      spr_u201D_.put(58, 58);
      spr_u201D_.put(59, 59);
      spr_u201D_.put(60, 60);
      spr_u201D_.put(61, 61);
      spr_u201D_.put(62, 62);
      spr_u201D_.put(63, 63);
      spr_u201D_.put(64, 64);
      spr_u201D_.put(65, 65);
      spr_u201D_.put(66, 66);
      spr_u201D_.put(67, 67);
      spr_u201D_.put(68, 68);
      spr_u201D_.put(69, 69);
      spr_u201D_.put(70, 70);
      spr_u201D_.put(71, 71);
      spr_u201D_.put(72, 72);
      spr_u201D_.put(73, 73);
      spr_u201D_.put(74, 74);
      spr_u201D_.put(75, 75);
      spr_u201D_.put(76, 76);
      spr_u201D_.put(77, 77);
      spr_u201D_.put(78, 78);
      spr_u201D_.put(79, 79);
      spr_u201D_.put(80, 80);
      spr_u201D_.put(81, 81);
      spr_u201D_.put(82, 82);
      spr_u201D_.put(83, 83);
      spr_u201D_.put(84, 84);
      spr_u201D_.put(85, 85);
      spr_u201D_.put(86, 86);
      spr_u201D_.put(87, 87);
      spr_u201D_.put(88, 88);
      spr_u201D_.put(89, 89);
      spr_u201D_.put(90, 90);
      spr_u201D_.put(91, 91);
      spr_u201D_.put(92, 92);
      spr_u201D_.put(93, 93);
      spr_u201D_.put(94, 94);
      spr_u201D_.put(95, 95);
      spr_u201D_.put(96, 96);
      spr_u201D_.put(97, 97);
      spr_u201D_.put(98, 98);
      spr_u201D_.put(99, 99);
      spr_u201D_.put(100, 100);
      spr_u201D_.put(101, 101);
      spr_u201D_.put(102, 102);
      spr_u201D_.put(103, 103);
      spr_u201D_.put(104, 104);
      spr_u201D_.put(105, 105);
      spr_u201D_.put(106, 106);
      spr_u201D_.put(107, 107);
      spr_u201D_.put(108, 108);
      spr_u201D_.put(109, 109);
      spr_u201D_.put(110, 110);
      spr_u201D_.put(111, 111);
      spr_u201D_.put(112, 112);
      spr_u201D_.put(113, 113);
      spr_u201D_.put(114, 114);
      spr_u201D_.put(115, 115);
      spr_u201D_.put(116, 116);
      spr_u201D_.put(117, 117);
      spr_u201D_.put(118, 118);
      spr_u201D_.put(119, 119);
      spr_u201D_.put(120, 120);
      spr_u201D_.put(121, 121);
      spr_u201D_.put(122, 122);
      spr_u201D_.put(123, 123);
      spr_u201D_.put(124, 124);
      spr_u201D_.put(125, 125);
      spr_u201D_.put(126, 126);
      spr_u201D_.put(127, 127);
      spr_u201D_.put(128, 8364);
      spr_u201D_.put(129, 129);
      spr_u201D_.put(130, 130);
      spr_u201D_.put(131, 131);
      spr_u201D_.put(132, 132);
      spr_u201D_.put(133, 8230);
      spr_u201D_.put(134, 134);
      spr_u201D_.put(135, 135);
      spr_u201D_.put(136, 136);
      spr_u201D_.put(137, 137);
      spr_u201D_.put(138, 138);
      spr_u201D_.put(139, 139);
      spr_u201D_.put(140, 140);
      spr_u201D_.put(141, 141);
      spr_u201D_.put(142, 142);
      spr_u201D_.put(143, 143);
      spr_u201D_.put(144, 144);
      spr_u201D_.put(145, 8216);
      spr_u201D_.put(146, 8217);
      spr_u201D_.put(147, 8220);
      spr_u201D_.put(148, 8221);
      spr_u201D_.put(149, 8226);
      spr_u201D_.put(150, 8211);
      spr_u201D_.put(151, 8212);
      spr_u201D_.put(152, 152);
      spr_u201D_.put(153, 153);
      spr_u201D_.put(154, 154);
      spr_u201D_.put(155, 155);
      spr_u201D_.put(156, 156);
      spr_u201D_.put(157, 157);
      spr_u201D_.put(158, 158);
      spr_u201D_.put(159, 159);
      spr_u201D_.put(160, 160);
      spr_u201D_.put(161, 3585);
      spr_u201D_.put(162, 3586);
      spr_u201D_.put(163, 3587);
      spr_u201D_.put(164, 3588);
      spr_u201D_.put(165, 3589);
      spr_u201D_.put(166, 3590);
      spr_u201D_.put(167, 3591);
      spr_u201D_.put(168, 3592);
      spr_u201D_.put(169, 3593);
      spr_u201D_.put(170, 3594);
      spr_u201D_.put(171, 3595);
      spr_u201D_.put(172, 3596);
      spr_u201D_.put(173, 3597);
      spr_u201D_.put(174, 3598);
      spr_u201D_.put(175, 3599);
      spr_u201D_.put(176, 3600);
      spr_u201D_.put(177, 3601);
      spr_u201D_.put(178, 3602);
      spr_u201D_.put(179, 3603);
      spr_u201D_.put(180, 3604);
      spr_u201D_.put(181, 3605);
      spr_u201D_.put(182, 3606);
      spr_u201D_.put(183, 3607);
      spr_u201D_.put(184, 3608);
      spr_u201D_.put(185, 3609);
      spr_u201D_.put(186, 3610);
      spr_u201D_.put(187, 3611);
      spr_u201D_.put(188, 3612);
      spr_u201D_.put(189, 3613);
      spr_u201D_.put(190, 3614);
      spr_u201D_.put(191, 3615);
      spr_u201D_.put(192, 3616);
      spr_u201D_.put(193, 3617);
      spr_u201D_.put(194, 3618);
      spr_u201D_.put(195, 3619);
      spr_u201D_.put(196, 3620);
      spr_u201D_.put(197, 3621);
      spr_u201D_.put(198, 3622);
      spr_u201D_.put(199, 3623);
      spr_u201D_.put(200, 3624);
      spr_u201D_.put(201, 3625);
      spr_u201D_.put(202, 3626);
      spr_u201D_.put(203, 3627);
      spr_u201D_.put(204, 3628);
      spr_u201D_.put(205, 3629);
      spr_u201D_.put(206, 3630);
      spr_u201D_.put(207, 3631);
      spr_u201D_.put(208, 3632);
      spr_u201D_.put(209, 3633);
      spr_u201D_.put(210, 3634);
      spr_u201D_.put(211, 3635);
      spr_u201D_.put(212, 3636);
      spr_u201D_.put(213, 3637);
      spr_u201D_.put(214, 3638);
      spr_u201D_.put(215, 3639);
      spr_u201D_.put(216, 3640);
      spr_u201D_.put(217, 3641);
      spr_u201D_.put(218, 3642);
      spr_u201D_.put(219, 63681);
      spr_u201D_.put(220, 63682);
      spr_u201D_.put(221, 63683);
      spr_u201D_.put(222, 63684);
      spr_u201D_.put(223, 3647);
      spr_u201D_.put(224, 3648);
      spr_u201D_.put(225, 3649);
      spr_u201D_.put(226, 3650);
      spr_u201D_.put(227, 3651);
      spr_u201D_.put(228, 3652);
      spr_u201D_.put(229, 3653);
      spr_u201D_.put(230, 3654);
      spr_u201D_.put(231, 3655);
      spr_u201D_.put(232, 3656);
      spr_u201D_.put(233, 3657);
      spr_u201D_.put(234, 3658);
      spr_u201D_.put(235, 3659);
      spr_u201D_.put(236, 3660);
      spr_u201D_.put(237, 3661);
      spr_u201D_.put(238, 3662);
      spr_u201D_.put(239, 3663);
      spr_u201D_.put(240, 3664);
      spr_u201D_.put(241, 3665);
      spr_u201D_.put(242, 3666);
      spr_u201D_.put(243, 3667);
      spr_u201D_.put(244, 3668);
      spr_u201D_.put(245, 3669);
      spr_u201D_.put(246, 3670);
      spr_u201D_.put(247, 3671);
      spr_u201D_.put(248, 3672);
      spr_u201D_.put(249, 3673);
      spr_u201D_.put(250, 3674);
      spr_u201D_.put(251, 3675);
      spr_u201D_.put(252, 63685);
      spr_u201D_.put(253, 63686);
      spr_u201D_.put(254, 63687);
      spr_u201D_.put(255, 63688);
      Iterator iterator = spr_u201D_.entrySet().iterator();

      for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
         Entry entry = (Entry)iterator.next();
         spr_u2031_.put((Integer)entry.getValue(), (Integer)entry.getKey());
      }
   }

   public sprzcda() {
      super(874);
   }
}
