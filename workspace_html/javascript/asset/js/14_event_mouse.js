window.onload = function () {
    bind()
}

function bind() {
    const log = document.querySelector('#log')

    const area = document.querySelector('#area')
    //마우스 오른쪽 버튼 막음
    area.oncontextmenu = function () {
        return false;
    }
    //마우스 드레그 막음
    area.onselectstart = function () {
        return false
    }
    area.addEventListener('dblclick', function () {
        let div = document.createElement('div')
        div.innerHTML = '더블클릭 발생'
        log.prepend(div)
    })
    area.addEventListener('mousedown', function () {
        let div = document.createElement('div')
        div.innerHTML = 'mousedown 발생'
        log.prepend(div)
    })
    area.addEventListener('mouseup', function () {
        let div = document.createElement('div')
        div.innerHTML = 'mouseup 발생'
        log.prepend(div)
    })
    area.addEventListener('click', function (evt) {

        // (중요)클릭한 요소(area) 내부 기준 Y 좌표 (요소의 좌상단을 0,0 기준으로 계산)
        console.log('evt.offsetY', evt.offsetY)

        // (중요)문서 전체 기준 Y 좌표 (스크롤 포함한 페이지 전체 위치)
        console.log('evt.pageY', evt.pageY)

        // 현재 브라우저에 보이는 화면(뷰포트) 기준 Y 좌표 (스크롤에 따라 값 변경)
        console.log('evt.clientY', evt.clientY)

        // 사용자의 모니터 화면 기준 Y 좌표 (브라우저 위치 포함한 절대 좌표)
        console.log('evt.screenY', evt.screenY)


        showLog('click 발생')
    })

    area.addEventListener('mouseover', function () {
        showLog('mouseover 발생')
        area.style.background = 'yellow'
    })
    area.addEventListener('mouseout', function () {
        showLog('mouseout 발생')
        area.style.background = 'white'
    })
    //불러올 지역 선언(바디 전체에서 쓰일거니까 div가 아닌)
    // const body = document.querySelector('body')
    // body.addEventListener('mousemove',function(evt){
    //     let img = document.querySelector('#cursor')//cursor 불러오기

    //     img.style.left = evt.pageX + 'px'
    //     img.style.top = evt.pageY + 'px'//픽셀 단위로 움직이기 위한

    //     // showLog('mousemove 발생')
    // })
    document.querySelector('#drag')
        .addEventListener('mousemove', function () {
            //마우스 따라다니는 코드
            //단 마우스를 눌렀을 때만

        })
    document.querySelector('#drag')
        .addEventListener('mousemove', function (evt) {
            //마우스 따라다니는 코드
            //단 마우스를 눌렀을 때만
            if (isDrag) {
                let drag = document.querySelector('#drag')
                drag.style.top = (evt.pageY-drag_offset_y) + 'px'
                drag.style.left = (evt.pageX-drag_offset_x) + 'px'
            }
        })
    document.querySelector('#drag')
        .addEventListener('mousedown', function (evt) {
            isDrag = true
            //mousedown에 둬야 마우스 시작점이 유지 됨
            drag_offset_x = evt.offsetX
            drag_offset_y = evt.offsetY
        })
    document.querySelector('#drag')
        .addEventListener('mouseup', function (evt) {
            isDrag = false
            
        })

}
let isDrag = false;
let drag_offset_X = 0;
let drag_offset_Y = 0;
function showLog(msg) {
    let div = document.createElement('div')
    div.innerHTML = msg
    log.prepend(div)
}
