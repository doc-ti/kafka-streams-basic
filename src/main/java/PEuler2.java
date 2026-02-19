import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Hashtable;
import java.util.List;

public class PEuler2 {


	public static void main(String[] args) {
//		ArrayList<Integer> x = generaNPrimos(100000) ;
//		ArrayList<Integer> primos = ToolsEuler.generaPrimosMenoresQue(100000000) ;
//		System.out.println(x.size() + " - " + x.get(x.size()-1)) ;
		
//		
//		int s = sumaDivisoresPropios(3628800) ;
//		System.out.println(s);
		
//		problem23() ;
//		problem51() ;
		
		
//		String aux = "1" ;
//		for ( int pos = 0 ; pos < aux.length(); pos++ ) {
////			if ( aux.length() > 1 ) {
//				System.out.println(aux) ;
//				aux = aux.substring(aux.length()-1, aux.length()) + aux.substring(0, aux.length()-1) ;
////			}
//		}
		
//		problem35() ;

//		System.out.println(720%7) ;
//		
//		long l = 100000000 ;
//		System.out.println ( l*l*l*l) ;
//
//		System.out.println(Long.MAX_VALUE) ;
//		System.out.println(Integer.MAX_VALUE) ;

//		problem381() ;
//		problem24Bueno() ;
		
//		problem14() ;

		
		problem101() ;
	}
	
	@SuppressWarnings("unused")
	private static void problemX() {
		
		
	}
	
	long polinomioP101 ( long n) {
		
		long coefs[] = {1,-1,1,-1,1,-1,1,-1,1,-1,1};  
		long res = coefs[0]  ;
		long nPower = 1 ;
		
		
		for ( int c = 1 ; c<=10 ; c++) {
			nPower *= n ;
			
			res += coefs[c]*nPower ;
			//x^10-x^9+x^8-x^7+x^6-x^5+x^4-x^3+x^2-x+1
			
		}
		
		return res ;
	}
	
	private static void problem101() {
		
		for ( int numEl = 2; numEl <= 2 ; numEl++) {
			
			long valores[] = new long[numEl];
			for (int index = 1 ; index <= numEl ; index++) {
				long val = index*index*index ;
				valores[index-1] = val ;
			}
			
//			ToolsEuler.imprimirMatriz(valores) ;
			
			long coefsEcuaciones[][] = new long[numEl][numEl];
			
			for ( long j = 0 ; j<numEl ; j++) {
				long n = 1 ;
				for ( long i = 0 ; i<numEl ; i++) {
					coefsEcuaciones[(int) j][(int) i] = n;
					n = n*(j+1) ;
				}
			}
			
			ToolsEuler.imprimirMatriz(coefsEcuaciones);
			ToolsEuler.resuelveSistema( coefsEcuaciones, valores) ;
			
		}
		
	}
	
	
	
	private static void problem64() {

		int numPeriodoImpar = 0 ;
		
		for ( int n = 2; n <= 10000 ; n++) {

			try {
				int a0 = (int) Math.floor(Math.sqrt((double) n)) ;
//				System.out.println(n + " - " + a0) ;
				
				int mk = 0 ;
				int dk = 1 ;
				int ak = a0 ;

				int mk1 = -1 ;
				int dk1 = -1 ;
				int ak1 = -1 ;
				
//				mk1 = dk*ak - mk ;
//				dk1 = (n - mk1*mk1)/dk ;
//				ak1 = (a0+mk1)/dk1 ;
//
				int k = 0 ;
//				System.out.println ( n + " - k:" + k + " - ak:" + ak1 + " - dk:" + dk1 + " - mk1:" + mk1  ) ;
//
				int dkbase = dk1 ;
				int mkbase = mk1 ;

				ArrayList<Integer> arr = new ArrayList<Integer>() ;

				do {
					k++ ;
					mk1 = dk*ak - mk ;
					dk1 = (n - mk1*mk1)/dk ;
					ak1 = (a0+mk1)/dk1 ;
					
//					System.out.println ( n + " - k:" + k + " - ak:" + ak1 + " - dk:" + dk1 + " - mk1:" + mk1  ) ;

					if ( k == 1 ) {
						dkbase = dk1 ;
						mkbase = mk1 ;
					}
					
					if ( mk1 != mkbase  ||  dk1 != dkbase || k==1 ) {
						arr.add(ak1) ;
					}
					ak = ak1 ;
					dk = dk1 ;
					mk = mk1 ;
				}			
				while (  mk1 != mkbase  ||  dk1 != dkbase || k==1) ;
				
				if ( arr.size()%2 == 1 ) {
					numPeriodoImpar++;
				}
				System.out.println( n + " : " + a0 + ";" + arr.toString() + " - " + numPeriodoImpar) ;
			} catch (Exception ex) {}
			
		}
		
		
		
	}

