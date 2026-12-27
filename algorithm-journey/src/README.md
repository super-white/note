这个目录已经停用。

- 原来的 194 个包（A00tool … class205）在 Maven 改造时整体搬到了：
  ..\algorithm-core\src\main\java\
- 原来的 Vue 脚手架搬到了：..\frontend\
- 这里只剩一个占位文件，避免 IDEA / 文件监视器残留一个指向已消失目录的引用。

确认不需要可以直接删掉整个 src 目录。