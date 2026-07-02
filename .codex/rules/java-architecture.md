# Java 编码规范（基于阿里巴巴 Java 开发手册）

## 一、职责分离（架构级）
编写 Java 代码时，必须从第一个类开始就按职责拆分为多个类，禁止使用单类实现全部逻辑。
- 数据模型（Model）：独立成类，只包含数据和基本数据操作
- 业务引擎/逻辑（Engine/Service）：独立成类，负责核心算法和业务规则
- 界面渲染（View/Renderer）：独立成类，负责 UI 绘制
- 输入处理（Input/Controller）：独立成类，负责事件监听和交互
- 主窗口/入口（Frame/Main）：独立成类，负责组装各组件和启动
每个类职责单一，通过组合协作，不出现超过 200 行的"巨型类"。

## 二、命名风格（强制）
1. 类名使用 UpperCamelCase 风格（如 UserService），但 DO/BO/DTO/VO/PO 等除外
2. 方法名、参数名、成员变量、局部变量使用 lowerCamelCase 风格（如 getUserName）
3. 常量命名全部大写，单词间用下划线隔开（如 MAX_COUNT）
4. 包名全小写，点分隔符之间有且仅有一个自然语义的英语单词，使用单数形式
5. 抽象类命名使用 Abstract 或 Base 开头；异常类以 Exception 结尾；测试类以待测试类名 + Test 结尾
6. 命名不能以下划线或美元符号开始/结束
7. 严禁拼音与英文混合命名，不允许直接使用中文命名
8. 枚举类名带 Enum 后缀，成员名全大写，单词间用下划线隔开
9. POJO 类中的布尔类型变量不要加 is 前缀，否则部分框架解析会引起序列化失败
10. 如果模块、接口、类、方法使用了设计模式，在命名时需体现模式名（如 OrderFactory、LoginProxy）

## 三、常量定义（强制）
1. 不允许任何魔法值（即未经预先定义的常量）直接出现在代码中
2. long 或 Long 赋值时，数值后使用大写 L，不能用小写 l，容易与数字 1 混淆
3. 不要使用一个常量类维护所有常量，要按常量功能归类，分开维护

## 四、代码格式（强制）
1. 采用 4 个空格缩进，禁止使用 Tab 字符
2. 左大括号前不换行，左大括号后换行；右大括号前换行，右大括号后还有 else 等语句则不换行
3. if/for/while/switch/do 等保留字与括号之间必须加空格
4. 任何二目、三目运算符的左右两边都需要加一个空格
5. 方法参数在定义和传入时，多个参数逗号后面必须加空格
6. 单行字符数限制不超过 120 个，超出需要换行
7. 方法参数和返回值在逗号后加空格：method(args1, args2, args3)
8. IDE 的 text file encoding 设置为 UTF-8；IDE 中文件的换行符使用 Unix 格式（\n），不要使用 Windows 格式（\r\n）

## 五、OOP 规约（强制）
1. 避免通过一个类的对象引用访问此类的静态变量或静态方法，直接用类名来访问
2. 所有的覆写方法，必须加 @Override 注解
3. 相同参数类型、相同业务含义，才可以使用可变参数 Object... args，且避免使用 Object 作为可变参数
4. 外部正在调用的接口或二方库依赖的接口，不允许修改方法签名，避免对接口调用方产生影响。接口过时必须加 @Deprecated 注解并清晰说明替代方案
5. 不能使用过时的类或方法
6. Object 的 equals 方法容易抛 NPE，应使用常量或确定有值的对象来调用 equals，如 "test".equals(object)。推荐使用 java.util.Objects#equals
7. 所有整型包装类对象之间值的比较，全部使用 equals 方法
8. 浮点数之间的等值判断：基本数据类型不能用 ==，包装数据类型不能用 equals。使用 BigDecimal 的 compareTo 方法或指定精度范围
9. 所有的 POJO 类属性必须使用包装数据类型；RPC 方法的返回值和参数必须使用包装数据类型；所有局部变量推荐使用基本数据类型
10. 序列化类新增属性时，不要修改 serialVersionUID 字段，避免反序列化失败
11. 构造方法里面禁止加入任何业务逻辑，如有初始化逻辑请放在 init 方法中
12. 禁止在 POJO 类中同时存在对应属性 xxx 的 isXxx() 和 getXxx() 方法
13. 类内方法定义的顺序依次是：公有方法或保护方法 → 私有方法 → getter/setter 方法
14. 在 long 或者 Long 赋值时，数值后使用大写 L