	private static void problem48() {
		
		BigInteger r = new BigInteger("0") ;
		
		for ( int n = 1 ; n<= 1000 ; n++) {
			BigInteger aux = new BigInteger(Integer.toString(n)) ;
			r = r.add( aux.pow(n)) ;
		}
		
		r = r.mod(new BigInteger("10000000000")) ;
		System.out.println (r) ;
		
	}

	private static void problem50() {
		
		ArrayList<Integer> primos = ToolsEuler.generaPrimosMenoresQue(1000000) ;
		
		int maxSize = 0 ;
		for ( int pos = primos.size()-1 ; pos >= 0 ; pos--) {
			int p = primos.get(pos) ;
			for ( int posAux = 0 ; posAux < primos.size() ; posAux++) {
				
				if ( primos.get(posAux) < p ) { 
					int posAux2 = posAux ;
					int sum = 0 ;
					ArrayList<Integer> arr = new ArrayList<Integer>() ;
					while ( sum < p && posAux2 < primos.size() && primos.get(posAux2) < p) {
						sum += primos.get(posAux2) ;
						arr.add(primos.get(posAux2)) ;
						posAux2++ ;
					}
					
					if ( sum == p ) {
						if ( arr.size() > maxSize ) {
							maxSize = arr.size()  ;
							System.out.println(p + " - " + maxSize + " "  + arr.toString());
						}
					}
				}
			}
		}
	}

	private static void problem24Bueno() {

        List<Integer> elementos = Arrays.asList(0,1,2,3,4,5,6,7,8,9);
        List<List<Integer>> permutaciones = ToolsEuler.generarPermutaciones(elementos);
        
        System.out.println(permutaciones.size() );
        
        
        ArrayList<String> permString = new ArrayList<String>();
        for (List<Integer> p : permutaciones) {
            permString.add(p.toString());
        }       
        
        Collections.sort(permString); 
        
        System.out.println ( permString.get(999999) ) ;
		
	}

	@SuppressWarnings("unused")
	private static void problem25() {

		int index = 2 ;
		BigInteger Fa = new BigInteger("1") ;
		BigInteger Fb = new BigInteger("1") ;
		BigInteger Fc ;
		
		while (Fa.toString().length()< 1000 ) {
			Fc = Fb.add(Fa) ;
			Fa = Fb ;
			Fb = Fc ;
			index++ ;
			System.out.println ( index + " - " + Fc.toString()  ) ;
		}
		
		
		

		
	}

	@SuppressWarnings("unused")
	private static void problem14() {

		long cMax = 0 ;
		for ( long n = 1 ; n<=1000000; n++) {
			
			long nAux = n ;
			long cAux = 1 ;
			
			while ( nAux > 1 ) {
				if ( nAux%2 == 0 ) {
					nAux = nAux/2 ;
				} else {
					nAux = nAux*3 + 1 ;
				}
				cAux++ ;
//				System.out.println(cAux + " - " + nAux) ;
			}
			
			if (cAux > cMax) {
				cMax = cAux ;
				System.out.println ( n + " - " + cMax) ;
			}
		}
	}

	
	
