# Pascal FC

Pascal FC is an implementation of pascal with extra constructs for teaching concurrent programming, written by Alan Burns and Geoff Davies.

This repo is a version that will compile and run on a modern linux machine using the free pascal compiler.

# Installation

Step 1: install the free pascal compiler

Step 2: `make all`

Step 3: (optional) `sudo make install`

Compile and run Pascal-FC programs explicitly with the compiler and interpreter:

```bash
pfccomp myprogram.pfc myprogram.lis myprogram
pint myprogram myprogram.pmd
```

If you skipped step 3, run the local binaries from this directory:

```bash
./pfccomp helloworld.pas helloworld.lis helloworld
./pint helloworld helloworld.pmd
```

The `.lis` file contains the compiler listing / compilation result.
The `.pmd` file contains runtime errors if any.
Edit the source and compile again until there are no errors before running it with `pint`.

# Licence

Pascal FC is released under the GNU GPL version 2
