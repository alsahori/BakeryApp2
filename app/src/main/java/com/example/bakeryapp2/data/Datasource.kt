package com.example.bakeryapp2.data
import com.example.bakeryapp2.R
import com.example.bakeryapp2.model.Items

 class Datasource {
     //list used in menu
    fun loadItems():List<Items> {
            return listOf(


                //ICED DRINKS
                Items(1,R.string.Items1, R.drawable.image1, 5.99,"Iced Drinks","A rich and refreshing chocolate-coffee drink made by blending smooth chocolate syrup with bold espresso and creamy milk, then pouring it over ice for the perfect cool treat. Each sip balances the deep flavor of coffee with sweet cocoa, making it a favorite for anyone who loves a dessert-like iced drink.\n" +
                        "Ingredients: Espresso, chocolate syrup, cold milk, ice, whipped cream (optional)."),
                Items(2,R.string.Items2, R.drawable.image2, 7.66, "Iced Drinks", "A sweet and cozy iced drink inspired by the popular cereal, combining cinnamon, vanilla, and creamy milk with chilled espresso for a nostalgic and comforting flavor. The drink is lightly sweet, smooth, and dusted with a hint of cinnamon to bring out that warm, crunchy cereal taste in a refreshing cold form.\n" +
                        "Ingredients: Espresso, milk, cinnamon syrup, vanilla syrup, ice, cinnamon powder. "),
                Items(3,R.string.Items3, R.drawable.image3,8.99,"Iced Drinks", "A vibrant green tea drink made with finely ground Japanese matcha whisked until smooth and then poured over ice with cold milk. It has a naturally earthy, slightly sweet flavor that is refreshing, calming, and energizing at the same time. Perfect for matcha lovers or anyone looking for a non-coffee pick-me-up.\n" +
                        "Ingredients: Matcha powder, cold milk, water, ice, sweetener (optional). "),
                Items(4,R.string.Items4, R.drawable.image4,5.50,"Iced Drinks", "A bold, smooth, and lightly frothy drink created by shaking espresso shots with ice until chilled and aerated. The result is a refreshing, strong iced coffee with a light foam and subtle sweetness. It’s simple, clean, and perfect for anyone who prefers a strong coffee flavor with a crisp, cool finish.\n" +
                        "Ingredients: Espresso, ice, simple syrup (optional), splash of milk (optional)."),
                Items(5,R.string.Items5, R.drawable.image5,9.00,"Iced Drinks", "A seasonal favorite made with espresso, creamy milk, and warm pumpkin spice flavors blended together and poured over ice. It offers a cozy mix of pumpkin, cinnamon, nutmeg, and vanilla, creating a smooth and comforting iced drink that tastes like fall in a cup—even when it’s cold outside.\n" +
                        "Ingredients: Espresso, milk, pumpkin spice syrup, vanilla syrup (optional), ice, pumpkin spice topping."),
                Items(6,R.string.Items6, R.drawable.image6,6.30,"Iced Drinks", "A unique house-specialty iced coffee crafted with a custom blend of flavors that make it stand out from the rest. Smooth espresso is combined with creamy milk and a signature syrup mix—such as caramel, vanilla, and a hint of cinnamon—to create a drink that is sweet, silky, and unlike anything else on the menu. It’s the perfect drink for guests looking for something special and exclusive.\n" +
                        "Ingredients: Espresso, milk, ice, signature flavor syrup blend (commonly caramel + vanilla + cinnamon). "),


                //HOT DRINKS
                Items(7,R.string.Items7, R.drawable.image7,4.50,"Hot Drinks", "Enjoy a classic cappuccino crafted with freshly brewed espresso, silky steamed milk, and a thick, velvety layer of frothy milk foam. Each sip delivers a balanced blend of rich espresso and creamy texture, finished with a light dusting of cocoa for a warm, comforting aroma. Perfect for anyone who loves a smooth but bold coffee experience.\n" +
                        "Ingredients: Espresso, steamed milk, milk foam, cocoa powder."),
                Items(8,R.string.Items8, R.drawable.image8,3.99,"Hot Drinks", "Warm up with our festive hot peppermint cocoa made from rich cocoa powder and creamy steamed milk, gently infused with refreshing peppermint for a cool, minty twist. Topped with fluffy whipped cream and delicate chocolate shavings, this drink offers the perfect balance of sweetness and holiday flavor in every sip.\n" +
                        "Ingredients: Cocoa powder, steamed milk, peppermint extract, sugar, whipped cream, chocolate shavings. "),
                Items(9,R.string.Items9, R.drawable.image9,4.60,"Hot Drinks", "Savor a freshly brewed cup of hot coffee made with premium Arabica beans for a smooth, aromatic, and naturally rich flavor. This simple yet bold drink provides the perfect boost of energy and warmth, delivering a classic and comforting experience with every sip.\n" +
                        "Ingredients: Roasted coffee beans, filtered water. "),
                Items(10,R.string.Items10, R.drawable.image10,2.99,"Hot Drinks", "Relax with a soothing cup of hot tea brewed from select tea leaves steeped to perfection. Light, fragrant, and calming, this drink is perfect for unwinding or refreshing your senses. Enjoy it plain or customize with lemon or honey for extra warmth and sweetness.\n" +
                        "Ingredients: Black or herbal tea leaves, hot water, optional honey or lemon. "),
                Items(11,R.string.Items11, R.drawable.image11,5.80,"Hot Drinks", "Delight in our spiced hot chai made with bold black tea and creamy steamed milk, blended with a warming mix of cinnamon, ginger, cardamom, and cloves. Lightly sweetened, this aromatic drink brings together comfort, spice, and soothing warmth, perfect for cozy moments.\n" +
                        "Ingredients: Black tea, steamed milk, cinnamon, cardamom, ginger, cloves, sugar."),
                Items(12,R.string.Items12, R.drawable.image12, 3.70,"Hot Drinks", "Embrace the flavors of fall with our hot pumpkin spice drink, featuring smooth steamed milk blended with real pumpkin and a comforting mix of cinnamon, nutmeg, and cloves. Lightly sweet and full of cozy seasonal warmth, this drink delivers autumn goodness in every sip.\n" +
                        "Ingredients: Pumpkin purée, steamed milk, cinnamon, nutmeg, cloves, sugar, vanilla."),
                Items(13,R.string.Items13, R.drawable.image13, 3.00,"Hot Drinks", "Enjoy a rich, creamy hot chocolate made with premium cocoa powder and silky steamed milk for a smooth, decadent flavor. Sweetened perfectly and topped with whipped cream and a sprinkle of cocoa, this drink is the ultimate comfort treat for chilly days or anytime you crave something warm and chocolatey.\n" +
                        "Ingredients: Cocoa powder, steamed milk, sugar, vanilla, whipped cream."),

                //FAMOUS COOKIES
                Items(14,R.string.Items14, R.drawable.image14, 2.70,"Famous Cookies", "A soft, chewy, and indulgent chocolate fudge cookie made with premium cocoa and loaded with rich chocolate chunks. Each bite melts in your mouth, offering deep chocolate flavor balanced with buttery sweetness and a hint of vanilla. A dream come true for chocolate lovers.\n" +
                        "Ingredients: Flour, butter, eggs, sugar, cocoa powder, chocolate fudge chunks, vanilla."),
                Items(15,R.string.Items15, R.drawable.image15, 3.99,"Famous Cookies", "A moist and tender red velvet cookie with a subtle cocoa flavor and a signature red color. Swirled with smooth cream cheese filling, this cookie delivers a luxurious balance of sweetness and tanginess, creating a rich, velvety experience in every bite.\n" +
                        "Ingredients: Flour, butter, cocoa, sugar, red food coloring, cream cheese, vanilla."),
                Items(16,R.string.Items16, R.drawable.image16, 3.70,"Famous Cookies", "Bright, fun, and sweet—this soft confetti cookie is filled with colorful sprinkles and delicious vanilla flavor. Its buttery texture and festive appearance make it the perfect treat for celebrations or anyone looking for a cheerful snack.\n" +
                        "Ingredients: Flour, butter, sugar, eggs, vanilla, rainbow sprinkles."),
                Items(17,R.string.Items17, R.drawable.image17, 3.99,"Famous Cookies", "A classic favorite made with a golden-baked dough that’s crisp on the edges and soft in the center. Loaded with gooey, melty chocolate chips and finished with notes of vanilla and caramelized sweetness, this cookie brings comfort and nostalgia in every bite.\n" +
                        "Ingredients: Flour, butter, sugar, brown sugar, eggs, vanilla, chocolate chips."),
                Items(18,R.string.Items18, R.drawable.image18, 4.70,"Famous Cookies", "A hearty and wholesome oatmeal raisin cookie baked with plump raisins, warm cinnamon, and soft rolled oats. Chewy in the center with a lightly crisp outside, this naturally sweet cookie offers both comfort and nourishment in every bite.\n" +
                        "Ingredients: Oats, flour, butter, brown sugar, eggs, raisins, cinnamon."),
                Items(19,R.string.Items19, R.drawable.image19, 5.50,"Famous Cookies", "A hearty and wholesome oatmeal raisin cookie baked with plump raisins, warm cinnamon, and soft rolled oats. Chewy in the center with a lightly crisp outside, this naturally sweet cookie offers both comfort and nourishment in every bite.\n" +
                        "Ingredients: Oats, flour, butter, brown sugar, eggs, raisins, cinnamon."),
                Items(20,R.string.Items20, R.drawable.image20, 5.00,"Famous Cookies", "A decadent treat that combines the rich, fudgy texture of a brownie with the soft, chewy goodness of a cookie. Each bite delivers layers of chocolatey indulgence and a satisfying balance of textures, making it the perfect dessert for chocolate lovers or anyone craving a sweet, comforting snack.\n" +
                        "Ingredients: All-purpose flour, sugar, eggs, butter, chocolate, cocoa powder, brown sugar, baking powder, salt."),
                Items(21,R.string.Items21, R.drawable.image21, 4.00,"Famous Cookies", "A classic and simple treat with a soft, tender texture and a delicate sweetness. Lightly golden on the edges and perfectly chewy in the center, sugar cookies are a timeless favorite for any occasion. They can be enjoyed plain or decorated with sprinkles or icing for a fun, festive touch.\n" +
                        "Ingredients: All-purpose flour, sugar, butter, eggs, vanilla extract, baking powder, salt"),

                //Popular Cakes
                Items(22,R.string.Items22, R.drawable.image22, 6.70,"Popular Cake", "A light and fluffy cake layered with sweet and slightly tart mixed berries, bringing a perfect balance of freshness and richness. Combined with smooth whipped cream and soft vanilla sponge, this fruity dessert delivers a refreshing burst of flavor in every forkful.\n" +
                        "Ingredients: Flour, sugar, eggs, butter, vanilla, mixed berries, cream."),
                Items(23,R.string.Items23, R.drawable.image23, 9.70,"Popular Cake", "A fun and colorful confetti cake made with soft vanilla sponge and bright rainbow sprinkles baked right into the batter. Frosted with creamy vanilla icing, this cheerful dessert is perfect for celebrations and adds a joyful sweetness to any occasion.\n" +
                        "Ingredients: Flour, sugar, eggs, butter, vanilla, sprinkles, frosting."),
                Items(24,R.string.Items24, R.drawable.image24, 8.99,"Popular Cake", "A moist and tender vanilla cake bursting with fresh, juicy blueberries in every layer. Topped with smooth cream cheese frosting, this cake combines sweet, tangy, and buttery flavors for a perfectly balanced dessert that berry lovers adore.\n" +
                        "Ingredients: Flour, butter, eggs, sugar, blueberries, vanilla, cream cheese frosting."),
                Items(25,R.string.Items25, R.drawable.image25, 10.70,"Popular Cake", "A decadently rich chocolate cake crafted with premium cocoa and layered with smooth chocolate ganache for deep, bold flavor. Finished with creamy chocolate frosting, this dessert is a chocolate lover’s paradise—soft, moist, and irresistible.\n" +
                        "Ingredients: Cocoa powder, flour, sugar, eggs, butter, chocolate ganache, vanilla. "),
                Items(26,R.string.Items26, R.drawable.image26, 9.70,"Popular Cake", "A luxurious and velvety red velvet cake with a delicate hint of cocoa and a moist, tender crumb. Layered with silky cream cheese frosting, this classic dessert provides the perfect combination of sweetness, tanginess, and buttery richness.\n" +
                        "Ingredients: Flour, cocoa, sugar, buttermilk, eggs, red coloring, cream cheese frosting."),
                Items(27,R.string.Items27, R.drawable.image27, 7.90,"Popular Cake", "A moist, flavor-packed carrot cake made with freshly grated carrots, crushed pineapple, and a warm blend of spices including cinnamon and nutmeg. Topped with smooth cream cheese frosting and sprinkled with crunchy walnuts, this dessert offers a perfect balance of sweetness, texture, and spice.\n" +
                        "Ingredients: Carrots, flour, sugar, eggs, cinnamon, nutmeg, pineapple, walnuts, cream cheese frosting."),
                Items(28,R.string.Items28, R.drawable.image28, 7.90,"Popular Cake", "A delicate and elegant dessert made by stacking multiple thin crepes with layers of rich, creamy filling in between. Each bite offers a soft, melt-in-your-mouth texture with a subtle sweetness, making it a visually stunning and indulgent treat for special occasions or a luxurious dessert experience.\n" +
                        "Ingredients: All-purpose flour, eggs, milk, butter, sugar, cream or custard for filling, vanilla extract."),
                Items(29,R.string.Items29, R.drawable.image29, 8.60,"Popular Cake", "A decadent chocolate dessert featuring a rich, moist cake exterior that encases a warm, gooey chocolate center. Each bite releases a luscious flow of melted chocolate, creating a dramatic and indulgent treat perfect for chocolate lovers and dessert enthusiasts alike.\n" +
                        "Ingredients: All-purpose flour, sugar, eggs, butter, chocolate, cocoa powder, vanilla extract."),

                //REFRESHERS
                Items(30,R.string.Items30, R.drawable.imge30, 6.99,"Refreshers", "Enjoy a bright and refreshing blend of strawberries, blueberries, and raspberries mixed with sparkling water for a light, fruity, and revitalizing drink. This cooler delivers natural sweetness from real berries with a crisp, bubbly finish that makes it perfect for warm days or whenever you need a fresh burst of flavor.\n" +
                        "Ingredients: Strawberries, blueberries, raspberries, sparkling water, sugar, lemon."),
                Items(31,R.string.Items31, R.drawable.image31, 8.99,"Refreshers", "Experience an exotic and vibrant refresher made with fresh dragon fruit and a squeeze of citrus for a lively, tropical flavor. Blended with cool water and a touch of sweetness, this drink is both energizing and visually stunning, offering a bright pink color and a refreshing taste that’s perfect any time of day.\n" +
                        "Ingredients: Dragon fruit, lemon juice, sugar, water, ice."),
                Items(32,R.string.Items32, R.drawable.image32, 3.70,"Refreshers", "A timeless favorite made with freshly squeezed lemon juice, sparkling water, and just the right amount of cane sugar. Sweet, tangy, and incredibly refreshing, this classic lemonade hits the perfect balance of crisp citrus flavor and natural brightness—ideal for cooling off and recharging.\n" +
                        "Ingredients: Lemon juice, water, sugar, ice."),
                Items(33,R.string.Items33, R.drawable.image33, 5.99,"Refreshers", "Cool down with a juicy watermelon refresher blended with a splash of lime to add the perfect hint of zesty brightness. Light, naturally sweet, and incredibly hydrating, this bubbly summer drink delivers a crisp and refreshing taste in every sip.\n" +
                        "Ingredients: Watermelon, lime juice, water, sugar, ice. "),
                Items(34,R.string.Items34, R.drawable.image34, 6.25,"Refreshers", "A fruity and energizing refresher made with real strawberry purée and smooth açaí extract for a vibrant mix of sweet and tangy flavors. Paired with sparkling water and served over ice, this drink is both uplifting and delicious—perfect for a flavorful boost.\n" +
                        "Ingredients: Strawberries, açaí extract, sugar, water, ice."),
                Items(35,R.string.Items35, R.drawable.image35, 5.00,"Refreshers", "A vibrant and invigorating beverage made with tart cranberry juice, lightly sweetened and served over ice for a crisp, refreshing taste. Its bright, fruity flavor is both revitalizing and thirst-quenching, making it a perfect drink for a sunny day, a quick pick-me-up, or a refreshing companion to any meal.\n" +
                        "Ingredients: Cranberry juice, water or sparkling water, sweetener (optional), ice, citrus slices (optional)."),
                Items(36,R.string.Items36, R.drawable.image36, 5.50,"Refreshers", "A tropical and refreshing drink made with sweet pineapple juice, served over ice for a crisp and revitalizing taste. Its bright, juicy flavor and natural sweetness make it perfect for quenching thirst, enjoying on a warm day, or pairing with a light snack.\n" +
                        "Ingredients: Pineapple juice, water or sparkling water, sweetener (optional), ice, citrus slices (optional)."),
                Items(37,R.string.Items37, R.drawable.image37, 7.00,"Refreshers", "A cool and refreshing beverage made from brewed tea, served over ice for a crisp and invigorating taste. Lightly sweetened or enjoyed plain, it offers a subtle, soothing flavor that’s perfect for hot days, relaxing breaks, or pairing with a meal.\n" +
                        "Ingredients: Tea leaves or tea bags, water, ice, sweetener (optional), lemon slices"),


                //MUFFINS
                Items(38,R.string.Items38, R.drawable.image38, 5.00,"Muffins", " This indulgent muffin is a dream for chocolate lovers, made with a rich cocoa batter and generously packed with soft fudge pieces that melt into a gooey center when warm. Its deep chocolate flavor is balanced with a hint of vanilla, creating a moist and decadent treat that feels like biting into a miniature molten cake.\n" +
                        "Ingredients: Flour, cocoa powder, sugar, butter, eggs, fudge chunks, vanilla extract."),
                Items(39,R.string.Items39, R.drawable.image39, 4.70,"Muffins", "A soft and sweet muffin bursting with fresh strawberry pieces that give every bite a bright, fruity flavor. Inspired by classic strawberry shortcake, the batter is lightly sweetened and enriched with butter and vanilla, creating a tender crumb that pairs beautifully with the natural juiciness of the fruit. Warm, fragrant, and comforting, it’s a perfect treat for berry lovers.\n" +
                        "Ingredients: Flour, sugar, butter, eggs, fresh strawberries, vanilla extract."),
                Items(40,R.string.Items40, R.drawable.image40, 3.50,"Muffins", "Simple yet irresistible, this classic vanilla muffin is baked to golden perfection with a light, fluffy interior and a smooth, aromatic vanilla flavor. The buttery batter creates a soft texture that makes it the perfect everyday treat—great on its own or paired with coffee, tea, or a light spread.\n" +
                        "Ingredients: Flour, sugar, butter, eggs, vanilla extract."),
                Items(41,R.string.Items41, R.drawable.image41, 3.70,"Muffins", "A comforting favorite, this muffin is filled with melty chocolate chips that create a sweet, satisfying burst in every bite. Made from a soft and airy vanilla-based batter, it strikes the perfect balance between rich chocolate and a tender, buttery crumb. Ideal for breakfast or dessert, it’s a crowd-pleaser for all ages.\n"+
                        "Ingredients: Flour, sugar, butter, eggs, chocolate chips, vanilla extract."),
                Items(42,R.string.Items42, R.drawable.image42, 4.50,"Muffins", "This moist and flavorful muffin is generously packed with juicy blueberries that burst with sweetness as you bite into them. The soft batter is infused with vanilla and a touch of lemon zest, enhancing the natural fruitiness and adding a subtle brightness to the flavor. Light, tender, and beautifully aromatic, it's a classic muffin that tastes homemade and comforting.\n" +
                        "Ingredients: Flour, sugar, eggs, butter, blueberries, vanilla extract, lemon zest."),
                Items(43,R.string.Items43, R.drawable.image43, 3.99,"Muffins", "A moist and flavorful muffin made with rich pumpkin puree and warm spices, offering a tender crumb and subtly sweet taste. Its golden-brown top and comforting aroma make it perfect for breakfast, a snack, or a cozy treat during fall and beyond. Each bite delivers a wholesome, spiced delight that’s both satisfying and comforting.\n" +
                        "Ingredients: All-purpose flour, sugar, eggs, butter, milk, pumpkin puree, baking powder, salt, cinnamon, nutmeg, cloves (optional)."),
                Items(44,R.string.Items44, R.drawable.image44, 4.50,"Muffins", "A soft and moist muffin bursting with the natural sweetness and flavor of ripe bananas. Its tender crumb and slightly golden top make it perfect for breakfast, a snack, or a comforting treat any time of day. The subtle sweetness and rich banana aroma create a warm, satisfying experience in every bite.\n" +
                        "Ingredients: All-purpose flour, sugar, eggs, butter, milk, ripe bananas, baking powder, salt."),

                //CAKE POPS
                Items(45,R.string.Items45, R.drawable.image45, 2.50,"Cake Pops", "A decadent cake pop made from rich chocolate cake blended with smooth cream frosting for the perfect velvety texture. Each bite is dipped in silky white chocolate and rolled in finely crushed cookies, creating a delicious balance of creamy sweetness and crunchy cookie goodness.\n" +
                        "Ingredients: Chocolate cake crumbs, cream frosting, white chocolate, crushed chocolate cookies. "),
                Items(46,R.string.Items46, R.drawable.image46, 2.70,"Cake Pops", "A festive, refreshing cake pop featuring moist chocolate cake infused with cool peppermint flavor. It’s dipped in creamy white chocolate and finished with crushed peppermint candies, adding a sweet crunch and a burst of holiday cheer in every bite.\n" +
                        "Ingredients: Chocolate cake, peppermint extract, white chocolate, crushed peppermint candy."),
                Items(47,R.string.Items47, R.drawable.image47, 3.00,"Cake Pops", "A sweet and fruity cake pop made from soft strawberry cake mixed with cream to create a smooth, melt-in-your-mouth texture. It’s coated in rich white chocolate and topped with crushed dried strawberries for a naturally vibrant, fresh flavor.\n" +
                        "Ingredients: Strawberry cake, cream, white chocolate, dried strawberries. "),
                Items(48,R.string.Items48, R.drawable.image48, 3.00,"Cake Pops", "A rich and indulgent cake pop crafted with dense chocolate cake and a generous blend of fudge frosting. It's dipped in smooth dark chocolate, giving each bite a deep, luxurious flavor that chocolate lovers will adore.\n" +
                        "Ingredients: Chocolate cake, fudge frosting, dark chocolate. "),
                Items(49,R.string.Items49, R.drawable.image49, 3.00,"Cake Pops", "A moist and velvety red velvet cake pop mixed with creamy cream cheese frosting for a perfectly smooth texture. Coated in white chocolate, it offers a beautiful combination of tangy, sweet, and creamy flavors in every single bite.\n" +
                        "Ingredients: Red velvet cake, cream cheese frosting, white chocolate. "),
                Items(50,R.string.Items50, R.drawable.image50, 3.00,"Cake Pops", "A delightful bite-sized treat with a moist, tender vanilla cake center coated in a smooth layer of chocolate or candy coating. Each pop is perfectly sweet, with a soft and fluffy texture that melts in your mouth. Ideal for parties, snacks, or as a charming dessert, vanilla cake pops offer a fun and satisfying way to enjoy classic cake flavors.\n" +
                        "Ingredients: All-purpose flour, sugar, eggs, butter, milk, vanilla extract, chocolate or candy coating."),
                Items(51,R.string.Items51, R.drawable.image51, 3.00,"Cake Pops", "A fun and colorful treat featuring a moist, tender cake center coated in a smooth layer of chocolate or candy coating and generously decorated with vibrant sprinkles. Each bite combines the soft, fluffy cake with a slight crunch from the sprinkles, making it a playful and sweet snack perfect for parties, desserts, or any celebration.\n" +
                        "Ingredients: All-purpose flour, sugar, eggs, butter, milk, vanilla extract, chocolate or candy coating, colorful sprinkles."),
                Items(52,R.string.Items52, R.drawable.image52, 2.50,"Cake Pops", "A rich and indulgent treat with a moist, tender cake center flavored with creamy peanut butter, coated in a smooth chocolate or candy shell. Each bite delivers a perfect balance of sweet and nutty flavors with a soft, melt-in-your-mouth texture. Ideal for peanut butter lovers, this cake pop makes a delightful snack or dessert for any occasion.\n" +
                        "Ingredients: All-purpose flour, sugar, eggs, butter, milk, peanut butter, chocolate."),

                //DONUTS
                Items(53,R.string.Items53, R.drawable.image53, 3.55,"Donuts", "A soft, airy donut fried to golden perfection and generously coated in a bright, sweet strawberry glaze that tastes like freshly picked berries. Finished with colorful sprinkles, this donut brings a fun and nostalgic flavor with every bite.\n" +
                        "Ingredients: Flour, sugar, yeast, milk, butter, strawberry glaze, sprinkles. "),
                Items(54,R.string.Items54, R.drawable.image54, 2.70,"Donuts", "A warm, fluffy donut topped with a smooth layer of creamy Biscoff spread that melts perfectly into the dough. Each donut is sprinkled with crunchy Biscoff cookie crumbs, giving it a rich caramelized flavor and a satisfying crunch.\n" +
                        "Ingredients: Flour, yeast, sugar, milk, butter, Biscoff spread, Biscoff cookie crumbs. "),
                Items(55,R.string.Items55, R.drawable.image55, 3.50,"Donuts", "A classic favorite, this donut is soft on the inside with a rich cocoa flavor and dipped in a glossy chocolate glaze that adds sweetness and decadence. Perfect for chocolate lovers craving something indulgent.\n" +
                        "Ingredients: Flour, sugar, yeast, cocoa powder, milk, butter, chocolate glaze. "),
                Items(56,R.string.Items56, R.drawable.image56, 3.00,"Donuts", "A light, airy cruller with delicate layers that are crisp on the outside and soft on the inside. It’s finished with a sweet vanilla glaze that melts into every curve, creating a donut that tastes elegant and heavenly.\n" +
                        "Ingredients: Eggs, butter, flour, sugar, vanilla, glaze. "),
                Items(57,R.string.Items57, R.drawable.image57, 4.00,"Donuts", "A sweet and indulgent treat with a light, airy interior and a golden, slightly crisp exterior. Each donut is fried to perfection, then generously coated in a layer of fine granulated sugar, giving it a delicate sweetness that melts in your mouth. Its soft and fluffy texture makes it perfect for breakfast, an afternoon snack, or a comforting dessert. The classic flavor pairs wonderfully with coffee, hot chocolate, or enjoyed on its own for a delightful, satisfying experience.\n"+
                        "Ingredients: All-purpose flour, sugar, salt, yeast, milk, eggs, butter, oil for frying, granulated sugar for coating."),
                Items(58,R.string.Items58, R.drawable.image58, 3.00,"Donuts", "A soft and fluffy donut infused with the sweet and tangy flavor of fresh blueberries. Each bite bursts with juicy fruit, complemented by a tender, golden-brown exterior. Lightly glazed or dusted with sugar, this donut offers a perfect balance of sweetness and fruity freshness, making it an ideal treat for breakfast, a snack, or a delightful dessert.\n" +
                        "Ingredients: All-purpose flour, sugar, salt, yeast, milk, eggs, butter, fresh or frozen blueberries, oil for frying, glaze or granulated sugar for topping."),
                Items(59,R.string.Items59, R.drawable.image59, 3.50,"Donuts", "A decadent and indulgent donut topped with crushed Oreo cookies and a rich chocolate glaze. Its soft, fluffy interior pairs perfectly with the crunchy cookie bits, creating a delightful contrast in every bite. Sweet, chocolatey, and satisfying, this treat is perfect for dessert lovers or anyone craving a playful, indulgent snack.\n" +
                        "Ingredients: All-purpose flour, sugar, salt, yeast, milk, eggs, butter, chocolate glaze, Oreo cookies, oil for frying."),
                Items(60,R.string.Items60, R.drawable.image60, 3.66,"Donuts", "A fun and colorful mochi donut with a soft, chewy texture and a playful twist on classic flavors. Topped with vibrant green matcha glaze and sweet pink strawberry icing, each bite delivers a delightful balance of earthy and fruity notes. Light, chewy, and irresistibly cute, this treat is perfect for anyone looking for a whimsical, tasty snack.\n" +
                        "\n" + "Ingredients: Glutinous rice flour, all-purpose flour, sugar, salt, yeast, milk, eggs, butter, matcha powder, strawberry flavoring, food coloring, oil for frying."),



                //ACAI BOWLS
                Items(61,R.string.Items61, R.drawable.image61, 12.90,"Acai Bowl", "A refreshing tropical bowl made with smooth acai blended with banana and mixed berries for a naturally sweet and vibrant flavor. Topped with crunchy granola, golden honey, and coconut flakes, this bowl brings the taste of a sunny island getaway straight to your spoon.\n" +
                        "Ingredients: Acai puree, banana, berries, granola, coconut flakes, honey. "),
                Items(62,R.string.Items62, R.drawable.image62, 13.70,"Acai Bowl", "A bright and fruity blend of acai mixed with mango, strawberries, and blueberries to create a creamy, refreshing base. It's topped with crunchy granola, nutrient-rich chia seeds, and a light drizzle of honey, making it the perfect summer treat year-round.\n" +
                        "Ingredients: Acai, mango, strawberries, blueberries, granola, chia seeds, honey."),
                Items(63,R.string.Items63, R.drawable.image63, 15.50,"Acai Bowl", "A colorful and energizing bowl featuring a smooth acai base topped with a variety of fresh fruits. The natural sweetness of the fruit pairs perfectly with the crunchy granola and gentle drizzle of honey for a refreshing, wholesome experience.\n" +
                        "Ingredients: Acai, mixed fruit, granola, honey."),
                Items(64,R.string.Items64, R.drawable.image64, 11.70,"Acai Bowl", "A cool and refreshing acai bowl blended with pineapple and blueberries for the perfect balance of sweet and tangy. Topped with granola and coconut flakes, this bowl delivers a breezy tropical flavor that feels light and revitalizing.\n" +
                        "Ingredients: Acai, pineapple, blueberries, granola, coconut flakes. "),
                Items(65,R.string.Items65, R.drawable.image65, 13.99,"Acai Bowl", "A filling and energizing bowl made with blended acai and banana, giving you a smooth and creamy base. Packed with vanilla protein and crunchy almonds, this bowl offers a nutritious boost perfect for workouts or busy days.\n" +
                        "Ingredients: Acai, banana, vanilla protein powder, granola, almonds."),
                Items(66,R.string.Items66, R.drawable.image66, 15.99,"Acai Bowl", "A vibrant and refreshing acai bowl featuring a smooth, chilled acai base topped with slices of fresh kiwi and a sprinkle of shredded coconut. The tartness of the kiwi complements the natural sweetness of the acai, while the coconut adds a subtle tropical flavor and light crunch. Perfect for a nourishing breakfast or energizing snack, this bowl is both wholesome and visually delightful.\n" +
                        "Ingredients: Acai, kiwi, shredded coconut, granola, honey (optional)."),
                Items(67,R.string.Items67, R.drawable.image67, 16.99,"Acai Bowl", "A delicious and energizing acai bowl with a smooth, chilled acai base, topped with fresh, juicy strawberries and a sprinkle of hearty oats. The natural sweetness of the strawberries pairs perfectly with the creamy acai, while the oats add a satisfying texture and wholesome touch. Ideal for a refreshing breakfast or a nutritious snack that keeps you fueled throughout the day.\n" +
                        "Ingredients: Acai, strawberries, oats, granola, honey (optional)."),
                Items(68,R.string.Items68, R.drawable.image68, 15.79,"Acai Bowl", "A refreshing and nutritious acai bowl featuring a smooth acai base, topped with slices of sweet banana, tangy kiwi, and a sprinkle of hearty oats. The combination of fruity flavors and wholesome oats creates a satisfying texture and naturally sweet taste, making it a perfect choice for breakfast or a revitalizing snack.\n" +
                        "Ingredients: Acai, banana, kiwi, oats, granola, honey (optional)."),


                //BREAD
                Items(69,R.string.Items69, R.drawable.image69, 3.70,"Fresh Bread", "A handcrafted sourdough loaf baked with a natural starter that gives it its signature tangy flavor and chewy texture. The crust is perfectly crisp while the inside remains soft and airy, making it delicious on its own or paired with any meal.\n" +
                        "Ingredients: Flour, water, salt, natural sourdough starter."),
                Items(70,R.string.Items70, R.drawable.image70, 6.70,"Fresh Bread", "A wholesome, hearty bread made from 100% whole wheat flour, offering a rich, nutty flavor. Soft, nutritious, and slightly sweetened with honey, this loaf is perfect for sandwiches, toast, or a healthy snack.\n" +
                        "Ingredients: Whole wheat flour, yeast, water, honey, salt."),
                Items(71,R.string.Items71, R.drawable.image71, 3.50,"Fresh Bread", " Soft, warm, and fluffy, this pita bread is baked until it forms a perfect pocket, ideal for stuffing or dipping. Its simple ingredients create a light flavor that pairs beautifully with savory or fresh fillings.\n" +
                        "Ingredients: Flour, yeast, water, salt, olive oil."),
                Items(72,R.string.Items72, R.drawable.image72, 4.70,"Fresh Bread", "A traditional Italian loaf with a golden, slightly crisp crust and a soft, airy interior. Lightly flavored with olive oil, this bread is perfect for dipping, sandwiches, or enjoying with pasta dishes.\n" +
                        "Ingredients: Flour, yeast, sugar, water, salt, olive oil."),
                Items(73,R.string.Items73, R.drawable.image73, 3.25,"Fresh Bread", "A classic white bread with a soft, tender crumb and a slightly sweet taste. It toasts beautifully to a golden crisp and is perfect for breakfast, sandwiches, or pairing with spreads.\n" +
                        "Ingredients: Flour, water, yeast, sugar, milk, butter, salt."),
                Items(74,R.string.Items74, R.drawable.image74, 5.25,"Fresh Bread", "Milk bread is a soft, fluffy, and slightly sweet bread with a tender crumb and a golden-brown crust. Its texture is pillowy and light, almost cloud-like, thanks to a technique called the Tangzhong method (a cooked flour and water/milk roux that helps retain moisture). It’s commonly used for sandwiches, toast, or enjoyed on its own. Its mild sweetness and delicate flavor make it versatile for both savory and sweet applications.\n"+"Ingredients: Bread flour, sugar, salt, instant yeast, milk, egg, unsalted butter, tangzhong (flour and milk roux), optional egg or milk for brushing."),
                Items(75,R.string.Items75, R.drawable.image75, 6.25,"Fresh Bread","A rich and indulgent bread with a soft, fluffy interior infused with chocolate flavor throughout. Its tender crumb and slightly sweet taste make it perfect for breakfast, a snack, or dessert. The aroma of chocolate wafts through every bite, creating a comforting and satisfying experience for chocolate lovers.\n" + "Ingredients: Bread flour, sugar, salt, yeast, milk, eggs, butter, cocoa powder, chocolate chips."),
                Items(76,R.string.Items76, R.drawable.image76, 4.25,"Fresh Bread", "A wholesome and hearty bread made with tender oats, offering a slightly nutty flavor and a soft yet textured crumb. Its golden-brown crust and natural sweetness make it perfect for sandwiches, toast, or enjoying with butter and jam. Packed with fiber and nutrients, oat bread is a comforting and nourishing choice for any time of day.\n"+
                        "Ingredients: Bread flour, oats, sugar, salt, yeast, milk, eggs, butter."),



                )
    }
     fun loadHomeItems(): List<Items>{
         return listOf(

             //CATEGORIES
             Items(0,R.string.home_item1, R.drawable.screenshot_2025_09_19_155529_removebg_preview,0.0, "Hot Drinks", ""),
             Items(0,R.string.home_item2, R.drawable.screenshot_2025_09_18_100118_removebg_preview,0.0,"Popular Cookies", ""),
             Items(0,R.string.home_item3, R.drawable.screenshot_2025_09_18_133714_removebg_preview,0.0,"Famous Cake" ,""),
             Items(0,R.string.home_item4, R.drawable.screenshot_2025_11_18_190836_removebg_preview, 0.0,"Refreshers", ""),
             Items(0,R.string.home_item5, R.drawable.screenshot_2025_09_18_133925_removebg_preview,0.0,"Muffins",""),
             Items(0,R.string.home_item6, R.drawable.screenshot_2025_11_18_191456_removebg_preview,0.0,"Cake Pops",""),
             Items(0,R.string.home_item7, R.drawable.screenshot_2025_11_18_193435_removebg_preview,0.0,"Donuts",""),
             Items(0,R.string.home_item8, R.drawable.screenshot_2025_11_18_195300_removebg_preview,0.0,"Acai Bowls",""),
             Items(0,R.string.home_item9, R.drawable.screenshot_2025_11_22_142026_removebg_preview, 0.0,"Iced Drinks",""),
             Items(0,R.string.home_item10, R.drawable.screenshot_2025_11_22_144213_removebg_preview,0.0,"Fresh Bread","")





         )
     }

}