	@SuppressWarnings("unused")
	private static void problem13() {

		BigInteger d = new BigInteger("0") ;
		
		d = d.add( new BigInteger("37107287533902102798797998220837590246510135740250"));
		d = d.add( new BigInteger("46376937677490009712648124896970078050417018260538"));
		d = d.add( new BigInteger("74324986199524741059474233309513058123726617309629"));
		d = d.add( new BigInteger("91942213363574161572522430563301811072406154908250"));
		d = d.add( new BigInteger("23067588207539346171171980310421047513778063246676"));
		d = d.add( new BigInteger("89261670696623633820136378418383684178734361726757"));
		d = d.add( new BigInteger("28112879812849979408065481931592621691275889832738"));
		d = d.add( new BigInteger("44274228917432520321923589422876796487670272189318"));
		d = d.add( new BigInteger("47451445736001306439091167216856844588711603153276"));
		d = d.add( new BigInteger("70386486105843025439939619828917593665686757934951"));
		d = d.add( new BigInteger("62176457141856560629502157223196586755079324193331"));
		d = d.add( new BigInteger("64906352462741904929101432445813822663347944758178"));
		d = d.add( new BigInteger("92575867718337217661963751590579239728245598838407"));
		d = d.add( new BigInteger("58203565325359399008402633568948830189458628227828"));
		d = d.add( new BigInteger("80181199384826282014278194139940567587151170094390"));
		d = d.add( new BigInteger("35398664372827112653829987240784473053190104293586"));
		d = d.add( new BigInteger("86515506006295864861532075273371959191420517255829"));
		d = d.add( new BigInteger("71693888707715466499115593487603532921714970056938"));
		d = d.add( new BigInteger("54370070576826684624621495650076471787294438377604"));
		d = d.add( new BigInteger("53282654108756828443191190634694037855217779295145"));
		d = d.add( new BigInteger("36123272525000296071075082563815656710885258350721"));
		d = d.add( new BigInteger("45876576172410976447339110607218265236877223636045"));
		d = d.add( new BigInteger("17423706905851860660448207621209813287860733969412"));
		d = d.add( new BigInteger("81142660418086830619328460811191061556940512689692"));
		d = d.add( new BigInteger("51934325451728388641918047049293215058642563049483"));
		d = d.add( new BigInteger("62467221648435076201727918039944693004732956340691"));
		d = d.add( new BigInteger("15732444386908125794514089057706229429197107928209"));
		d = d.add( new BigInteger("55037687525678773091862540744969844508330393682126"));
		d = d.add( new BigInteger("18336384825330154686196124348767681297534375946515"));
		d = d.add( new BigInteger("80386287592878490201521685554828717201219257766954"));
		d = d.add( new BigInteger("78182833757993103614740356856449095527097864797581"));
		d = d.add( new BigInteger("16726320100436897842553539920931837441497806860984"));
		d = d.add( new BigInteger("48403098129077791799088218795327364475675590848030"));
		d = d.add( new BigInteger("87086987551392711854517078544161852424320693150332"));
		d = d.add( new BigInteger("59959406895756536782107074926966537676326235447210"));
		d = d.add( new BigInteger("69793950679652694742597709739166693763042633987085"));
		d = d.add( new BigInteger("41052684708299085211399427365734116182760315001271"));
		d = d.add( new BigInteger("65378607361501080857009149939512557028198746004375"));
		d = d.add( new BigInteger("35829035317434717326932123578154982629742552737307"));
		d = d.add( new BigInteger("94953759765105305946966067683156574377167401875275"));
		d = d.add( new BigInteger("88902802571733229619176668713819931811048770190271"));
		d = d.add( new BigInteger("25267680276078003013678680992525463401061632866526"));
		d = d.add( new BigInteger("36270218540497705585629946580636237993140746255962"));
		d = d.add( new BigInteger("24074486908231174977792365466257246923322810917141"));
		d = d.add( new BigInteger("91430288197103288597806669760892938638285025333403"));
		d = d.add( new BigInteger("34413065578016127815921815005561868836468420090470"));
		d = d.add( new BigInteger("23053081172816430487623791969842487255036638784583"));
		d = d.add( new BigInteger("11487696932154902810424020138335124462181441773470"));
		d = d.add( new BigInteger("63783299490636259666498587618221225225512486764533"));
		d = d.add( new BigInteger("67720186971698544312419572409913959008952310058822"));
		d = d.add( new BigInteger("95548255300263520781532296796249481641953868218774"));
		d = d.add( new BigInteger("76085327132285723110424803456124867697064507995236"));
		d = d.add( new BigInteger("37774242535411291684276865538926205024910326572967"));
		d = d.add( new BigInteger("23701913275725675285653248258265463092207058596522"));
		d = d.add( new BigInteger("29798860272258331913126375147341994889534765745501"));
		d = d.add( new BigInteger("18495701454879288984856827726077713721403798879715"));
		d = d.add( new BigInteger("38298203783031473527721580348144513491373226651381"));
		d = d.add( new BigInteger("34829543829199918180278916522431027392251122869539"));
		d = d.add( new BigInteger("40957953066405232632538044100059654939159879593635"));
		d = d.add( new BigInteger("29746152185502371307642255121183693803580388584903"));
		d = d.add( new BigInteger("41698116222072977186158236678424689157993532961922"));
		d = d.add( new BigInteger("62467957194401269043877107275048102390895523597457"));
		d = d.add( new BigInteger("23189706772547915061505504953922979530901129967519"));
		d = d.add( new BigInteger("86188088225875314529584099251203829009407770775672"));
		d = d.add( new BigInteger("11306739708304724483816533873502340845647058077308"));
		d = d.add( new BigInteger("82959174767140363198008187129011875491310547126581"));
		d = d.add( new BigInteger("97623331044818386269515456334926366572897563400500"));
		d = d.add( new BigInteger("42846280183517070527831839425882145521227251250327"));
		d = d.add( new BigInteger("55121603546981200581762165212827652751691296897789"));
		d = d.add( new BigInteger("32238195734329339946437501907836945765883352399886"));
		d = d.add( new BigInteger("75506164965184775180738168837861091527357929701337"));
		d = d.add( new BigInteger("62177842752192623401942399639168044983993173312731"));
		d = d.add( new BigInteger("32924185707147349566916674687634660915035914677504"));
		d = d.add( new BigInteger("99518671430235219628894890102423325116913619626622"));
		d = d.add( new BigInteger("73267460800591547471830798392868535206946944540724"));
		d = d.add( new BigInteger("76841822524674417161514036427982273348055556214818"));
		d = d.add( new BigInteger("97142617910342598647204516893989422179826088076852"));
		d = d.add( new BigInteger("87783646182799346313767754307809363333018982642090"));
		d = d.add( new BigInteger("10848802521674670883215120185883543223812876952786"));
		d = d.add( new BigInteger("71329612474782464538636993009049310363619763878039"));
		d = d.add( new BigInteger("62184073572399794223406235393808339651327408011116"));
		d = d.add( new BigInteger("66627891981488087797941876876144230030984490851411"));
		d = d.add( new BigInteger("60661826293682836764744779239180335110989069790714"));
		d = d.add( new BigInteger("85786944089552990653640447425576083659976645795096"));
		d = d.add( new BigInteger("66024396409905389607120198219976047599490197230297"));
		d = d.add( new BigInteger("64913982680032973156037120041377903785566085089252"));
		d = d.add( new BigInteger("16730939319872750275468906903707539413042652315011"));
		d = d.add( new BigInteger("94809377245048795150954100921645863754710598436791"));
		d = d.add( new BigInteger("78639167021187492431995700641917969777599028300699"));
		d = d.add( new BigInteger("15368713711936614952811305876380278410754449733078"));
		d = d.add( new BigInteger("40789923115535562561142322423255033685442488917353"));
		d = d.add( new BigInteger("44889911501440648020369068063960672322193204149535"));
		d = d.add( new BigInteger("41503128880339536053299340368006977710650566631954"));
		d = d.add( new BigInteger("81234880673210146739058568557934581403627822703280"));
		d = d.add( new BigInteger("82616570773948327592232845941706525094512325230608"));
		d = d.add( new BigInteger("22918802058777319719839450180888072429661980811197"));
		d = d.add( new BigInteger("77158542502016545090413245809786882778948721859617"));
		d = d.add( new BigInteger("72107838435069186155435662884062257473692284509516"));
		d = d.add( new BigInteger("20849603980134001723930671666823555245252804609722"));
		d = d.add( new BigInteger("53503534226472524250874054075591789781264330331690"));
	
		
		System.out.println(d.toString()) ;
	}

