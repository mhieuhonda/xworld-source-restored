"use strict";(self.webpackChunk_N_E=self.webpackChunk_N_E||[]).push([[88078],{70917:function(t,e,n){n.d(e,{F4:function(){return u},iv:function(){return h},xB:function(){return l}});var a=n(75260),r=n(67294),i=n(70444),o=n(27278),s=n(48137),l=(n(8417),n(8679),(0,a.w)((function(t,e){var n=t.styles,l=(0,s.O)([n],void 0,r.useContext(a.T));if(!a.i){for(var h,u=l.name,d=l.styles,c=l.next;void 0!==c;)u+=" "+c.name,d+=c.styles,c=c.next;var m=!0===e.compat,f=e.insert("",{name:u,styles:d},e.sheet,m);return m?null:r.createElement("style",((h={})["data-emotion"]=e.key+"-global "+u,h.dangerouslySetInnerHTML={__html:f},h.nonce=e.sheet.nonce,h))}var g=r.useRef();return(0,o.j)((function(){var t=e.key+"-global",n=new e.sheet.constructor({key:t,nonce:e.sheet.nonce,container:e.sheet.container,speedy:e.sheet.isSpeedy}),a=!1,r=document.querySelector('style[data-emotion="'+t+" "+l.name+'"]');return e.sheet.tags.length&&(n.before=e.sheet.tags[0]),null!==r&&(a=!0,r.setAttribute("data-emotion",t),n.hydrate([r])),g.current=[n,a],function(){n.flush()}}),[e]),(0,o.j)((function(){var t=g.current,n=t[0];if(t[1])t[1]=!1;else{if(void 0!==l.next&&(0,i.My)(e,l.next,!0),n.tags.length){var a=n.tags[n.tags.length-1].nextElementSibling;n.before=a,n.flush()}e.insert("",l,n,!1)}}),[e,l.name]),null})));function h(){for(var t=arguments.length,e=new Array(t),n=0;n<t;n++)e[n]=arguments[n];return(0,s.O)(e)}var u=function(){var t=h.apply(void 0,arguments),e="animation-"+t.name;return{name:e,styles:"@keyframes "+e+"{"+t.styles+"}",anim:1,toString:function(){return"_EMO_"+this.name+"_"+this.styles+"_EMO_"}}}},88078:function(t,e,n){n.d(e,{Z:function(){return R}});var a=n(63366),r=n(87462),i=n(67294),o=n(90512),s=n(70917),l=n(94780);function h(t){return String(t).match(/[\d.\-+]*\s*(.*)/)[1]||""}function u(t){return parseFloat(t)}var d=n(41796),c=n(58271),m=n(33616),f=n(1588),g=n(27621);function v(t){return(0,g.Z)("MuiSkeleton",t)}(0,f.Z)("MuiSkeleton",["root","text","rectangular","rounded","circular","pulse","wave","withChildren","fitContent","heightAuto"]);var p=n(85893);const y=["animation","className","component","height","style","variant","width"];let b,w,k,C,S=t=>t;const x=(0,s.F4)(b||(b=S`
  0% {
    opacity: 1;
  }

  50% {
    opacity: 0.4;
  }

  100% {
    opacity: 1;
  }
`)),Z=(0,s.F4)(w||(w=S`
  0% {
    transform: translateX(-100%);
  }

  50% {
    /* +0.5s of delay between each loop */
    transform: translateX(100%);
  }

  100% {
    transform: translateX(100%);
  }
`)),_=(0,c.ZP)("span",{name:"MuiSkeleton",slot:"Root",overridesResolver:(t,e)=>{const{ownerState:n}=t;return[e.root,e[n.variant],!1!==n.animation&&e[n.animation],n.hasChildren&&e.withChildren,n.hasChildren&&!n.width&&e.fitContent,n.hasChildren&&!n.height&&e.heightAuto]}})((({theme:t,ownerState:e})=>{const n=h(t.shape.borderRadius)||"px",a=u(t.shape.borderRadius);return(0,r.Z)({display:"block",backgroundColor:t.vars?t.vars.palette.Skeleton.bg:(0,d.Fq)(t.palette.text.primary,"light"===t.palette.mode?.11:.13),height:"1.2em"},"text"===e.variant&&{marginTop:0,marginBottom:0,height:"auto",transformOrigin:"0 55%",transform:"scale(1, 0.60)",borderRadius:`${a}${n}/${Math.round(a/.6*10)/10}${n}`,"&:empty:before":{content:'"\\00a0"'}},"circular"===e.variant&&{borderRadius:"50%"},"rounded"===e.variant&&{borderRadius:(t.vars||t).shape.borderRadius},e.hasChildren&&{"& > *":{visibility:"hidden"}},e.hasChildren&&!e.width&&{maxWidth:"fit-content"},e.hasChildren&&!e.height&&{height:"auto"})}),(({ownerState:t})=>"pulse"===t.animation&&(0,s.iv)(k||(k=S`
      animation: ${0} 2s ease-in-out 0.5s infinite;
    `),x)),(({ownerState:t,theme:e})=>"wave"===t.animation&&(0,s.iv)(C||(C=S`
      position: relative;
      overflow: hidden;

      /* Fix bug in Safari https://bugs.webkit.org/show_bug.cgi?id=68196 */
      -webkit-mask-image: -webkit-radial-gradient(white, black);

      &::after {
        animation: ${0} 2s linear 0.5s infinite;
        background: linear-gradient(
          90deg,
          transparent,
          ${0},
          transparent
        );
        content: '';
        position: absolute;
        transform: translateX(-100%); /* Avoid flash during server-side hydration */
        bottom: 0;
        left: 0;
        right: 0;
        top: 0;
      }
    `),Z,(e.vars||e).palette.action.hover)));var R=i.forwardRef((function(t,e){const n=(0,m.Z)({props:t,name:"MuiSkeleton"}),{animation:i="pulse",className:s,component:h="span",height:u,style:d,variant:c="text",width:f}=n,g=(0,a.Z)(n,y),b=(0,r.Z)({},n,{animation:i,component:h,variant:c,hasChildren:Boolean(g.children)}),w=(t=>{const{classes:e,variant:n,animation:a,hasChildren:r,width:i,height:o}=t,s={root:["root",n,a,r&&"withChildren",r&&!i&&"fitContent",r&&!o&&"heightAuto"]};return(0,l.Z)(s,v,e)})(b);return(0,p.jsx)(_,(0,r.Z)({as:h,ref:e,className:(0,o.Z)(w.root,s),ownerState:b},g,{style:(0,r.Z)({width:f,height:u},d)}))}))}}]);