## 六、集合处理（强制）
1. 关于 hashCode 和 equals：只要覆写 equals 就必须覆写 hashCode；Set 存储的对象、Map 的键对象必须覆写这两个方法
2. 判断所有集合内部元素是否为空，使用 isEmpty() 方法，而不是 size() == 0
3. 在使用 java.util.stream.Collectors 类的 	oMap() 方法转为 Map 集合时，要使用含有参数类型为 BinaryOperator 的重载方法，否则当 key 重复时会抛异常
4. 集合初始化时尽量指定集合初始值大小（HashMap 初始容量 = 需要存储的元素个数 / 负载因子 0.75 + 1）
5. 使用 entrySet 遍历 Map 类集合 KV，而不是 keySet 方式遍历
6. 不要在 oreach 循环里进行元素的 emove/dd 操作，使用 Iterator 对象或 JDK8+ 的 emoveIf()
7. 在 JDK7 及以上，compareTo 实现类需要满足自反性、传递性、对称性，不然 Arrays.sort、Collections.sort 会抛 IllegalArgumentException

## 七、并发处理（强制）
1. 线程资源必须通过线程池提供，不允许显式自行创建线程
2. 线程池不允许使用 Executors 创建，而要通过 ThreadPoolExecutor 的方式创建，明确线程池的运行规则，规避资源耗尽风险
3. SimpleDateFormat 是线程不安全的类，不要定义为 static 变量。如果定义为 static，必须加锁或使用 DateUtils 工具类。JDK8+ 推荐使用 DateTimeFormatter
4. 必须回收自定义的 ThreadLocal 变量记录，尤其在线程池场景下，线程复用会导致上下文中数据错乱。使用 	ry-finally 回收
5. 高并发时，同步调用应该考量锁的性能损耗。能用无锁数据结构就不用锁；能锁区块就不锁整个方法体；能用对象锁就不用类锁
6. 对多个资源、数据库表、对象同时加锁时，需要保持一致的加锁顺序，否则可能造成死锁
7. 在使用阻塞等待获取锁的方式中，必须在 	ry 代码块之外，并且在加锁方法与 	ry 代码块之间没有任何可能抛出异常的方法调用
8. 并发修改同一记录时，避免更新丢失。要么在应用层加锁，要么在缓存加锁，要么在数据库层使用乐观锁（使用 version 作为更新依据）
9. 多线程并行处理定时任务时，Timer 运行多个 TimeTask 时，只要其中之一没有捕获异常，其他任务便会自动终止。推荐使用 ScheduledExecutorService
10. 使用 CountDownLatch 进行异步转同步操作时，每个线程退出前必须调用 countDown；主线程不要仅仅等待最后一个线程执行完成，而是加超时时间
11. 避免 Random 实例被多线程使用，虽然共享该实例是线程安全的，但会因竞争同一 seed 导致性能下降。推荐 JDK7 的 ThreadLocalRandom

## 八、控制语句（强制）
1. 在一个 switch 块内，每个 case 要么通过 continue/reak/eturn 终止，要么注释将执行到哪一个 case 为止；必须包含 default 语句且放在最后
2. 当 switch 括号内的变量类型为 String 且此变量为外部参数时，必须先进行 
ull 判断
3. 在 if/else/for/while/do 语句中必须使用大括号
4. 三目运算符中，高度注意类型对齐与自动拆箱导致的 NPE
5. 在高并发场景中，避免使用"等于"判断作为中断或退出条件。使用大于或小于的区间判断，防止等值被跳过（"击穿"）
6. 表达异常的分支时，少用 if-else 方式，可使用卫语句、策略模式、状态模式等。如果必须使用 if()...else if()...else...，不要超过 3 层
7. 除常用方法（如 getXxx/isXxx）外，不要在条件判断中执行其他复杂的语句
8. 不要在其他表达式（尤其是条件表达式）中插入赋值语句
9. 避免采用取反逻辑运算符（!），取反逻辑不利于快速理解