	@SuppressWarnings("unused")
	private static void problem16() {
		BigDecimal d = new BigDecimal(2).pow(1000) ;
		
		String aux = d.toString() ;
		
		System.out.println ( aux.length() ) ;
		
		int s = 0 ;
		for ( int pos = 0 ; pos < aux.length(); pos++ ) {
			s+= aux.charAt(pos)-48 ;
		}
		
		System.out.println("P16: " + s) ;
		
	}

	@SuppressWarnings("unused")
	private static void problem17() {
		BigDecimal d = new BigDecimal(1);
		
		for ( int i = 2 ; i<= 100;i++) {
			d = d.multiply(new BigDecimal(i)) ;
		}
		
		String aux = d.toString() ;
		
		System.out.println ( aux.length() ) ;
		
		int s = 0 ;
		for ( int pos = 0 ; pos < aux.length(); pos++ ) {
			s+= aux.charAt(pos)-48 ;
		}
		
		System.out.println("P16: " + s) ;
		
	}

	@SuppressWarnings("unused")
	private static void problem381() {
		ArrayList<Integer> primos = ToolsEuler.generaPrimosMenoresQue(100000000) ;
		
		System.out.println( primos.size() ) ;
		
		long sumTotal = 0 ;
		long cTotal = 0 ;
		for ( int p : primos) {
			
			cTotal++ ;
			
//			if ( cTotal%100000 == 0 ) {
//				System.out.println( cTotal );
//			}
			
			int sAux = p-1 ;
			if ( p>= 5 && p < 100000000 ) {
				for ( int i = 1 ; i<=4; i++) {
					long kAux = 1 ;
					for ( int j = 0 ; j<i ; j++) {
						kAux = ((long) (kAux*(p-j-1)))%p ;
					}

					int c= 1 ;
//					System.out.println( p + " - " + i + " - " + kAux + " - " + c + " --------------") ;
					long kAuxTmp = kAux ;
					while ( kAuxTmp%p != p-1 ) {
						c++ ;
						kAuxTmp += kAux ;
					}
//					System.out.println( p + " - " + i + " - " + kAux + " - " + c) ;
					
					sAux= (sAux+c)%p ;
//					System.out.println( p + " - " + i + " - " + kAux + " - " + c + " total: " + sAux) ;
				}
				
				sumTotal += sAux ;
				System.out.println( (10000*cTotal / primos.size()) + " - " + p + " - " + sumTotal) ;
				
			}
		}
		
		System.out.println( 12 + " - FIN" + sumTotal) ;
		
	}


