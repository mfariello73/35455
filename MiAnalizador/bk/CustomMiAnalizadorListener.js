import MiAnalizadorListener from "./generated/MiAnalizadorListener.js";
export class CustomMiAnalizadorListener extends MiAnalizadorListener {
    enterStat(ctx) {
        console.log(`Se detectó una: ${ctx.constructor.name}`);
    }
}