## 九、异常处理（强制）
1. Java 类库中定义的可以通过预检查方式规避的 RuntimeException 不应该通过 catch 来处理。如 NullPointerException、IndexOutOfBoundsException 等
2. 异常捕获后不要忽略（空 catch 块），必须处理（日志记录或抛出新异常）
3. 在代码中使用"抛异常"还是"返回错误码"？对于公司外的 HTTP/API 开放接口必须使用错误码；应用内部推荐异常抛出。跨应用间 RPC 调用优先考虑使用 Result 方式，封装 isSuccess()、错误码、错误简短信息
4. 定义时区分 unchecked / checked 异常：避免直接抛出 RuntimeException，应有业务含义的自定义异常。对外提供的开放接口不允许抛出 checked 异常
5. 防止 NPE 是程序员的基本修养。注意以下场景：返回类型为基本数据类型时自动拆箱；数据库查询结果可能为 
ull；集合里的元素即使 isNotEmpty 取出的数据元素也可能为 
ull；远程调用返回对象；Session 中获取的数据；级联调用 obj.getA().getB().getC() 易产生 NPE
6. 方法返回值可以为 
ull，但必须添加 Javadoc 说明什么情况下会返回 
ull。调用方需要进行 
ull 判断处理
7. 事务场景中，抛出异常被 catch 后如果需要回滚，一定要手动 ollback
8. inally 块必须对资源对象、流对象进行关闭。JDK7+ 使用 	ry-with-resources
9. 不要在 inally 块中使用 eturn
10. 捕获异常是为了处理它，不要捕获了却什么都不处理而抛弃之。如果不想处理就将异常抛给它的调用者

## 十、注释规约（强制）
1. 类、类属性、类方法的注释必须使用 Javadoc 规范，使用 /** 内容 */ 格式，不得使用 // xxx 方式
2. 所有的抽象方法（包括接口中的方法）必须要用 Javadoc 注释
3. 所有的类都必须添加创建者（@author）和创建日期（@date）
4. 方法内部单行注释在被注释语句上方另起一行，使用 // 注释。方法内部多行注释使用 /* */，注意与代码对齐
5. 所有的枚举类型字段必须要有注释，说明每个数据项的用途
6. 谨慎注释掉代码。如果代码已经没有价值应直接删除。如果确实需要保留，需说明原因
7. 特殊注释标记：待办事宜 TODO（标记人、标记时间、预计处理时间）；错误 FIXME（标记人、标记时间、预计处理时间）
8. 代码修改的同时，注释也要进行相应的修改，尤其是参数、返回值、异常、核心逻辑等的修改

## 十一、日志规约（强制）
1. 应用中不可直接使用日志系统（Log4j、Logback）中的 API，而应依赖日志门面 SLF4J 中的 API：import org.slf4j.Logger; import org.slf4j.LoggerFactory;
2. 日志文件至少保存 15 天，因为有些异常具备以"周"为频次发生的特点
3. 对于 trace/debug/info 级别的日志输出，必须进行日志级别的开关判断或使用占位符方式：logger.debug("Processing trade with id: {} and symbol: {}", id, symbol)
4. 避免重复打印日志，浪费磁盘空间。设置 additivity=false
5. 异常信息应该包括两类信息：案发现场信息和异常堆栈信息：logger.error("inputParams: {} and target: {}", params, e)
6. 生产环境禁止直接使用 System.out 或 System.err 输出日志或使用 e.printStackTrace() 打印异常堆栈