	@SuppressWarnings("unused")
	private static void problem35() {

		ArrayList<Integer> lista = ToolsEuler.generaPrimosMenoresQue(1000000) ;

		int cont = 0 ;
		for ( int p : lista) {
			String aux = Integer.toString(p) ;
			boolean isFam = true ;
			for ( int pos = 0 ; pos < aux.length(); pos++ ) {
				if ( ! lista.contains(Integer.parseInt(aux)) ) {
					isFam = false ;
				}
//				System.out.println(aux) ;
				aux = aux.substring(aux.length()-1, aux.length()) + aux.substring(0, aux.length()-1) ;
			}
			
			if (isFam) {
				cont++ ;
				System.out.println( p  + " - " + cont) ;
			}
			
		}
		
		
		
		
	}


	@SuppressWarnings("unused")
	private static void problem51() {
		
		ArrayList<Integer> primos = ToolsEuler.generaPrimosMenoresQue(100000000) ;
		
		System.out.println( primos.size()) ;
		
		Hashtable<String, ArrayList<Integer>> htFinal = new Hashtable<String, ArrayList<Integer>>(); 
		
		for ( int pos = 0 ; pos < primos.size(); pos++) {
			int p = primos.get(pos) ;
//			if ( p>= 10000000) {
				buscaFamilias(htFinal, p) ;
//			}
		}
		
		buscaFamilias(htFinal, 563333) ;
		
	}

	private static void buscaFamilias(Hashtable<String, ArrayList<Integer>> htFinal, int p) {
		String aux = Integer.toString(p) ;
		Hashtable<Character, ArrayList<Integer>> map = new Hashtable<Character, ArrayList<Integer>>();
		for ( char c='0'; c<= '9'; c++) {
			map.put(c, new ArrayList<Integer>()) ;
		}
		
		for ( int pos = 0 ; pos < aux.length() ; pos++) {
			char c = aux.charAt(pos) ;
			map.get(c).add(pos) ;
		}

		for ( char c='0'; c<= '9'; c++) {
			ArrayList<Integer> mapAux = map.get(c) ;
//			System.out.println( c + " - " + mapAux);
			int maxN = 2 ;
			
			while ( map.get(c).size() >= maxN ) {
				List<List<Integer>> combs = ToolsEuler.generarCombinaciones(mapAux, maxN) ;
				for ( List<Integer> myComb : combs) {
					StringBuilder sb = new StringBuilder(aux);
					for ( int pos : myComb) {
						sb.setCharAt(pos, '?');
					}
					
					String auxC = sb.toString();
					
//					System.out.println( auxC) ;
					
					ArrayList<Integer> mapAuxFinal = htFinal.get(auxC) ;
					
					if (mapAuxFinal ==  null ) {
						mapAuxFinal = new ArrayList<Integer> () ;
						htFinal.put(auxC, mapAuxFinal) ;
					}
					
					mapAuxFinal.add(p) ;
					if ( mapAuxFinal.size() >= 8 ) {
						System.out.println( auxC + " - " + mapAuxFinal) ;
					}
					
					
				}
				maxN++ ;
			}
		}
	}

	@SuppressWarnings("unused")
	private static void problem24() {
		
		Hashtable<Integer, Integer> fact = new Hashtable<Integer, Integer>() ;
		
		int factX = 1 ;
		fact.put(0, 1) ;
		fact.put(1, 1) ;
		for (int n=2; n<10 ; n++) {
			factX*=n;
			fact.put(n, factX) ;
		}
		
		
		int total = 0 ;
		
		for ( int n = 3 ; n< 2540160 ; n++) {
//		for ( int n = 145 ; n< 146; n++) {
			String aux = Integer.toString(n) ;
			int sum = 0 ;
			for ( int pos = 0 ; pos<aux.length(); pos++) {
				sum += fact.get(aux.charAt(pos)-48) ;
			}
			
			if ( n == sum ) {
				total += sum ;
				System.out.println(n + " - " + sum + "- " + total );
			}
		}
	}

	@SuppressWarnings("unused")
	private static void problem23() {
		
		int suma = 0 ;
		
		ArrayList<Integer> arr = new ArrayList<Integer>() ;
		for (int n = 12 ; n <= 28123  ; n++) {
			int sigma = ToolsEuler.sumaDivisoresPropios(n) ;
			if ( sigma > n ) {
				arr.add(n) ;
			}
		}

		for (int n = 1 ; n <= 28123  ; n++) {
			
			if ( n%500 == 0 ) System.out.println(n) ;
			boolean found = false ;
			for ( int i = 0 ; i<arr.size() ; i++) {
				for ( int j = i ; j<arr.size() ; j++) {
					if ( n == arr.get(i) + arr.get(j) ) {
						
//						System.out.println ( n + " = " + arr.get(i) + " + " + arr.get(j) ) ;
						
						found = true;
						i = arr.size();
						j = arr.size();
					}
				}
			}
			
			if ( ! found ) {
				suma += n ;
			}
		}

		System.out.println(suma ) ;

	}
		
	@SuppressWarnings("unused")
	private static void problem12(Object object) {

		int sum = 0 ;
		for ( int n = 1 ; n < 100100; n++) {
			int b = ToolsEuler.sumaDivisoresPropios(n) ;
			int a = ToolsEuler.sumaDivisoresPropios(b) ;
			if ( a==n && b!=n ) {
				sum += n ;
			}
		}
		System.out.println(sum) ;
		
	}
	
	
	@SuppressWarnings("unused")
	private static void problem21(Object object) {

		int max = 0 ;
		
		int nTriangular = 0 ;
		for ( int n = 1 ; n < 1000000; n++) {
			nTriangular+=n ;
			int c = ToolsEuler.cuentaDivisoresPropiosOld(nTriangular ) ;
//			System.out.println("NTRIANG:" + nTriangular+ " - " + n  +  " - " + c) ;
			
			if ( c> max) {
				System.out.println("MAX:" + nTriangular+ " - " + n  +  " - " + c) ;
				max = c ;
			}
			
			if ( n%1000 == 0 ) {
				System.out.println("NTRIANG:" + nTriangular+ " - " + n  +  " - " + c) ;
			}
			
			if ( c > 500) {
				System.out.println(nTriangular + "/" + n) ;
				System.exit(0) ;
			}
		}
		
	}

	
	@SuppressWarnings("unused")
	private static void problem11(Object object) {

		int[][] grid = {
	            {8, 2, 22, 97, 38, 15, 0, 40, 0, 75, 4, 5, 7, 78, 52, 12, 50, 77, 91, 8},
	            {49, 49, 99, 40, 17, 81, 18, 57, 60, 87, 17, 40, 98, 43, 69, 48, 4, 56, 62, 0},
	            {81, 49, 31, 73, 55, 79, 14, 29, 93, 71, 40, 67, 53, 88, 30, 3, 49, 13, 36, 65},
	            {52, 70, 95, 23, 4, 60, 11, 42, 69, 24, 68, 56, 1, 32, 56, 71, 37, 2, 36, 91},
	            {22, 31, 16, 71, 51, 67, 63, 89, 41, 92, 36, 54, 22, 40, 40, 28, 66, 33, 13, 80},
	            {24, 47, 32, 60, 99, 3, 45, 2, 44, 75, 33, 53, 78, 36, 84, 20, 35, 17, 12, 50},
	            {32, 98, 81, 28, 64, 23, 67, 10, 26, 38, 40, 67, 59, 54, 70, 66, 18, 38, 64, 70},
	            {67, 26, 20, 68, 2, 62, 12, 20, 95, 63, 94, 39, 63, 8, 40, 91, 66, 49, 94, 21},
	            {24, 55, 58, 5, 66, 73, 99, 26, 97, 17, 78, 78, 96, 83, 14, 88, 34, 89, 63, 72},
	            {21, 36, 23, 9, 75, 0, 76, 44, 20, 45, 35, 14, 0, 61, 33, 97, 34, 31, 33, 95},
	            {78, 17, 53, 28, 22, 75, 31, 67, 15, 94, 3, 80, 4, 62, 16, 14, 9, 53, 56, 92},
	            {16, 39, 5, 42, 96, 35, 31, 47, 55, 58, 88, 24, 0, 17, 54, 24, 36, 29, 85, 57},
	            {86, 56, 0, 48, 35, 71, 89, 7, 5, 44, 44, 37, 44, 60, 21, 58, 51, 54, 17, 58},
	            {19, 80, 81, 68, 5, 94, 47, 69, 28, 73, 92, 13, 86, 52, 17, 77, 4, 89, 55, 40},
	            {4, 52, 8, 83, 97, 35, 99, 16, 7, 97, 57, 32, 16, 26, 26, 79, 33, 27, 98, 66},
	            {88, 36, 68, 87, 57, 62, 20, 72, 3, 46, 33, 67, 46, 55, 12, 32, 63, 93, 53, 69},
	            {4, 42, 16, 73, 38, 25, 39, 11, 24, 94, 72, 18, 8, 46, 29, 32, 40, 62, 76, 36},
	            {20, 69, 36, 41, 72, 30, 23, 88, 34, 62, 99, 69, 82, 67, 59, 85, 74, 4, 36, 16},
	            {20, 73, 35, 29, 78, 31, 90, 1, 74, 31, 49, 71, 48, 86, 81, 16, 23, 57, 5, 54},
	            {1, 70, 54, 71, 83, 51, 54, 69, 16, 92, 33, 48, 61, 43, 52, 1, 89, 19, 67, 48}
	        };

	        int maxProduct = 0;

	        for ( int i = 0 ; i < 20 ; i++) {
		        for ( int j = 0 ; j < 20 ; j++) {
		        	if ( j + 3 < 20 ) {
		        		int paux1 = 1 ;
		        		for (int p = 0 ; p<4 ; p++) {
		        			paux1 *= grid[i][j+p] ;
		        		}
			        	if ( paux1 > maxProduct ) {
			        		maxProduct = paux1 ;
			        	}
		        	}
		        	
		        	if ( i + 3 < 20 ) {
		        		int paux2 = 1 ;
		        		for (int p = 0 ; p<4 ; p++) {
		        			paux2 *= grid[i+p][j] ;
		        		}
			        	if ( paux2 > maxProduct ) {
			        		maxProduct = paux2 ;
			        	}
		        	}
		        	if ( j + 3 < 20 && i+3 < 20) {
		        		int paux3 = 1 ;
		        		for (int p = 0 ; p<4 ; p++) {
		        			paux3 *= grid[i+p][j+p] ;
		        		}
			        	if ( paux3 > maxProduct ) {
			        		maxProduct = paux3 ;
			        	}
		        	}

		        	if ( j + 3 < 20 && i-3>= 0) {
		        		int paux3 = 1 ;
		        		for (int p = 0 ; p<4 ; p++) {
		        			paux3 *= grid[i-p][j+p] ;
		        		}
			        	if ( paux3 > maxProduct ) {
			        		maxProduct = paux3 ;
			        	}
		        	}
		        	
		        	
		        }
	        	
	        }
	        System.out.println("Mayor producto de 4 números adyacentes: " + maxProduct);
	        
	}


	public static void problem9(String[] args) {
		
		for ( int n=1 ; n<500 ; n++) {
			for ( int m=n+1 ; m<500 ; m++) {
			
				int a = m*m-n*n ;
				int b = 2*m*n ;
				int c = m*m+n*n ;
			
				if ( a+b+c == 1000 ) {
					System.out.println(a*b*c ) ;
				}
			}
		}
		
	}
	
	
	@SuppressWarnings("unused")
	public static void problem8(String[] args) {
	String cadena = 
			"73167176531330624919225119674426574742355349194934" +
	"96983520312774506326239578318016984801869478851843"+
	"85861560789112949495459501737958331952853208805511"+
	"12540698747158523863050715693290963295227443043557"+
	"66896648950445244523161731856403098711121722383113"+
	"62229893423380308135336276614282806444486645238749"+
	"30358907296290491560440772390713810515859307960866"+
	"70172427121883998797908792274921901699720888093776"+
	"65727333001053367881220235421809751254540594752243"+
	"52584907711670556013604839586446706324415722155397"+
	"53697817977846174064955149290862569321978468622482"+
	"83972241375657056057490261407972968652414535100474"+
	"82166370484403199890008895243450658541227588666881"+
	"16427171479924442928230863465674813919123162824586"+
	"17866458359124566529476545682848912883142607690042"+
	"24219022671055626321111109370544217506941658960408"+
	"07198403850962455444362981230987879927244284909188"+
	"84580156166097919133875499200524063689912560717606"+
	"05886116467109405077541002256983155200055935729725"+
	"71636269561882670428252483600823257530420752963450" ;

		long max = 0 ;
	
		for ( int n=0 ; n< cadena.length() - 13 ; n++) {
			long p = 1 ;
			for ( int pos = n ; pos < n+13; pos++) {
				p = p*(cadena.charAt(pos)-48) ;
			}
			if ( p > max) {
				max = p ;
				System.out.println(p) ;
			}
		}
	
	
	}

	
	
	public static void problem3(String[] args) {
		
		int max = 0 ;
		
		for ( int a = 999 ; a>99; a--) {
			for ( int b = 999 ; b>99; b--) {
			
				int c = a*b ;
				String aux = Integer.toString(c) ;

				
				if ( aux.length()== 6 && aux.charAt(0) == aux.charAt(5)  &&
						aux.charAt(1) == aux.charAt(4) 
						&&  aux.charAt(2) == aux.charAt(3) 
							)  {
					if ( c > max ) {
						max = c ;
						System.out.println(c) ;
					}
				}
				
			}
			
		}
		
		
	}
	
	public static void problem2(String[] args) {
		
		int f1 = 1 ;
		int f2 = 2 ;
		int f3 = 0 ;
		long sum = 2 ;
		
		while ( f3 < 4000000 ) {
			f3 = f1 + f2 ;
			f1 = f2 ;
			f2 = f3 ;
//			System.out.println(f3) ;
			if ( f3%2 == 0 ) sum +=f3 ;
		}
		
		System.out.println("SUMA: " + sum) ;
 				
		
		
	}
}
